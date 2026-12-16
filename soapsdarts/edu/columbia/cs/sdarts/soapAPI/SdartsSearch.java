/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: SdartsSearch.java,v $
 * Revision 1.13  2004/05/03 22:02:09  dli2test
 * *** empty log message ***
 *
 * Revision 1.12  2004/04/13 23:42:56  dli2test
 * bug fix for classification attribute
 *
 * Revision 1.11  2004/04/04 18:57:31  dli2test
 * bug fix for classification attribute
 *
 * Revision 1.10  2004/03/29 00:59:11  dli2test
 * *** empty log message ***
 *
 * Revision 1.9  2004/03/28 15:51:26  dli2test
 * added support for setting and getting classification for web collections
 *
 * Revision 1.8  2003/11/26 03:21:04  dli2test
 * query feedback
 *
 * Revision 1.7  2003/11/02 22:39:18  dli2test
 * added support for joining multiple QueryDefinition objects 
 * to form one query.
 *
 * Revision 1.6  2003/10/24 04:33:06  dli2test
 * *** empty log message ***
 *
 * Revision 1.5  2003/10/21 05:25:43  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/10/08 04:30:28  dli2test
 * added (get/set)Fields to QueryDefinition,
 * fixed numerous bugs
 *
 * Revision 1.3  2003/10/04 16:50:48  dli2test
 * Created a "doc" directory with the documentation.
 * 
 * Made minor changed to ExampleTest.java 
 * 
 * Changed default sdarts server to sdarts.cs.columbia.edu:9090/sdarts
 *
 * Revision 1.2  2003/07/08 21:34:39  dli2test
 * *** empty log message ***
 *
 * Revision 1.1  2003/06/29 18:31:27  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/06/27 04:51:55  dli2test
 * Removed useless imports
 *
 * Revision 1.3  2003/02/09 19:32:17  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 *
 * This is the sdarts search service.  All public scoped methods can
 * be called using soap messaging to perform SDARTS queries. 
 */

package edu.columbia.cs.sdarts.soapAPI;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.omg.CORBA.IntHolder;
import org.xml.sax.InputSource;

import edu.columbia.cs.sdarts.client.SDARTSBean;
import edu.columbia.cs.sdarts.dbselection.util.ContentSummaryHandler;
import edu.columbia.cs.sdarts.webclient.SDARTSClient_utilities;

import edu.columbia.cs.snowball.*;
import java.io.*;

import org.htmlparser.util.NodeIterator;
import org.htmlparser.util.ParserException;

import org.htmlparser.Node;
import org.htmlparser.Parser;

public class SdartsSearch{

	public static class StringExtractor 
	{
	  private String resource;
	  public StringExtractor(String resource) 
	  {
		this.resource = resource;
	  }
	  public String extractStrings() throws ParserException 
	  {
		Parser parser = new Parser(resource);
		parser.addScanner(new org.htmlparser.scanners.ScriptScanner());
		Node node;
		StringBuffer results= new StringBuffer();
		for (NodeIterator i = parser.elements();i.hasMoreNodes();) 
		{
		  node = i.nextNode();
		  if (! (node instanceof org.htmlparser.tags.ScriptTag) )
		  	results.append(node.toPlainTextString());
		}
		return results.toString();
	  }
	} 

    private final String[] searchServers = 
               new String[]{ "http://sdarts.cs.columbia.edu:9090/sdarts" };
//				 new String[]{ "http://localhost:8082/sdarts" };

//    private String serverURL =  "http://db.cs.columbia.edu:8080/sdarts";

//    private SDARTSBean serviceBean = null;

    private HashMap collectionNames = null;

    //empty constructor.
    public SdartsSearch(){}
    
    /**
     * get all the possible search servers.
     * @return an array of all the possible search servers.
     */
    public String[] getSdartsSearchServers(){
        return this.searchServers;
    }

    /**
     * set the search server
     * @param serverURL is the url of the server as a String.  This
     * defaults to http://db.cs.columbia.edu:8080/sdarts
     *
     * DEPRECATED...There is no session keeping, so each function call
     * must provide its own serverURL
     
    public void setSdartsSearchServer( String serverURL ){
        try{
            this.serverURL = serverURL;
            this.serviceBean = new SDARTSBean( serverURL );
        }catch( Exception e ){
            e.printStackTrace();
        }
    }
    */

