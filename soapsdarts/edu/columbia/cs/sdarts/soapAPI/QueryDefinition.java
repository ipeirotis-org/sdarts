/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: QueryDefinition.java,v $
 * Revision 1.3  2003/11/02 22:39:18  dli2test
 * added support for joining multiple QueryDefinition objects 
 * to form one query.
 *
 * Revision 1.2  2003/10/08 04:30:28  dli2test
 * added (get/set)Fields to QueryDefinition,
 * fixed numerous bugs
 *
 * Revision 1.1  2003/06/29 18:31:27  dli2test
 * *** empty log message ***
 *
 * Revision 1.4  2003/02/09 19:32:16  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * This is the query defination for a generic SDARTS query.
 * It specifies the fields that should be queried for any collection.
 * 
 */

package edu.columbia.cs.sdarts.soapAPI;

public class QueryDefinition{

    private String any;

    private String bodyOfText;
    private String subject; /* dublin core place holder, unsed */
    private String description; /* dublin core place holder, unsed */

    private String author;
    private String creator; /* dublin core place holder, unsed */

    private String title;

    private String language;

    private String linkage;
    private String identifier; /* dublin core place holder, unsed */

    private String linkageType;
    private String format; /* dublin core place holder, unsed */

    private QueryField[] fields;
    
	public static final String FIELD_ANY			= "any";
	public static final String FIELD_BODYOFTEXT		= "body-of-text";
	public static final String FIELD_SUBJECT		= "body-of-text";	/* dublin core place holder, unsed */
	public static final String FIELD_DESCRIPTION	= "body-of-text";	/* dublin core place holder, unsed */
	public static final String FIELD_AUTHOR 		= "author";
	public static final String FIELD_CREATOR 		= "author";			/* dublin core place holder, unsed */
	public static final String FIELD_TITLE			= "title";
	public static final String FIELD_LANGUAGE		= "language";
	public static final String FIELD_LINKAGE		= "linkage";
	public static final String FIELD_IDENTIFIER		= "linkage";		/* dublin core place holder, unsed */
	public static final String FIELD_LINKAGETYPE	= "linkage-type";
	public static final String FIELD_FORMAT			= "linkage-type";	/* dublin core place holder, unsed */
    
    /**
     * Empty Constructor
     */
    public QueryDefinition() { 

    };

    /**
     * set the any field
     * @param s the value for the field
     * @return none
     */
    public void setAny( String s ){
        this.any = s;
    }

    /**
     * Get the any field
     * @param none
     * @return the field as a String
     */
    public String getAny(){
        return this.any;
    }

    /**
     * set the bodyOfText field
     * @param s the value for the field
     * @return none
     */
    public void setBodyOfText( String s ){
        this.bodyOfText = s;
    }

    /**
     * Get the bodyOfText field
     * @param none
     * @return the field as a String
     */
    public String getBodyOfText(){
        return this.bodyOfText;
    }

    /**
     * set the author field
     * @param s the value for the field
     * @return none
     */
    public void setAuthor( String s ){
        this.author = s;
    }

    /**
     * Get the author field
     * @param none
     * @return the field as a String
     */
    public String getAuthor(){
        return this.author;
    }
    
    /**
     * set the title field
     * @param s the value for the field
     * @return none
     */
    public void setTitle( String s ){
        this.title = s;
    }

    /**
     * Get the title field
     * @param none
     * @return the field as a String
     */
    public String getTitle(){
        return this.title;
    }

    /**
     * set the language field
     * @param s the value for the field
     * @return none
     */
    public void setLanguage( String s ){
        this.language = s;
    }

    /**
     * Get the language field
     * @param none
     * @return the field as a String
     */
    public String getLanguage(){
        return this.language;
    }

    /**
     * set the linkage field
     * @param s the value for the field
     * @return none
     */
    public void setLinkage( String s ){
        this.linkage = s;
    }

    /**
     * Get the linkage field
     * @param none
     * @return the field as a String
     */
    public String getLinkage(){
        return this.linkage;
    }

    /**
     * set the linkageType field
     * @param s the value for the field
     * @return none
     */
    public void setLinkageType( String s ){
        this.linkageType = s;
    }

    /**
     * Get the linkage type field
     * @param none
     * @return the field as a String
     */
    public String getLinkageType(){
        return this.linkageType;
    }

    /**
     * set the description field, this is a dublin core place holder
     * for the bodyOfText field 
     * @param s the value for the field
     * @return none
     */
    public void setDescription( String s ){
        this.description = s;
    }

    /**
     * Get the description field, this is a dublin core place holder
     * for the bodyOfText field
     * @param none
     * @return the field as a String
     */
    public String getDescription(){
        return this.description;
    }

    /**
     * set the subject field, this is a dublin core place holder for
     * the bodyOfText field 
     * @param s the value for the field
     * @return none
     */
    public void setSubject( String s ){
        this.subject = s;
    }

    /**
     * Get the subject field, this is a dublin core place holder for
     * the bodyOfText field
     * @param none
     * @return the field as a String
     */
    public String getSubject(){
        return this.subject;
    }

    /**
     * set the creator field, this is a dublin core place holder for
     * the author field 
     * @param s the value for the field
     * @return none
     */
    public void setCreator( String s ){
        this.creator = s;
    }

    /**
     * Get the creator field, this is a dublin core place holder for
     * the author field
     * @param none
     * @return the field as a String
     */
    public String getCreator(){
        return this.creator;
    }

    /**
     * set the Identifier field, this is a dublin core place holder
     * for the linkage field 
     * @param s the value for the field
     * @return none
     */
    public void setIdentifier( String s ){
        this.identifier = s;
    }

    /**
     * Get the identifier field, this is a dublin core place holder
     * for the linkage field
     * @param none
     * @return the field as a String
     */
    public String getIdentifier(){
        return this.identifier;
    }

    /**
     * set the format field, this is a dublin core place holder for
     * the linkage type field 
     * @param s the value for the field
     * @return none
     */
    public void setFormat( String s ){
        this.format = s;
    }

    /**
     * Get the format field, this is a dublin core place holder for
     * the linkageType field
     * @param none
     * @return the field as a String
     */
    public String getFormat(){
        return this.format;
    }
    
	/**
	 * Get additional/standard query fields
	 * @param none
	 * @return query fields
	 */
    public QueryField[] getFields()
    {
    	return fields;
    }
    
	/**
	 * Set additional/standard query fields
	 * @param array of fields
	 * @return none
	 */
    public void setFields(QueryField[] fields)
    {
    	this.fields = fields;
    }
}
