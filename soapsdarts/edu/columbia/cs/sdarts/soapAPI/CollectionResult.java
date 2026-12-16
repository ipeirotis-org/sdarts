/**
 * SDARTS soap api.
 * @author Boyle M Lee
 *
 * $Log: CollectionResult.java,v $
 * Revision 1.1  2003/06/29 18:31:25  dli2test
 * *** empty log message ***
 *
 * Revision 1.5  2003/02/09 19:32:16  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * After a search in done, the results are put into 
 * objects for easy manipulation.  This represents the 
 * results of a query for a single Collection.
 */

package edu.columbia.cs.sdarts.soapAPI;

public class CollectionResult{

    private String queryString = null;
    private String collectionName = null;
    private int numMatches = 0;
    private CollectionResultRecord[] collectionResults = null;

    //empty constructor
    public CollectionResult(){
    }

    /**
     * This function retrieves the query string that was
     * used to query the server.
     *
     * @param none
     * @return the query string used for the query
     */
    public String getQueryString(){
        return this.queryString;
    }

    /**
     * This is used to set the query string used to
     * query the server.
     * @param s is the query string
     * @return none
     */
    public void setQueryString( String s ){
        this.queryString = s;
    }

    /**
     * Gets the name of the collection queried.
     * @param none
     * @return the name of the collection as a String
     */
    public String getCollectionName(){
        return this.collectionName;
    }

    /**
     * Sets the collection name for this CollectionResult
     * @param cn is the name of the collection
     * @return none
     */
    public void setCollectionName( String cn ){
        this.collectionName = cn;
    }

    /**
     * Get the number of matches for this query.
     * @param none
     * @return the number of matches that the query had 
     */
    public int getNumMatches(){
        return this.numMatches;
    }

    /**
     * Set the number of matches for this query.
     * @param num is the number of matches that the query had
     * @return none
     */
    public void setNumMatches( int num ){
        this.numMatches = num;
    }

    /**
     * Gets all the results records for this collection
     * @param none
     * @return An array of CollectionResultRecord.
     */
    public CollectionResultRecord[] getCollectionResults(){
        return this.collectionResults;
    }

    /**
     * Sets the result records for this collection
     * @param crr is the array of CollectionResultRecord
     * @return none
     */
    public void setCollectionResults( CollectionResultRecord[] crr ){
        this.collectionResults = crr;
    }
}