    /**
     * get a list of all the searchable collections
     *
     * @param serverURL is the url used for the search in String form
     * @return an array with the short names for all the
     * available collections.
     */
    public String[] getSearchableCollections( String serverURL){        

        String[] collections = new String[]{};
        SDARTSClient_utilities util = new SDARTSClient_utilities();
        this.collectionNames = new HashMap();

        try{
            //create a serviceBean
            SDARTSBean serviceBean = new SDARTSBean( serverURL );
//            if( this.serviceBean == null )
//                this.serviceBean = new SDARTSBean( this.serverURL );

            //util return an array of collection code name1, collection
            //name1, collection code name2, collection name2, etc
            String [] collectionDescriptions = util.parseCollectionInfo(
                serviceBean.getSubcollectionInfo() );

            for( int i = 0; i < collectionDescriptions.length; i+=2){
                this.collectionNames.put( collectionDescriptions[ i ],
                                          collectionDescriptions[ i+1 ] );
            }            
            collections = ( String[] )this.collectionNames.keySet().toArray( new String[0] );
            
        }catch( Exception e ){
            e.printStackTrace();
        }

        return( collections );
    }

    /**
     * get more information regarding a particular collection.
     * @param collecttionShortName is obtained from using
     * getSearchCollections
     * @param serverURL is the url used for the search in String form
     * @return a SdartsCollection object.
     */
    public SdartsCollection getCollectionData( String collectionShortName,
                                               String serverURL )
        throws Exception{
        
        SdartsCollection rv = null;

        rv = new SdartsCollection();

        //create a serviceBean
        //SDARTSBean serviceBean = new SDARTSBean( serverURL );
//            if( this.serviceBean == null )
//                this.serviceBean = new SDARTSBean( this.serverURL );

        //make sure this instance nows all the search collections
        if( this.collectionNames == null )
            getSearchableCollections( serverURL );
        
        
        String metadata = new
            SDARTSBean(serverURL).getPropertyInfo( collectionShortName );
        System.out.println(metadata);
        
        SDARTSClient_utilities cu = new SDARTSClient_utilities();
        
        HashMap values = cu.parseMetadata( metadata,
                                           serverURL);
        
        rv.setShortName( collectionShortName );
        rv.setLongName( (String)this.collectionNames.get( collectionShortName ) );
        
        String ab = (String)values.get( "abstract" );
        String ra = (String)values.get( "ranking-algorithm-id" );
        String link = (String)values.get( "linkage" );
        String lastmod = (String)values.get( "date-changed" );
        String lang = (String)values.get( "source-language" );
        String contentSummary = (String)values.get(
            "content-summary-linkage" );
        Vector sw = (Vector)values.get( "stop-word-list" );
        Vector qf = (Vector)values.get("fields-supported" );
        String classification = (String)values.get( "classification" );
        
        if( ab != null )
            rv.setCollectionAbstract( ab );
        if( ra != null )
            rv.setRankAlgorithm( ra );    
		if( classification != null )
			rv.setClassification( classification );
        if( link != null )
            rv.setLinkage( link );
        if( lastmod != null )
            rv.setLastModified( lastmod );
        if( lang != null )
            rv.setLanguage( lang );
        if( contentSummary != null )
            rv.setContentSummary( contentSummary );
        if( sw != null )
            rv.setStopWords( (String[])sw.toArray( new String[0] ));
        if( qf != null )
            rv.setQueryFields( (String[])qf.toArray( new String[0] ) );
		if( classification != null )
			rv.setClassification( classification );
        
        String qparts = (String)values.get( "query-parts-supported" );
        ArrayList qpartsArray = new ArrayList();
        if( qparts != null ){
            if( qparts.indexOf("F") > -1 ){
                qpartsArray.add( "filters" );
                rv.setFilterSupported( true );
            }
            if( qparts.indexOf("R") > -1 ){
                qpartsArray.add( "ranking" );
                rv.setRankSupported( true );
            }
            rv.setQueryParts( (String[])qpartsArray.toArray( new String[0] ) ); 
        }
        
        return rv;
    }
    
