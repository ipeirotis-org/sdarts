/*
 * Created on Oct 17, 2003
 *  
 */
package edu.columbia.cs.sdarts.mi;

import java.io.IOException;
import java.io.StringReader;
import java.util.Vector;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import edu.columbia.cs.sdarts.MetaSearchQuery;
import edu.columbia.cs.sdarts.QueryDefinition;
import edu.columbia.cs.sdarts.QueryField;
import edu.columbia.cs.sdarts.SdartsCollection;
import edu.columbia.cs.sdarts.SdartsSearch;
import edu.columbia.cs.sdarts.SdartsSearchServiceLocator;

/**
 * @author Panos Ipeirotis
 * 
 * The code here takes as input the MI query and return an array of metasearch queries
 */
public class MIQuery {

	private String			SDARTSserver	= "http://sdarts.cs.columbia.edu:9090/sdarts";
	private SdartsSearch	SdartsService;
	private String[]		collections;

	public MIQuery(String server) throws Exception {

		this.SDARTSserver = server;
		SdartsSearchServiceLocator sssl = new SdartsSearchServiceLocator();
		this.SdartsService = sssl.getSdartsSearchService();
		this.collections = SdartsService.getSearchableCollections(SDARTSserver);
	}

	/**
	 * @param query
	 *            The file that contains the XML that encodes the query plan given by the MI people
	 * @return An array of MetaSearchQuery objects, each of them targeting only one database. Each metasearch query contains the
	 *         best possible query for each database.
	 * @throws Exception
	 */
	public MetaSearchQuery[] map(String query) throws Exception {

		Document MIQuery = getXMLFromFile(query);
		MIQuery.normalize();
		// The the list of possible search strategies
		// For now we use only the first one in the list
		// Leter we will check the number of results generated
		// by each search and possibly we will use the other
		// searches down the list
		NodeList Searches = MIQuery.getElementsByTagName("search");
		if (Searches.getLength() == 0) {
			throw new Exception("Problem mapping MI query: No search element");
		}
		// The the list of PipeORs
		// Search has one single child PipeAND, (the firstChild) and then we get the ORs
		NodeList PipeORs = Searches.item(0).getFirstChild().getChildNodes();
		//System.out.println("ORs:"+PipeORs.getLength());
		//System.out.println(Searches.item(0).getNodeName());
		Vector pipes = new Vector();
		for (int i = 0; i < PipeORs.getLength(); i++) {
			// Get only the first pipe from the OR for now
			Node pipe = PipeORs.item(i).getFirstChild();
			pipes.add(pipe);
		}
		Vector queries = new Vector();
		for (int i = 0; i < collections.length; i++) {
			SdartsCollection c = SdartsService.getCollectionData(collections[i], SDARTSserver);
			MetaSearchQuery r = getBestQuery(c, pipes);
			if (r != null) {
				queries.add(r);
			}
		}
		MetaSearchQuery[] result = (MetaSearchQuery[]) queries.toArray(new MetaSearchQuery[0]);
		return result;
	}

