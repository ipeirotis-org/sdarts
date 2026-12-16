/**
 * CollectionResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class CollectionResult  implements java.io.Serializable {
    private java.lang.String collectionName;
    private edu.columbia.cs.sdarts.CollectionResultRecord[] collectionResults;
    private int numMatches;
    private java.lang.String queryString;

    public CollectionResult() {
    }

    /**
     * Gets the name of the collection queried.
     * @param none
     * @return the name of the collection as a String
     */
    public java.lang.String getCollectionName() {
        return collectionName;
    }

    /**
     * Gets the name of the collection queried.
     * @param none
     * @return the name of the collection as a String
     */
    public void setCollectionName(java.lang.String collectionName) {
        this.collectionName = collectionName;
    }

    /**
     * Gets all the results records for this collection
     * @param none
     * @return An array of CollectionResultRecord.
     */
    public edu.columbia.cs.sdarts.CollectionResultRecord[] getCollectionResults() {
        return collectionResults;
    }

    /**
     * Sets the result records for this collection
     * @param crr is the array of CollectionResultRecord
     * @return none
     */
    public void setCollectionResults(edu.columbia.cs.sdarts.CollectionResultRecord[] collectionResults) {
        this.collectionResults = collectionResults;
    }

    /**
     * Get the number of matches for this query.
     * @param none
     * @return the number of matches that the query had 
     */
    public int getNumMatches() {
        return numMatches;
    }

    /**
     * Set the number of matches for this query.
     * @param num is the number of matches that the query had
     * @return none
     */
    public void setNumMatches(int numMatches) {
        this.numMatches = numMatches;
    }

    /**
     * This function retrieves the query string that was
     * used to query the server.
     *
     * @param none
     * @return the query string used for the query
     */
    public java.lang.String getQueryString() {
        return queryString;
    }

    /**
     * This is used to set the query string used to
     * query the server.
     * @param s is the query string
     * @return none
     */
    public void setQueryString(java.lang.String queryString) {
        this.queryString = queryString;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CollectionResult)) return false;
        CollectionResult other = (CollectionResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((collectionName==null && other.getCollectionName()==null) || 
             (collectionName!=null &&
              collectionName.equals(other.getCollectionName()))) &&
            ((collectionResults==null && other.getCollectionResults()==null) || 
             (collectionResults!=null &&
              java.util.Arrays.equals(collectionResults, other.getCollectionResults()))) &&
            numMatches == other.getNumMatches() &&
            ((queryString==null && other.getQueryString()==null) || 
             (queryString!=null &&
              queryString.equals(other.getQueryString())));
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
        if (getCollectionName() != null) {
            _hashCode += getCollectionName().hashCode();
        }
        if (getCollectionResults() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCollectionResults());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCollectionResults(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getNumMatches();
        if (getQueryString() != null) {
            _hashCode += getQueryString().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CollectionResult.class);

    static {
        org.apache.axis.description.FieldDesc field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("collectionName");
        field.setXmlName(new javax.xml.namespace.QName("", "collectionName"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("collectionResults");
        field.setXmlName(new javax.xml.namespace.QName("", "collectionResults"));
        field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfCollectionResultRecord"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("numMatches");
        field.setXmlName(new javax.xml.namespace.QName("", "numMatches"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("queryString");
        field.setXmlName(new javax.xml.namespace.QName("", "queryString"));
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