    /**
     * Given a collection short name, this function will get the
     * collection's content summary.  The content summary is a ( word,
     * value ) tuple.  The value indicates how many times word appears
     * in the collection.
     *
     * @param collectionName is the string form of the collection's
     * name
     * @param serverURL is the url used for the search in String form
     * @return a 2D string array of word/value pairs.  the values are
     * numerical values represented by String.  String[x][2].
     */  
    public String[][] getCollectionContentSummary( String collectionName, 
                                                   String serverURL )
        throws Exception{
        SdartsCollection sc = getCollectionData( collectionName, serverURL );

		String contentSummaryURL = sc.getContentSummary();
		if (contentSummaryURL==null) {
			return new String[0][2];
		}
        HashMap contentSummary = ContentSummaryHandler.index(
            new java.net.URL( sc.getContentSummary() ) );

        java.util.Set keys = contentSummary.keySet();
        String[][] wordValues = new String[ keys.size() ][ 2 ];

        int i = 0;
        for( java.util.Iterator it = keys.iterator(); it.hasNext(); ){
            wordValues[ i ][ 0 ] = (String) it.next();
            wordValues[ i ][ 1 ] = ((Integer) contentSummary.get( wordValues[ i ][ 0 ] )).toString();

            i++;
        }
        return wordValues;
    }
        
    /**
     * this is a private mehod used to determine the supported query
     * fields of a collection.  Takes as arguments the defined field
     * value pairs of a query definition and the supported fields of a
     * collection. It then returns a vector consisting only of the 
     * field value pairs that are supported by the collection.
     */
    private Vector createSupportedQueryFieldValuePairs( String[] definedFieldValuePairs,
                                                        String[] supportedFields ){
        Vector fields = new Vector();
        Vector supportedAndDefinedFieldValuePairs = new Vector();

        for( int i = 0; i < supportedFields.length; i++ )
            fields.add( supportedFields[ i ] );
        
        for( int i = 0; i < definedFieldValuePairs.length; i+=2 ){
            if( fields.contains( definedFieldValuePairs[ i ] ) ){
                supportedAndDefinedFieldValuePairs.add(
                    definedFieldValuePairs[ i ] );
                supportedAndDefinedFieldValuePairs.add(
                    definedFieldValuePairs[ i+1 ] );
            }
        }

        return supportedAndDefinedFieldValuePairs;
    }

    /**
     * Determine the used fields in a query definition object
     * @param qd is the query definition object.
     */
    private String[] determineUsedFieldValuePairs( QueryDefinition qd )
    {
		QueryField[] 		fields		= qd.getFields();
		String[] 			usedFields 	= new String[512];
		int					length		= 0;
		
        if( qd.getAny() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_ANY;
			length++;
			usedFields[ length ] = qd.getAny();
			length++;
		}

		if( qd.getBodyOfText() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_BODYOFTEXT;
			length++;
			usedFields[ length ] = qd.getBodyOfText();
			length++;
		}
		if( qd.getSubject() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_SUBJECT;
			length++;
			usedFields[ length ] = qd.getSubject();
			length++;
		}
		if( qd.getDescription() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_DESCRIPTION;
			length++;
			usedFields[ length ] = qd.getDescription();
			length++;
		}

		if( qd.getAuthor() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_AUTHOR;
			length++;
			usedFields[ length ] = qd.getAuthor();
			length++;
		}
		if( qd.getCreator() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_CREATOR;
			length++;
			usedFields[ length ] = qd.getCreator();
			length++;
		}

		if( qd.getTitle() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_TITLE;
			length++;
			usedFields[ length ] = qd.getTitle();
			length++;
            
		}

		if( qd.getLanguage() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_LANGUAGE;
			length++;
			usedFields[ length ] = qd.getLanguage();
			length++;
		}

		if( qd.getLinkage() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_LINKAGE;
			length++;
			usedFields[ length ] = qd.getLinkage();
			length++;
		}
		if( qd.getIdentifier() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_IDENTIFIER;
			length++;
			usedFields[ length ] = qd.getIdentifier();
			length++;
		}

		if( qd.getLinkageType() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_LINKAGETYPE;
			length++;
			usedFields[ length ] = qd.getLinkageType();
			length++;
		}
		if( qd.getFormat() != null ){
			usedFields[ length ] = QueryDefinition.FIELD_FORMAT;
			length++;
			usedFields[ length ] = qd.getFormat();
			length++;
		}

		if ( fields != null )
		{
			for(int i = 0; i < fields.length; i ++)
			{
				usedFields[length] 	= fields[i].getField();
				length++;
				usedFields[length]	= fields[i].getValue();
				length++;
			}
		}
		
		String[] usedFieldValuePairs = new String[ length ];
		
		for( int i = 0; i < length; i++ )
			usedFieldValuePairs[ i ] = usedFields[ i ];

		return usedFieldValuePairs;
    }

