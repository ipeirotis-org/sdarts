/**
 * SDARTS soap api
 * @author Boyle M Lee
 * 
 * $Log: MetaSearchQuery.java,v $
 * Revision 1.2  2003/11/02 22:39:18  dli2test
 * added support for joining multiple QueryDefinition objects 
 * to form one query.
 *
 * Revision 1.1  2003/06/29 18:31:26  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/02/09 19:32:16  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * This class represents a meta search query.  It is comprised of a 
 * QueryDefinition object, a String[] of collections to
 * query, as well as the URL as a String of the search server to use
 * for the query.  This object is given to the SdartsSearchService to
 * represent a query.  The server will then query each collection
 * specified by this object using the contents of the
 * QueryDefinition.  The server will only use the allowed fields from
 * those defined in the QueryDefintion to query each collection.  Each
 * collection has its own allowed fields to query.
 *
 */

package edu.columbia.cs.sdarts.soapAPI;

public class MetaSearchQuery{

    private String serverURL = null;
    private QueryDefinition query = null;
    private String [] queryCollections = null;
	private int maxResults = 0;
    private boolean useConjunctiveForm = false;
    private QueryDefinition[] queries = null;

    /**
     * empty constructor
     */
    public MetaSearchQuery(){ 
    }

    /**
     * Gets the QueryDefinition object that is
     * associated with this MetaSearchQuery
     * @return a QueryDefinition object
     * @param none
     */
    public QueryDefinition getQuery(){
        return this.query;
    }

    /**
     * Sets the QueryDefinition object for this
     * MetaSearchQuery.
     * @param query is the QueryDefinition object
     * @return none
     */
    public void setQuery( QueryDefinition query){
        this.query = query;
    }

    /**
     * Get the list of collections that the search server
     * should query.
     * @param none
     * @return a String[] consisting of the names of the collections.
     */
    public String[] getQueryCollections(){
        return this.queryCollections;
    }

    /**
     * Sets the array of collections to query
     * @param s is a String[] containing all the collections to query
     * @return none
     */
    public void setQueryCollections( String[] s ){
        this.queryCollections = s;
    }

    /**
     * Get the server url used for the query.  The search server will
     * default to http://db.cs.columbia.edu:8080/sdarts if not
     * specified.
     * @param none
     * @return the url as a String
     */
    public String getServerURL(){
        return this.serverURL;
    }

    /**
     * Sets the server url used for the query.  The search server will
     * default to http://db.cs.columbia.edu:8080/sdarts if not
     * specified 
     * @param s is the url of the server as a String
     * @return none
     */
    public void setServerURL( String s ){
        this.serverURL = s;
    }
    
	/**
	 * Get the maximum number of results field, this defaults to 100
	 * @param none
	 * @return the field as a String
	 */
	public int getMaxResults(){
		return this.maxResults;
	}

	/**
	 * set the maximum number of results field, this defaults to 100
	 * @param s the value for the field
	 * @return none
	 */
	public void setMaxResults( int x ){
		this.maxResults = x;
	}
	
	/**
	 * @return true if QueryField objects in the QueryDefintion object
	 * should be joined with AND (CNF), set to false if they should
	 * be joined using OR (DNF).  
	 */
	public boolean getUseConjunctiveForm()
	{
		return this.useConjunctiveForm;
	}
	
	public void setUseConjunctiveForm( boolean b )
	{
		this.useConjunctiveForm = b;
	}
	
	/**
	 * @return array of QueryDefintion objects
	 * that are used
	 */
	public QueryDefinition[] getQueries()
	{
		return this.queries;
	}
	
	/**
	 * @param queries array of query definition objects to be used
	 */
	public void setQueries(QueryDefinition[] queries)
	{
		this.queries = queries;
	}
}
