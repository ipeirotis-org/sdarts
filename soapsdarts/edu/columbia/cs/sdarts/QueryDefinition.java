/**
 * QueryDefinition.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class QueryDefinition  implements java.io.Serializable {
    private java.lang.String any;
    private java.lang.String author;
    private java.lang.String bodyOfText;
    private java.lang.String creator;
    private java.lang.String description;
    private java.lang.String format;
    private java.lang.String identifier;
    private java.lang.String language;
    private java.lang.String linkage;
    private java.lang.String linkageType;
    private java.lang.String subject;
    private java.lang.String title;
	private edu.columbia.cs.sdarts.QueryField[] fields;

    public QueryDefinition() {
    }

    /**
     * Get the any field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getAny() {
        return any;
    }

    /**
     * set the any field
     * @param s the value for the field
     * @return none
     */
    public void setAny(java.lang.String any) {
        this.any = any;
    }

    /**
     * Get the author field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getAuthor() {
        return author;
    }

    /**
     * set the author field
     * @param s the value for the field
     * @return none
     */
    public void setAuthor(java.lang.String author) {
        this.author = author;
    }

    /**
     * Get the bodyOfText field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getBodyOfText() {
        return bodyOfText;
    }

    /**
     * set the bodyOfText field
     * @param s the value for the field
     * @return none
     */
    public void setBodyOfText(java.lang.String bodyOfText) {
        this.bodyOfText = bodyOfText;
    }

    /**
     * Get the creator field, this is a dublin core place holder for
     * the author field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getCreator() {
        return creator;
    }

    /**
     * set the creator field, this is a dublin core place holder for
     * the author field 
     * @param s the value for the field
     * @return none
     */
    public void setCreator(java.lang.String creator) {
        this.creator = creator;
    }

    /**
     * Get the description field, this is a dublin core place holder
     * for the bodyOfText field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getDescription() {
        return description;
    }

    /**
     * set the description field, this is a dublin core place holder
     * for the bodyOfText field 
     * @param s the value for the field
     * @return none
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }

    /**
     * Get the format field, this is a dublin core place holder for
     * the linkageType field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getFormat() {
        return format;
    }

    /**
     * set the format field, this is a dublin core place holder for
     * the linkage type field 
     * @param s the value for the field
     * @return none
     */
    public void setFormat(java.lang.String format) {
        this.format = format;
    }

    /**
     * Get the identifier field, this is a dublin core place holder
     * for the linkage field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getIdentifier() {
        return identifier;
    }

    /**
     * set the Identifier field, this is a dublin core place holder
     * for the linkage field 
     * @param s the value for the field
     * @return none
     */
    public void setIdentifier(java.lang.String identifier) {
        this.identifier = identifier;
    }

    /**
     * Get the language field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getLanguage() {
        return language;
    }

    /**
     * set the language field
     * @param s the value for the field
     * @return none
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }

    /**
     * Get the linkage field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getLinkage() {
        return linkage;
    }

    /**
     * set the linkage field
     * @param s the value for the field
     * @return none
     */
    public void setLinkage(java.lang.String linkage) {
        this.linkage = linkage;
    }

    /**
     * Get the linkage type field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getLinkageType() {
        return linkageType;
    }

    /**
     * set the linkageType field
     * @param s the value for the field
     * @return none
     */
    public void setLinkageType(java.lang.String linkageType) {
        this.linkageType = linkageType;
    }

    /**
     * Get the subject field, this is a dublin core place holder for
     * the bodyOfText field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getSubject() {
        return subject;
    }

    /**
     * set the subject field, this is a dublin core place holder for
     * the bodyOfText field 
     * @param s the value for the field
     * @return none
     */
    public void setSubject(java.lang.String subject) {
        this.subject = subject;
    }

    /**
     * Get the title field
     * @param none
     * @return the field as a String
     */
    public java.lang.String getTitle() {
        return title;
    }

    /**
     * set the title field
     * @param s the value for the field
     * @return none
     */
    public void setTitle(java.lang.String title) {
        this.title = title;
    }

	/**
	 * Get additional/standard query fields
	 * @param none
	 * @return query fields
	 */
	public edu.columbia.cs.sdarts.QueryField[] getFields()
	{
		return fields;
	}
    
	/**
	 * Set additional/standard query fields
	 * @param array of fields
	 * @return none
	 */
	public void setFields(edu.columbia.cs.sdarts.QueryField[] fields)
	{
		this.fields = fields;
	}

	// Type metadata
	 private static org.apache.axis.description.TypeDesc typeDesc =
		 new org.apache.axis.description.TypeDesc(QueryDefinition.class);

	 static {
		 org.apache.axis.description.FieldDesc field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("any");
		 field.setXmlName(new javax.xml.namespace.QName("", "any"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("author");
		 field.setXmlName(new javax.xml.namespace.QName("", "author"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("bodyOfText");
		 field.setXmlName(new javax.xml.namespace.QName("", "bodyOfText"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("creator");
		 field.setXmlName(new javax.xml.namespace.QName("", "creator"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("description");
		 field.setXmlName(new javax.xml.namespace.QName("", "description"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("fields");
		 field.setXmlName(new javax.xml.namespace.QName("", "fields"));
		 field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfQueryField"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("format");
		 field.setXmlName(new javax.xml.namespace.QName("", "format"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("identifier");
		 field.setXmlName(new javax.xml.namespace.QName("", "identifier"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("language");
		 field.setXmlName(new javax.xml.namespace.QName("", "language"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("linkage");
		 field.setXmlName(new javax.xml.namespace.QName("", "linkage"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("linkageType");
		 field.setXmlName(new javax.xml.namespace.QName("", "linkageType"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("subject");
		 field.setXmlName(new javax.xml.namespace.QName("", "subject"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
		 field = new org.apache.axis.description.ElementDesc();
		 field.setFieldName("title");
		 field.setXmlName(new javax.xml.namespace.QName("", "title"));
		 field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		 typeDesc.addFieldDesc(field);
	 };

	 /**
	  * Return type metadata object
	  */
	 public static org.apache.axis.description.TypeDesc getTypeDesc() {
		 return typeDesc;
	 }

	 /**
	  * Get Custom Serializer
	  */
	 public static org.apache.axis.encoding.Serializer getSerializer(
			java.lang.String mechType, 
			java.lang.Class _javaType,  
			javax.xml.namespace.QName _xmlType) {
		 return 
		   new  org.apache.axis.encoding.ser.BeanSerializer(
			 _javaType, _xmlType, typeDesc);
	 }

	 /**
	  * Get Custom Deserializer
	  */
	 public static org.apache.axis.encoding.Deserializer getDeserializer(
			java.lang.String mechType, 
			java.lang.Class _javaType,  
			javax.xml.namespace.QName _xmlType) {
		 return 
		   new  org.apache.axis.encoding.ser.BeanDeserializer(
			 _javaType, _xmlType, typeDesc);
	 }

 }