	/**
	 * this internal function creates a query based on potentially
	 * multiple queries residing within the MetaSearchQuery object
	 * @param msq
	 * @param cu
	 * @param cInfo
	 * @return
	 * @throws Exception
	 */
	private String CreateXMLFilter( MetaSearchQuery msq, SDARTSClient_utilities cu, SdartsCollection cInfo ) throws Exception
	{
		QueryDefinition[] qd;
		String			  filter = "";
		
		if ( !cInfo.isFilterSupported() )
			return "";
		
		if ( msq.getQueries() == null )
			qd = new QueryDefinition[] { msq.getQuery() };
		else
			qd = msq.getQueries();
			
		for(int i = 0; i < qd.length; i ++)
		{
			Vector fieldValuePairs = createSupportedQueryFieldValuePairs(
				determineUsedFieldValuePairs( qd[i] ), cInfo.getQueryFields() );
				
			// concatenate the filters to create a binary tree
			if ( i == 0 )
				filter = cu.makeQueryFilter( fieldValuePairs, !msq.getUseConjunctiveForm() );
			else
			{
				filter =  "     <starts:filter>\n" + filter;
				if ( msq.getUseConjunctiveForm() )
					filter += "     <starts:boolean-op name='and'/>\n";
				else
					filter += "     <starts:boolean-op name='or'/>\n";
				filter += cu.makeQueryFilter( fieldValuePairs, !msq.getUseConjunctiveForm() );
				filter += "     </starts:filter>\n";
			}
		}
		
		return filter;
	}
	
    /** 
     * this internal function performs an SDARTS query on a single
     * collection.
     */
    private CollectionResult doSingleCollectionQuery( 
    	MetaSearchQuery msq,
        String collection,
        String serverURL) throws Exception
    {
        int maxResults = msq.getMaxResults();

        //if user doesn't set maxResults, then default to 100
        if( maxResults == 0 )
            maxResults = 100;

        SdartsCollection cInfo = getCollectionData( collection, serverURL );

        SDARTSClient_utilities cu = new SDARTSClient_utilities();

        //create vector of fields and values that is supported by this
        //collection and specified in the query definition.  the vector is used in the query.
//        Vector fieldValuePairs = createSupportedQueryFieldValuePairs(
//            determineUsedFieldValuePairs( qd ), cInfo.getQueryFields() );


        //create a serviceBean
        SDARTSBean serviceBean = new SDARTSBean( serverURL );
//            if( this.serviceBean == null )
//                this.serviceBean = new SDARTSBean( this.serverURL );
        
        String XMLQuery = cu.makeQueryHeader( maxResults ) +
            this.CreateXMLFilter(msq, cu, cInfo) +
            //(cInfo.isRankSupported() ? cu.makeQueryRanking( fieldValuePairs ) : "") +
            cu.makeQuerySources( new String[]{ collection } ) +
            cu.makeQueryFooter();

        //test
        //System.out.println( XMLQuery );
        //end test

        String queryResult = serviceBean.search(null,XMLQuery,
                                                     new IntHolder(),maxResults);
        
        SdartsQueryResultsHandler parser = new
            SdartsQueryResultsHandler();

        //test
//        System.out.println( queryResult );
        //end test

        parser.parse( new InputSource( new ByteArrayInputStream(
            queryResult.getBytes() ) ) );

        //Testing purposes
//        System.out.println( "Results after parsing" );
//        CollectionResult cr = parser.getQueryResult();
//        CollectionResultRecord[] records = cr.getCollectionResults();
//        System.out.println( "Found "+records.length+" results" );
//        for( int j = 0; j < records.length; j++ ){
//            System.out.println( records[ j ].getAuthor() );
//            System.out.println( records[ j ].getTitle() );
//            System.out.println( records[ j ].getSourceURL() );
//            System.out.println( "\n" );
//        }
        //end test
        
		return parser.getQueryResult();
    }
    
    /**
     * This performs a query given a MetaSearchQuery object.
     * @param msq is the MetaSearchQuery object that should be used to
     * query.
     * @param serverURL is the url used for the search in String form
     * @return a QueryResult object containing all the results of the
     * MetaSearchQuery.
     */
    public QueryResult doQuery( MetaSearchQuery msq, String serverURL ) throws Exception
    {
		MetaSearchQuery[] msqs = { msq };
		
		return doQueries( msqs, serverURL );
    }
       
