/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: CollectionResultRecord.java,v $
 * Revision 1.1  2003/06/29 18:31:25  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/02/09 19:32:16  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * This class represents one result record returned in 
 * a MetaSearchQuery for a single collection.  
 * The record is comprised of a Title, Author, and URL
 */

package edu.columbia.cs.sdarts.soapAPI;

public class CollectionResultRecord{

    private String title = null;
    private String author = null;
    private String sourceURL = null;

    /** 
     * Empty constructor
     */
    public CollectionResultRecord(){
    }

    /**
     * Sets the Title of the result record.
     * @param s is the result record title
     * @return none
     */
    public void setTitle( String s ){
        this.title = s;
    }
   
    /**
     * Gets this title for this result record
     * @param none
     * @return the title of the record as a String
     */
    public String getTitle(){
        return this.title;
    }

    /**
     * This sets the Author for the result record.
     * @param s is the author as a String
     * @return none
     */
    public void setAuthor( String s ){
        this.author = s;
    }

    /**
     * Get the author for this result record.
     * @param none
     * @return the author for the record as a String
     */
    public String getAuthor(){
        return this.author;
    }

    /**
     * Sets the url for the source of the result record.
     * @param s is the url for the record as a String
     * @return none
     */
    public void setSourceURL( String s ){
        this.sourceURL = s;
    }

    /**
     * Gets the url for this result record.
     * @param none
     * @return the url for the record as a String.
     */
    public String getSourceURL(){
        return this.sourceURL;
    }
}