	/**
	 * Given the MI plan and a collection, this function returns the best possible query that can be evaluated in the given
	 * collection.
	 * 
	 * @param collection
	 *            The SdartsCollection
	 * @param pipes
	 *            The "pipes" of the MI query plan
	 * @return A MetaSearchQuery can be executed directly by the SdartsSearch object
	 */
	private MetaSearchQuery getBestQuery(SdartsCollection collection, Vector pipes) {

		// The Metasearchquery that we will return searches only one collection
		// We create the "singleton"-array of collections that the metasearch query
		// will search
		String[] cl = new String[1];
		cl[0] = collection.getShortName();
		System.out.println("************"+cl[0]);
		// We get the list of supported fields from the database to create
		// the appropriate QueryDefinition.
		String[] fields = collection.getQueryFields();
		// We will create the best possible QueryDefinition
		// QueryDefinition qd = new QueryDefinition();
		// Each
		QueryDefinition[] queries = new QueryDefinition[1];
		queries[0] = new QueryDefinition();
		// Iterate each pipe to get the best possible ifthen that maps to the current
		// database
		for (int i = 0; i < pipes.size(); i++) {
			Node pipe = (Node) pipes.get(i);
			NodeList ifs = pipe.getChildNodes();
			// We iterate through the ifthens
			// TODO: We can write the following loop using XPath.
			// For now we keep it as-is, for readability purposes
			for (int j = 0; j < ifs.getLength(); j++) {
				Vector modified = new Vector();
				Node ifthen = ifs.item(j);
				// This is the if node
				Node ifNode = ifthen.getFirstChild();
				Node thenNode = ifthen.getLastChild();
				if (isSatisfied(ifNode, fields)) {
					for (int k = 0; k < queries.length; k++) {
						QueryDefinition[] modifiedK = modifyQueryDefinition(thenNode, queries[k], cl[0]);
						//System.out.println("K="+k+"\tL="+modifiedK.length);
						for (int l = 0; l < modifiedK.length; l++) {
							modified.add(modifiedK[l]);
						}
					}
					queries = (QueryDefinition[]) modified.toArray(new QueryDefinition[0]);
					//System.out.println("Q="+queries.length);
					break; //stop processing this pipe
				}
				if (j == ifs.getLength() - 1) {
					// We reach this point only if NONE of the field conditions
					// was satisfied
					// At this point we check whether the pipe was required or not
					// If it was, then we return NULL because the query should not
					// be evaluated
				}
			}
		}
		if (queries.length == 1 && queries[0].getFields() == null)
			return null;
		MetaSearchQuery msq = new MetaSearchQuery();
		//msq.setQuery(queries[0]);
		//System.out.println("For c="+cl[0]+" => "+queries.length);
		msq.setQueries(queries);
		msq.setQueryCollections(cl);
		return msq;
	}