	/**
	 * This performs a series of queries given a collection of MetaSearchQuery objects.
	 * @param msqs is the array of MetaSearchQuery objects that should be used to
	 * query.
	 * @param serverURL is the url used for the search in String form
	 * @return a QueryResult object containing the results of all queries
	 */
	public QueryResult doQueries( MetaSearchQuery[] msqs, String serverURL )	throws Exception
	{
		Vector collectionResults = new Vector();
		
		for( int i = 0; i < msqs.length; i ++ )
		{
			//QueryDefinition qd = msqs[i].getQuery();
	
			String[] collectionsToQuery = msqs[i].getQueryCollections();
	        
			for( int j = 0; j < collectionsToQuery.length; j++ ){
				collectionResults.add( doSingleCollectionQuery( msqs[i],
													   	collectionsToQuery[ j ],
																serverURL ) );
			} 
		}
	        
		QueryResult qr = new QueryResult();
		qr.setQueryResults( (CollectionResult[])collectionResults.toArray( new
			CollectionResult[0] ) );
		return( qr );
	}
	
	public MetaSearchQuery doFeedback(MetaSearchQuery sentQuery, 
							   QueryResult previousResults, 
							   double[] scores, 
							   CollectionResultRecord[] respectiveDocuments) throws Exception
	{
		try
		{
			// sentQuery will be modified directly since the call
			// is made over SOAP anyway
			String[] collectionsToQuery = sentQuery.getQueryCollections();
			
			GetQueries_PortType qxtract = (new QXtractServiceLocator()).getTnsGetQueries_PortType();
			
			String[] samples = new String[respectiveDocuments.length];
			
			for( int i = 0; i < respectiveDocuments.length; i++ )
				samples[i] = GetURLContent( respectiveDocuments[i].getSourceURL() );

			java.lang.String[] feedback = qxtract.getQueriesFromExamples( 
								samples, scores, 3);
								
			for( int i = 0; i < feedback.length; i ++ )
			{
				feedback[i] = feedback[i].replaceAll("^\\{(.*)\\}$", "$1");
			}

			// return null if no queries were determined							
			if ( feedback == null )
				return null;
			else if ( feedback.length == 0 )
				return null;
			else if ( feedback[0] == " " )
				return null;
			{
				// transform the query to be a
				// combination of query definition objects
				if ( sentQuery.getQuery() != null && sentQuery.getQueries() == null )
					sentQuery.setQueries(new QueryDefinition[] {sentQuery.getQuery()} );
					
				// OR of ANDs
				if ( !sentQuery.getUseConjunctiveForm() )
				{
					// go through each query in disjunction/conjunction
					for( int i = 0; i < sentQuery.getQueries().length; i ++)
					{
						QueryDefinition qd = sentQuery.getQueries()[i];
						
						// add a new field
						AddBodyOfTextFieldToQuery(qd, feedback[0]);
					}
				}
				else // AND of ORs
				{
					// add another query definition
					QueryDefinition[] qd = new QueryDefinition[sentQuery.getQueries().length + 1];
					
					// copy existing queries
					for( int i = 0; i < qd.length - 1; i ++ )
						qd[i] = sentQuery.getQueries()[i];
						
					qd[qd.length - 1] = new QueryDefinition();
					
					// add a new query;
					AddBodyOfTextFieldToQuery(qd[qd.length-1], feedback[0]);
					
					sentQuery.setQueries( qd );
				}
			}
		} 
		catch(Exception e)
		{
			throw e;
		}
		
		return sentQuery;
	}		
	
	private static void AddBodyOfTextFieldToQuery(QueryDefinition qd, String value)
	{
		// add an extra field to each query definition
		QueryField[] qf; 
		if ( qd.getFields() == null )
		{
			qf = new QueryField[1];
			qd.setFields(qf);
		}
		else
			qf = new QueryField[qd.getFields().length + 1];
			
		qf[qd.getFields().length-1] = new QueryField();
						
		// copy existing fields
		for ( int i = 0; i < qf.length - 1; i ++ )
			qf[i] = qd.getFields()[i];
			
		qf[qf.length-1].setField(QueryDefinition.FIELD_BODYOFTEXT);
		qf[qf.length-1].setValue(value);
	}
	
