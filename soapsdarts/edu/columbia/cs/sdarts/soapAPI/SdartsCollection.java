/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: SdartsCollection.java,v $
 * Revision 1.3  2004/03/29 00:59:11  dli2test
 * *** empty log message ***
 *
 * Revision 1.2  2004/03/28 15:49:38  dli2test
 * Added set and get methods for classification
 *
 * Revision 1.1  2003/06/29 18:31:26  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/02/09 19:32:17  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * logical representation of a SDARTS collection.
 * contains the collection name, and its metadata
 **/
package edu.columbia.cs.sdarts.soapAPI;

public class SdartsCollection{

    private String shortName = null;
    private String longName = null;
    private String collectionAbstract = null;
    private String rankAlgorithm = null;
    private String linkage = null;
    private String lastModified = null;
    private String language = null;
    private String[] stopWords = null;
    private String[] queryFields = null;
    private String[] queryParts = null;
    private String contentSummary = null;
	private String classification = null;

    private boolean filterSupported;// = false;
    private boolean rankSupported;// = false;

    /**
     * Empty Constructor
     */
    public SdartsCollection() {
    }

    /**
     * Get the shortname for the collection.  This is the name used in
     * queries to the server.
     * @param none
     * @return the short name of the collection as a String
     */
    public String getShortName(){
        return this.shortName ;
    }  

    /**
     * Set the shortname for the collection.  This is the name used in
     * queries to the server.
     *
     * @param s is the shortname for the collection
     * @return none
     */
    public void setShortName( String s ){
        this.shortName = s;
    }

    /**
     * Get the long name for the collections.  This is a more
     * descriptive name compared to the short name
     * @param none
     * @return long name as a string
     */
    public String getLongName(){
        return this.longName ;
    }  

    /**
     * Set the long name for the collections.  This is a more
     * descriptive name compared to the short name     *
     * @param s is the long name to use for this collection
     * @return none
     */
    public void setLongName ( String s ){
        this.longName = s;
    }

    /**
     * Get the abstract for this collection
     * @param none
     * @return the abstract as a String
     */
    public String getCollectionAbstract (){
        return this.collectionAbstract ;
    }  

    /**
     * Set the abstract for this collection
     * @param s is the abstract for the collection
     * @return none
     */
    public void setCollectionAbstract ( String s ){
        this.collectionAbstract = s;
    }

    /**
     * Get the rank algorithm used by this collection, if any.
     * @param none
     * @return the rank algorithm used.  Returns an empty string if no
     * rank algorithm
     */
    public String getRankAlgorithm (){
        return this.rankAlgorithm ;
    }  

    /**
     * Set the rank alogrithm used by this collection
     * @param s is the rank algorithm
     * @return none
     */
    public void setRankAlgorithm ( String s ){
        this.rankAlgorithm = s;
    }

    /**
     * Get the linkage of this collection
     * @param none
     * @return the linkage as a String
     */
    public String getLinkage(){
        return this.linkage ;
    }  

    /**
     * set the linkage for this collection
     * @param s is the linkage 
     * @return none
     */
    public void setLinkage ( String s ){
        this.linkage = s;
    }

    /**
     * Get when this collection was last modified as a date
     * represented by a String
     * @param none
     * @return the String form of when this collection was last modified.
     */
    public String getLastModified (){
        return this.lastModified ;
    }  

    /**
     * Set when this collection was last modified.
     * @param s is the date the collection was last modified.
     * @return none
     */
    public void setLastModified ( String s ){
        this.lastModified = s;
    }

    /**
     * Get the lanuage(s) supported by this collection.  If more than
     * one, the return string will be comma delimited.
     * @param none
     * @return string of language(s)
     */
    public String getLanguage (){
        return this.language ;
    }  

    /**
     * Set the lanuage(s) supported by this collection.  To set more
     * than more language, use a comma delimited string.
     * @param s is the language(s) supported.
     * @return none
     */
    public void setLanguage ( String s ){
        this.language = s;
    }

    /**
     * Get the list of stop words from this collection. 
     * @param none
     * @return an array of all the stop words.  the array is empty if
     * there are no stopwords.
     */
    public String[] getStopWords (){
        return this.stopWords ;
    }  

    /**
     * set the array of stop words for this collection
     * @param s is a array of Strings representing the stops words of
     * the collection
     * @return none
     */
    public void setStopWords ( String[] s ){
        this.stopWords = s;
    }

    /**
     * Get the list of query fields supported by this collection.
     * @param none
     * @return an array of strings representing the fields suppported
     * by this collections to query upon
     */
    public String[] getQueryFields (){
        return this.queryFields ;
    }  

    /**
     * Set this list of queryfields supported by this collection.
     * @param s is an array of query fields as Strings
     * @return none
     */
    public void setQueryFields ( String[] s ){
        this.queryFields = s;
    }

    /**
     * Get the list of query parts supported by this collection
     * @param none 
     * @return s is a array lof query parts as Strings
     */
    public String[] getQueryParts (){
        return this.queryParts ;
    }  

    /**
     * Get the list of query parts supported by this collection
     * @param s is an array of Strings representing the query parts
     * @return none
     */
    public void setQueryParts ( String[] s ){
        this.queryParts = s;
    }

    /**
     * Get the content summary link
     * @return string representing the content summar link
     */
    public String getContentSummary(){
        return this.contentSummary;
    }

    /**
     * Set the content summary link for this collection
     * @param s is the link for the content summary
     */
    public void setContentSummary( String s){
        this.contentSummary = s;
    }

    /**
     * Set the boolean value that determines if this collections
     * supports filters in its queries
     * @param b is the boolean value
     * @return none
     */
    public void setFilterSupported( boolean b ){
        this.filterSupported = b;
    }

    /**
     * Is true if this collections supports filters is its queries,
     * false otherwise.
     * @param none
     * @return t/f
     */
    public boolean isFilterSupported(){
        return this.filterSupported;
    }

    /**
     * Set the boolean value that determines if this collection
     * supports ranking in its queries
     * @param b is the boolean value
     * @return none
     */
    public void setRankSupported( boolean b ){
        this.rankSupported = b;
    }

    /**
     * Is true if this collections supports ranking in it queries,
     * false otherwise
     * @param none
     * @return t/f
     */
    public boolean isRankSupported(){
        return this.rankSupported;
    }
    
	/**
	* sets or gets classification values for collection
	*/
    public void setClassification(String val)
    {
    	this.classification = val;
    }
    
    public String getClassification()
    {
    	return this.classification;
    }
}
