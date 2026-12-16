/**
 * MetaSearchQuery.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class MetaSearchQuery  implements java.io.Serializable {
	private int maxResults;
	private edu.columbia.cs.sdarts.QueryDefinition[] queries;
	private edu.columbia.cs.sdarts.QueryDefinition query;
	private java.lang.String[] queryCollections;
	private java.lang.String serverURL;
	private boolean useConjunctiveForm;

    public MetaSearchQuery() {
    }

	/**
	 * Get the maximum number of results field, this defaults to 100
	 * @param none
	 * @return the field as a String
	 */
	public int getMaxResults(){
		return this.maxResults;
	}

	/**
	 * set the maximum number of results field, this defaults to 100
	 * @param s the value for the field
	 * @return none
	 */
	public void setMaxResults( int maxResults ){
		this.maxResults = maxResults;
	}

	public edu.columbia.cs.sdarts.QueryDefinition[] getQueries() {
		return queries;
	}

	public void setQueries(edu.columbia.cs.sdarts.QueryDefinition[] queries) {
		this.queries = queries;
	}
	
	public boolean isUseConjunctiveForm() {
		return useConjunctiveForm;
	}

	public void setUseConjunctiveForm(boolean useConjunctiveForm) {
		this.useConjunctiveForm = useConjunctiveForm;
	}

    /**
     * Gets the QueryDefinition object that is
     * associated with this MetaSearchQuery
     * @return a QueryDefinition object
     * @param none
     */
    public edu.columbia.cs.sdarts.QueryDefinition getQuery() {
        return query;
    }

    /**
     * Sets the QueryDefinition object for this
     * MetaSearchQuery.
     * @param query is the QueryDefinition object
     * @return none
     */
    public void setQuery(edu.columbia.cs.sdarts.QueryDefinition query) {
        this.query = query;
    }

    /**
     * Get the list of collections that the search server
     * should query.
     * @param none
     * @return a String[] consisting of the names of the collections.
     */
    public java.lang.String[] getQueryCollections() {
        return queryCollections;
    }

    /**
     * Sets the array of collections to query
     * @param s is a String[] containing all the collections to query
     * @return none
     */
    public void setQueryCollections(java.lang.String[] queryCollections) {
        this.queryCollections = queryCollections;
    }

    /**
     * Get the server url used for the query.  The search server will
     * default to http://db.cs.columbia.edu:8080/sdarts if not
     * specified.
     * @param none
     * @return the url as a String
     */
    public java.lang.String getServerURL() {
        return serverURL;
    }

    /**
     * Sets the server url used for the query.  The search server will
     * default to http://db.cs.columbia.edu:8080/sdarts if not
     * specified 
     * @param s is the url of the server as a String
     * @return none
     */
    public void setServerURL(java.lang.String serverURL) {
        this.serverURL = serverURL;
    }

	 private java.lang.Object __equalsCalc = null;
	public synchronized boolean equals(java.lang.Object obj) {
		if (!(obj instanceof MetaSearchQuery)) return false;
		MetaSearchQuery other = (MetaSearchQuery) obj;
		if (obj == null) return false;
		if (this == obj) return true;
		if (__equalsCalc != null) {
			return (__equalsCalc == obj);
		}
		__equalsCalc = obj;
		boolean _equals;
		_equals = true && 
			maxResults == other.getMaxResults() &&
			((queries==null && other.getQueries()==null) || 
			 (queries!=null &&
			  java.util.Arrays.equals(queries, other.getQueries()))) &&
			((query==null && other.getQuery()==null) || 
			 (query!=null &&
			  query.equals(other.getQuery()))) &&
			((queryCollections==null && other.getQueryCollections()==null) || 
			 (queryCollections!=null &&
			  java.util.Arrays.equals(queryCollections, other.getQueryCollections()))) &&
			((serverURL==null && other.getServerURL()==null) || 
			 (serverURL!=null &&
			  serverURL.equals(other.getServerURL()))) &&
			useConjunctiveForm == other.isUseConjunctiveForm();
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
		_hashCode += getMaxResults();
		if (getQueries() != null) {
			for (int i=0;
				 i<java.lang.reflect.Array.getLength(getQueries());
				 i++) {
				java.lang.Object obj = java.lang.reflect.Array.get(getQueries(), i);
				if (obj != null &&
					!obj.getClass().isArray()) {
					_hashCode += obj.hashCode();
				}
			}
		}
		if (getQuery() != null) {
			_hashCode += getQuery().hashCode();
		}
		if (getQueryCollections() != null) {
			for (int i=0;
				 i<java.lang.reflect.Array.getLength(getQueryCollections());
				 i++) {
				java.lang.Object obj = java.lang.reflect.Array.get(getQueryCollections(), i);
				if (obj != null &&
					!obj.getClass().isArray()) {
					_hashCode += obj.hashCode();
				}
			}
		}
		if (getServerURL() != null) {
			_hashCode += getServerURL().hashCode();
		}
		_hashCode += new Boolean(isUseConjunctiveForm()).hashCode();
		__hashCodeCalc = false;
		return _hashCode;
	}

	// Type metadata
	private static org.apache.axis.description.TypeDesc typeDesc =
		new org.apache.axis.description.TypeDesc(MetaSearchQuery.class);

	static {
		org.apache.axis.description.FieldDesc field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("maxResults");
		field.setXmlName(new javax.xml.namespace.QName("", "maxResults"));
		field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
		typeDesc.addFieldDesc(field);
		field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("queries");
		field.setXmlName(new javax.xml.namespace.QName("", "queries"));
		field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfQueryDefinition"));
		typeDesc.addFieldDesc(field);
		field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("query");
		field.setXmlName(new javax.xml.namespace.QName("", "query"));
		field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryDefinition"));
		typeDesc.addFieldDesc(field);
		field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("queryCollections");
		field.setXmlName(new javax.xml.namespace.QName("", "queryCollections"));
		field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string"));
		typeDesc.addFieldDesc(field);
		field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("serverURL");
		field.setXmlName(new javax.xml.namespace.QName("", "serverURL"));
		field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		typeDesc.addFieldDesc(field);
		field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("useConjunctiveForm");
		field.setXmlName(new javax.xml.namespace.QName("", "useConjunctiveForm"));
		field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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