	/**
	 * Checks if q is present in the string array d
	 * 
	 * @param d
	 * @param q
	 * @return
	 */
	private boolean contains(String[] d, String q) {

		for (int j = 0; j < d.length; j++) {
			if (q.equals(d[j])) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Checks if the IF predicate can be satisfied for the given set of fields
	 * 
	 * @param ifNode
	 * @param supportedFields
	 * @return
	 */
	private boolean isSatisfied(Node ifNode, String[] supportedFields) {

		//System.out.println(ifNode.toString());
		NodeList fields = ifNode.getChildNodes();
		for (int i = 0; i < fields.getLength(); i++) {
			String f = fields.item(i).getFirstChild().getNodeValue().toLowerCase().trim();
			//System.out.println("F("+i+")="+f);
			if (!contains(supportedFields, f)) {
				//System.out.println("Field "+f+" not supported");
				return false;
			}
		}
		return true;
	}

	/**
	 * Modified the current QueryDefinition object, by adding the predicates that are defined in the thenNode
	 * 
	 * @param thenNode
	 * @param qd
	 */
	private QueryDefinition[] modifyQueryDefinition(Node thenNode, QueryDefinition qd, String db) {

		// There is only one OR (firstChild) followed by a list of ANDs
		// We take only the first AND for now.
		Node OR = thenNode.getFirstChild();
		Vector result = new Vector();
		// Node firstAND = OR.getFirstChild();
		NodeList ANDs = OR.getChildNodes();
		//System.out.println("We will create "+ANDs.getLength()+" new queries");
		for (int k = 0; k < ANDs.getLength(); k++) {
			Node currentAND = ANDs.item(k);
			NodeList words = currentAND.getChildNodes();
			QueryDefinition newqd = new QueryDefinition();
			newqd.setFields(qd.getFields());
			for (int i = 0; i < words.getLength(); i++) {
				String field = getField(words.item(i)).toLowerCase().trim();
				String term = getTerm(words.item(i)).toLowerCase().trim();
				if (field.equals("any") /* && db.equals("pubmed") */) {
					field = "body-of-text";
				}
				if (term.length() == 0)
					continue; // Empty value for the field
				QueryField[] existingFields = newqd.getFields();
				int idxField = getIndexOfExistingField(field, existingFields);
				// If the field is already set
				if (idxField != -1) {
					// ...modify the existing value of the field, by adding the field as an AND
					String existingValue = getExistingValue(field, existingFields);
					if (existingValue.length() > 0) {
						term = existingValue + " AND " + term;
					}
					existingFields[idxField].setValue(term);
					// Modify the QueryDefinition
					newqd.setFields(existingFields);
				} else {
					// ... create a new field and set it
					QueryField[] qf;
					int l = 0;
					if (existingFields == null) {
						qf = new QueryField[1];
						l = 0;
					} else {
						qf = new QueryField[existingFields.length + 1];
						// First copy the existing fields
						for (int j = 0; j < existingFields.length; j++) {
							qf[j] = existingFields[j];
						}
						l = existingFields.length;
					}
					// Then create a new entry for the field
					qf[l] = new QueryField();
					qf[l].setField(field);
					qf[l].setValue(term);
					// Modify the QueryDefinition
					newqd.setFields(qf);
				}
			}
			result.add(newqd);
		}
		//System.out.println("Create "+result.size()+" new queries");
		return (QueryDefinition[]) (result.toArray(new QueryDefinition[0]));
	}

	/**
	 * The value of the field in the QueryField array. Returns an empty string if the field does not exist
	 * 
	 * @param field
	 * @param qf
	 * @return
	 */
	private String getExistingValue(String field, QueryField[] qf) {

		if (qf == null)
			return new String();
		for (int i = 0; i < qf.length; i++) {
			if (qf[i].getField().equals(field)) {
				return qf[i].getValue();
			}
		}
		return new String();
	}

	/**
	 * Returns the index of the entry in the QueryField array that contains the specified field.
	 * 
	 * @param field
	 *            The field for which we seek the index
	 * @param qf
	 *            The QueryField array
	 * @return i where qf[i] is the QueryField with qf[i].getField == field. Returns -1 if the field does not exist
	 */
	private int getIndexOfExistingField(String field, QueryField[] qf) {

		if (qf == null)
			return -1;
		for (int i = 0; i < qf.length; i++) {
			if (qf[i].getField().equals(field)) {
				return i;
			}
		}
		return -1;
	}

	/**
	 * Raturns the text of a &lt;field&gt; element of a &lt;word&gt; node
	 * 
	 * @param wordNode
	 * @return
	 */
	private String getField(Node wordNode) {

		return wordNode.getFirstChild().getFirstChild().getNodeValue();
	}

	/**
	 * Raturns the text of a &lt;term&gt; element of a &lt;word&gt; node
	 * 
	 * @param wordNode
	 * @return
	 */
	private String getTerm(Node wordNode) {

		Node term = wordNode.getLastChild();
		if (term == null)
			return new String();
		Node termText = term.getFirstChild();
		if (termText == null)
			return new String();
		return termText.getNodeValue();
	}

	/**
	 * Helper function. It reads an XML file and returns the in-memory representation
	 * 
	 * It accepts only valid documents
	 * 
	 * @param MIxmlQuery
	 * @return @throws
	 *         FactoryConfigurationError
	 */
	private Document getXMLFromFile(String MIxmlQuery) throws FactoryConfigurationError {

		Document MIQuery = null;
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			factory.setValidating(true);
			factory.setNamespaceAware(true);
			factory.setCoalescing(true);
			factory.setIgnoringComments(true);
			factory.setIgnoringElementContentWhitespace(true);
			DocumentBuilder builder = factory.newDocumentBuilder();
			builder.setErrorHandler(new org.xml.sax.ErrorHandler() {

				// ignore fatal errors (an exception is guaranteed)
				public void fatalError(SAXParseException exception) throws SAXException {

					System.out.println("** Error" + ", line " + exception.getLineNumber() + ", uri " + exception.getSystemId());
					System.out.println("   " + exception.getMessage());
				}

				// treat validation errors as fatal
				public void error(SAXParseException e) throws SAXParseException {

					System.out.println("** Error" + ", line " + e.getLineNumber() + ", uri " + e.getSystemId());
					System.out.println("   " + e.getMessage());
					throw e;
				}

				// dump warnings too
				public void warning(SAXParseException err) throws SAXParseException {

					System.out.println("** Warning" + ", line " + err.getLineNumber() + ", uri " + err.getSystemId());
					System.out.println("   " + err.getMessage());
				}
			});
			InputSource inputSource = new InputSource(new StringReader(MIxmlQuery));
			MIQuery = builder.parse(inputSource);
		} catch (SAXException sxe) {
			// Error generated during parsing
			Exception x = sxe;
			if (sxe.getException() != null)
				x = sxe.getException();
			x.printStackTrace();
		} catch (ParserConfigurationException pce) {
			// Parser with specified options can't be built
			pce.printStackTrace();
		} catch (IOException ioe) {
			// I/O error
			ioe.printStackTrace();
		} catch (FactoryConfigurationError fce) {
			// Factory configuration error
			fce.printStackTrace();
		}
		return MIQuery;
	}
}