	private static String GetURLContent(String sourceURL) throws IOException, ParserException
	{
		sourceURL = sourceURL.replaceAll( "&amp;", "&" );
		sourceURL = sourceURL.replaceAll("\\\\", "/");

		StringExtractor	se = new StringExtractor(sourceURL);
		
		return se.extractStrings();
/*			
			java.net.URL url = new java.net.URL(sourceURL.toString());
			
			BufferedReader br =
				new BufferedReader (
					new InputStreamReader ( url.openStream()));
						
			StringBuffer sb = new StringBuffer();
			String line = null;
			
			while ( (line = br.readLine()) != null )
			{
  				sb.append (line);
  				sb.append ("\n");
			}
  				
  			return sb.toString(); 
		} */
	}
       
    /**
     * A simple main method use to test this class as a singleton
     */
    public static void main( String args[] ){
        SdartsSearch program = new SdartsSearch();
        
        String[] servers = program.getSdartsSearchServers();
		//String[] servers = {"http://localhost:8082/sdarts"};
        System.out.println( "<< all Search Servers >>" );
        for( int i = 0; i< servers.length; i++ )
            System.out.println( servers[ i ] );
       
        //test getting the collections...returns array of shortnames.
        String[] collections = program.getSearchableCollections( servers[0] );
        System.out.println( "<< all Searchable collections >>" );
        for( int i = 0; i< collections.length; i++ )
            System.out.println( collections[ i ] );

		String col = "pubmed";

        try{
            System.out.println( "<< collection info >>" );
            //test the getCollectionData method
            SdartsCollection c = program.getCollectionData( col, servers[ 0 ] );
            System.out.println( c.getShortName() );
            System.out.println( c.getLongName() );
            System.out.println( c.getCollectionAbstract() );
            System.out.println( c.getRankAlgorithm() );
            System.out.println( c.getLinkage() );
            System.out.println( c.getLastModified() );
            System.out.println( c.getLanguage() );
            System.out.println( c.getContentSummary() );
            System.out.println( c.getClassification() );
            String[] sws = c.getStopWords();
            if ( sws != null )
            {
            	for( int i = 0; i < sws.length; i++ )
                	System.out.println( sws[ i] );
            }
            String[] qparts = c.getQueryParts();
            for( int i = 0; i < qparts.length; i++ )
                System.out.println( qparts[ i] );
            String[] qfields = c.getQueryFields();
            for( int i = 0; i < qfields.length; i++ )
                System.out.println( qfields[ i] );

            String wordValues[][] = program.getCollectionContentSummary( col, servers[0] );
            for( int i = 0; i < wordValues.length; i++ )
                System.out.println( wordValues[ i ][ 0 ] +" "+wordValues[ i ][ 1 ] );
        }catch( Exception ex ){
            ex.printStackTrace();
        }

        //do a query
        System.out.println( "<< queryDefinition >>" );
        QueryDefinition qd = new QueryDefinition();
        //qd.setAny( "breast cancer" );
        qd.setAuthor( "john" );
        qd.setLinkage( "i don't know" );
		qd.setBodyOfText( "cancer" );
        //qd.setTitle( "test" );

        String[] used = program.determineUsedFieldValuePairs( qd );
        for( int i = 0; i<used.length; i++ )
            System.out.println( used[ i ] );
            
        MetaSearchQuery msq = new MetaSearchQuery();
        msq.setQueries( new QueryDefinition[] {qd, qd} );
		msq.setUseConjunctiveForm(false);
        //msq.setQueryCollections( collections );
        msq.setQueryCollections(new String[] {"pubmed"});

        try{
            QueryResult result = program.doQuery( msq, servers[0] );
            CollectionResult qr[] = result.getQueryResults();
            
            for( int i = 0; i < qr.length; i++ ){
                System.out.println( "\n\n<<<<<<< HERE'S THE RESULTS >>>>>>>" );
                System.out.println( qr[ i ].getCollectionName() );
                System.out.println( qr[ i ].getQueryString() );
                System.out.println( "Number of matches: "+qr[ i ].getNumMatches() );

                
                CollectionResultRecord[] records = qr[ i ].getCollectionResults();
                System.out.println( "Found "+records.length+" results" );
                for( int j = 0; j < records.length; j++ ){
                    System.out.println( records[ j ].getAuthor() );
                    System.out.println( records[ j ].getTitle() );
                    System.out.println( records[ j ].getSourceURL() );
                    System.out.println( "\n" );
                }
                
                if ( records.length >= 3)
                {
					program.doFeedback(msq, result, new double[] {2, 1, -2}, 
                		new CollectionResultRecord[] {records[0], records[1], records[2]});
                }
            }
        }catch( Exception e ){
            e.printStackTrace();
        }
    }
}
