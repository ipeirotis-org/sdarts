/**
 * CollectionResultRecord.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class CollectionResultRecord  implements java.io.Serializable {
    private java.lang.String author;
    private java.lang.String sourceURL;
    private java.lang.String title;

    public CollectionResultRecord() {
    }

    /**
     * Get the author for this result record.
     * @param none
     * @return the author for the record as a String
     */
    public java.lang.String getAuthor() {
        return author;
    }

    /**
     * This sets the Author for the result record.
     * @param s is the author as a String
     * @return none
     */
    public void setAuthor(java.lang.String author) {
        this.author = author;
    }

    /**
     * Gets the url for this result record.
     * @param none
     * @return the url for the record as a String.
     */
    public java.lang.String getSourceURL() {
        return sourceURL;
    }

    /**
     * Sets the url for the source of the result record.
     * @param s is the url for the record as a String
     * @return none
     */
    public void setSourceURL(java.lang.String sourceURL) {
        this.sourceURL = sourceURL;
    }

    /**
     * Gets this title for this result record
     * @param none
     * @return the title of the record as a String
     */
    public java.lang.String getTitle() {
        return title;
    }

    /**
     * Sets the Title of the result record.
     * @param s is the result record title
     * @return none
     */
    public void setTitle(java.lang.String title) {
        this.title = title;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CollectionResultRecord)) return false;
        CollectionResultRecord other = (CollectionResultRecord) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((author==null && other.getAuthor()==null) || 
             (author!=null &&
              author.equals(other.getAuthor()))) &&
            ((sourceURL==null && other.getSourceURL()==null) || 
             (sourceURL!=null &&
              sourceURL.equals(other.getSourceURL()))) &&
            ((title==null && other.getTitle()==null) || 
             (title!=null &&
              title.equals(other.getTitle())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getAuthor() != null) {
            _hashCode += getAuthor().hashCode();
        }
        if (getSourceURL() != null) {
            _hashCode += getSourceURL().hashCode();
        }
        if (getTitle() != null) {
            _hashCode += getTitle().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CollectionResultRecord.class);

    static {
        org.apache.axis.description.FieldDesc field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("author");
        field.setXmlName(new javax.xml.namespace.QName("", "author"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("sourceURL");
        field.setXmlName(new javax.xml.namespace.QName("", "sourceURL"));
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
