/**
 * SdartsSearch.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public interface SdartsSearch extends java.rmi.Remote {
    
    /**
     * get all the possible search servers.
     * @return an array of all the possible search servers.
     */
    public java.lang.String[] getSdartsSearchServers() throws java.rmi.RemoteException;
    
    /**
     * get a list of all the searchable collections
     * @return an array with the short names for all the
     * available collections.
     */
    public java.lang.String[] getSearchableCollections(java.lang.String in0) throws java.rmi.RemoteException;

    /**
     * get more information regarding a particular collection.
     * @param collecttionShortName is obtained from using
     * getSearchCollections
     * @return a SdartsCollection object.
     */
    public edu.columbia.cs.sdarts.SdartsCollection getCollectionData(java.lang.String in0, java.lang.String in1) throws java.rmi.RemoteException;

    /**
     * Given a collection short name, this function will get the
     * collection's content summary.  The content summary is a ( word,
     * value ) tuple.  The value indicates how many times word appears
     * in the collection.
     *
     * @param collectionName is the string form of the collection's
     * name
     * @return a 2D string array of word/value pairs.  the values are
     * numerical values represented by String.  String[x][2].
     */  
    public java.lang.String[][] getCollectionContentSummary(java.lang.String in0, java.lang.String in1) throws java.rmi.RemoteException;

    /**
     * This performs a query given a MetaSearchQuery object.
     * @param msq is the MetaSearchQuery object that should be used to
     * query.
     * @return a QueryResult object containing all the results of the
     * MetaSearchQuery.
     */
    public edu.columbia.cs.sdarts.QueryResult doQuery(edu.columbia.cs.sdarts.MetaSearchQuery in0, java.lang.String in1) throws java.rmi.RemoteException;
	
	/**
	 * This performs a series of queries given a collection of MetaSearchQuery objects.
	 * @param msqs is the array of MetaSearchQuery objects that should be used to
	 * query.
	 * @param serverURL is the url used for the search in String form
	 * @return a QueryResult object containing the results of all queries
	 */
	public edu.columbia.cs.sdarts.QueryResult doQueries(edu.columbia.cs.sdarts.MetaSearchQuery[] in0, java.lang.String in1) throws java.rmi.RemoteException;
	
	/**
	 * 
	 * @param in0 the orignal Meta Search Query
	 * @param in1 the results returned by the original Meta Search Query
	 * @param in2 weights associated with results in the feedback
	 * @param in3 query results that should be fed back for additional processing
	 * @return modified Meta Search Query
	 * @throws java.rmi.RemoteException
	 */
	public edu.columbia.cs.sdarts.MetaSearchQuery doFeedback(edu.columbia.cs.sdarts.MetaSearchQuery in0, edu.columbia.cs.sdarts.QueryResult in1, double[] in2, edu.columbia.cs.sdarts.CollectionResultRecord[] in3) throws java.rmi.RemoteException;

}
