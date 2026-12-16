/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: QueryResult.java,v $
 * Revision 1.1  2003/06/29 18:31:26  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/02/09 19:32:16  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * This is the result of a MetaSearchQuery.
 * This class encapsulates all the CollectionQueryResults for each
 * collection that was specified in the MetaSearchQuery
 */

package edu.columbia.cs.sdarts.soapAPI;

public class QueryResult{

    private CollectionResult[] queryResults = null;

    /**
     * empty constuctor
     */
    public QueryResult(){
    }

    /**
     * Sets the query results for this object
     * @param crrs is an array of CollectionResults.  Each
     * CollectionResult is the result of performing the query on a
     * single collection.
     * @return none
     */
    public void setQueryResults( CollectionResult[] crrs ){
        this.queryResults = crrs;
    }

    /**
     * get the query results.
     * @param none
     * @return An array of CollectionResults.  Each CollectionResult
     * is the result of performing the query on a single collection.
     */
    public CollectionResult[] getQueryResults(){
        return this.queryResults;
    }
}
