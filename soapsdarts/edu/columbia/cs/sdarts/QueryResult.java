/**
 * QueryResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class QueryResult  implements java.io.Serializable {
    private edu.columbia.cs.sdarts.CollectionResult[] queryResults;

    public QueryResult() {
    }

    /**
     * get the query results.
     * @param none
     * @return An array of CollectionResults.  Each CollectionResult
     * is the result of performing the query on a single collection.
     */
    public edu.columbia.cs.sdarts.CollectionResult[] getQueryResults() {
        return queryResults;
    }

    /**
     * Sets the query results for this object
     * @param crrs is an array of CollectionResults.  Each
     * CollectionResult is the result of performing the query on a
     * single collection.
     * @return none
     */
    public void setQueryResults(edu.columbia.cs.sdarts.CollectionResult[] queryResults) {
        this.queryResults = queryResults;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QueryResult)) return false;
        QueryResult other = (QueryResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((queryResults==null && other.getQueryResults()==null) || 
             (queryResults!=null &&
              java.util.Arrays.equals(queryResults, other.getQueryResults())));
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
        if (getQueryResults() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getQueryResults());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getQueryResults(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QueryResult.class);

    static {
        org.apache.axis.description.FieldDesc field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("queryResults");
        field.setXmlName(new javax.xml.namespace.QName("", "queryResults"));
        field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfCollectionResult"));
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
