/**
 * SdartsCollection.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class SdartsCollection  implements java.io.Serializable {
    private java.lang.String collectionAbstract;
    private java.lang.String contentSummary;
    private boolean filterSupported;
    private java.lang.String language;
    private java.lang.String lastModified;
    private java.lang.String linkage;
    private java.lang.String longName;
    private java.lang.String[] queryFields;
    private java.lang.String[] queryParts;
    private java.lang.String rankAlgorithm;
    private boolean rankSupported;
    private java.lang.String shortName;
    private java.lang.String[] stopWords;
	private java.lang.String classification;

    public SdartsCollection() {
    }

    /**
     * Get the abstract for this collection
     * @param none
     * @return the abstract as a String
     */
    public java.lang.String getCollectionAbstract() {
        return collectionAbstract;
    }

    /**
     * Set the abstract for this collection
     * @param s is the abstract for the collection
     * @return none
     */
    public void setCollectionAbstract(java.lang.String collectionAbstract) {
        this.collectionAbstract = collectionAbstract;
    }

    /**
     * Get the content summary link
     * @return string representing the content summar link
     */
    public java.lang.String getContentSummary() {
        return contentSummary;
    }

    /**
     * Set the content summary link for this collection
     * @param s is the link for the content summary
     */
    public void setContentSummary(java.lang.String contentSummary) {
        this.contentSummary = contentSummary;
    }

    /**
     * Is true if this collections supports filters is its queries,
     * false otherwise.
     * @param none
     * @return t/f
     */
    public boolean isFilterSupported() {
        return filterSupported;
    }

    /**
     * Set the boolean value that determines if this collections
     * supports filters in its queries
     * @param b is the boolean value
     * @return none
     */
    public void setFilterSupported(boolean filterSupported) {
        this.filterSupported = filterSupported;
    }

    /**
     * Get the lanuage(s) supported by this collection.  If more than
     * one, the return string will be comma delimited.
     * @param none
     * @return string of language(s)
     */
    public java.lang.String getLanguage() {
        return language;
    }

    /**
     * Set the lanuage(s) supported by this collection.  To set more
     * than more language, use a comma delimited string.
     * @param s is the language(s) supported.
     * @return none
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }

    /**
     * Get when this collection was last modified as a date
     * represented by a String
     * @param none
     * @return the String form of when this collection was last modified.
     */
    public java.lang.String getLastModified() {
        return lastModified;
    }

    /**
     * Set when this collection was last modified.
     * @param s is the date the collection was last modified.
     * @return none
     */
    public void setLastModified(java.lang.String lastModified) {
        this.lastModified = lastModified;
    }

    /**
     * Get the linkage of this collection
     * @param none
     * @return the linkage as a String
     */
    public java.lang.String getLinkage() {
        return linkage;
    }

    /**
     * set the linkage for this collection
     * @param s is the linkage 
     * @return none
     */
    public void setLinkage(java.lang.String linkage) {
        this.linkage = linkage;
    }

    /**
     * Get the long name for the collections.  This is a more
     * descriptive name compared to the short name
     * @param none
     * @return long name as a string
     */
    public java.lang.String getLongName() {
        return longName;
    }

    /**
     * Set the long name for the collections.  This is a more
     * descriptive name compared to the short name     *
     * @param s is the long name to use for this collection
     * @return none
     */
    public void setLongName(java.lang.String longName) {
        this.longName = longName;
    }

    /**
     * Get the list of query fields supported by this collection.
     * @param none
     * @return an array of strings representing the fields suppported
     * by this collections to query upon
     */
    public java.lang.String[] getQueryFields() {
        return queryFields;
    }

    /**
     * Set this list of queryfields supported by this collection.
     * @param s is an array of query fields as Strings
     * @return none
     */
    public void setQueryFields(java.lang.String[] queryFields) {
        this.queryFields = queryFields;
    }

    /**
     * Get the list of query parts supported by this collection
     * @param none 
     * @return s is a array lof query parts as Strings
     */
    public java.lang.String[] getQueryParts() {
        return queryParts;
    }

    /**
     * Set this list of queryfields supported by this collection.
     * @param s is an array of query fields as Strings
     * @return none
     */
    public void setQueryParts(java.lang.String[] queryParts) {
        this.queryParts = queryParts;
    }

    /**
     * Get the rank algorithm used by this collection, if any.
     * @param none
     * @return the rank algorithm used.  Returns an empty string if no
     * rank algorithm
     */
    public java.lang.String getRankAlgorithm() {
        return rankAlgorithm;
    }

    /**
     * Set the rank alogrithm used by this collection
     * @param s is the rank algorithm
     * @return none
     */
    public void setRankAlgorithm(java.lang.String rankAlgorithm) {
        this.rankAlgorithm = rankAlgorithm;
    }

    /**
     * Is true if this collections supports ranking in it queries,
     * false otherwise
     * @param none
     * @return t/f
     */
    public boolean isRankSupported() {
        return rankSupported;
    }

    /**
     * Set the boolean value that determines if this collection
     * supports ranking in its queries
     * @param b is the boolean value
     * @return none
     */
    public void setRankSupported(boolean rankSupported) {
        this.rankSupported = rankSupported;
    }

    /**
     * Get the shortname for the collection.  This is the name used in
     * queries to the server.
     * @param none
     * @return the short name of the collection as a String
     */
    public java.lang.String getShortName() {
        return shortName;
    }
    
	/**
	 * Set the shortname for the collection.  This is the name used in
	 * queries to the server.
	 *
	 * @param s is the shortname for the collection
	 * @return none
	 */
	public void setShortName(java.lang.String shortName) {
		this.shortName = shortName;
	}

    /**
     * Set the classification for the collection.  
     *
     * @param s is the classification for the collection
     * @return none
     */
    public void setClassification(java.lang.String val) {
        this.classification = val;
    }
    
	/**
	 * Get the classification for the collection.  
	 * @param none
	 * @return the classification of the collection as a String
	 */
	public java.lang.String getClassification() {
		return classification;
	}

    /**
     * Get the list of stop words from this collection. 
     * @param none
     * @return an array of all the stop words.  the array is empty if
     * there are no stopwords.
     */
    public java.lang.String[] getStopWords() {
        return stopWords;
    }

    /**
     * set the array of stop words for this collection
     * @param s is a array of Strings representing the stops words of
     * the collection
     * @return none
     */
    public void setStopWords(java.lang.String[] stopWords) {
        this.stopWords = stopWords;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SdartsCollection)) return false;
        SdartsCollection other = (SdartsCollection) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((collectionAbstract==null && other.getCollectionAbstract()==null) || 
             (collectionAbstract!=null &&
              collectionAbstract.equals(other.getCollectionAbstract()))) &&
            ((contentSummary==null && other.getContentSummary()==null) || 
             (contentSummary!=null &&
              contentSummary.equals(other.getContentSummary()))) &&
            filterSupported == other.isFilterSupported() &&
            ((language==null && other.getLanguage()==null) || 
             (language!=null &&
              language.equals(other.getLanguage()))) &&
            ((lastModified==null && other.getLastModified()==null) || 
             (lastModified!=null &&
              lastModified.equals(other.getLastModified()))) &&
            ((linkage==null && other.getLinkage()==null) || 
             (linkage!=null &&
              linkage.equals(other.getLinkage()))) &&
            ((longName==null && other.getLongName()==null) || 
             (longName!=null &&
              longName.equals(other.getLongName()))) &&
            ((queryFields==null && other.getQueryFields()==null) || 
             (queryFields!=null &&
              java.util.Arrays.equals(queryFields, other.getQueryFields()))) &&
            ((queryParts==null && other.getQueryParts()==null) || 
             (queryParts!=null &&
              java.util.Arrays.equals(queryParts, other.getQueryParts()))) &&
            ((rankAlgorithm==null && other.getRankAlgorithm()==null) || 
             (rankAlgorithm!=null &&
              rankAlgorithm.equals(other.getRankAlgorithm()))) &&
            rankSupported == other.isRankSupported() &&
            ((shortName==null && other.getShortName()==null) || 
             (shortName!=null &&
              shortName.equals(other.getShortName()))) &&
			((classification==null && other.getClassification()==null) || 
			 (classification!=null &&
			  classification.equals(other.getClassification()))) &&
            ((stopWords==null && other.getStopWords()==null) || 
             (stopWords!=null &&
              java.util.Arrays.equals(stopWords, other.getStopWords())));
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
        if (getCollectionAbstract() != null) {
            _hashCode += getCollectionAbstract().hashCode();
        }
        if (getContentSummary() != null) {
            _hashCode += getContentSummary().hashCode();
        }
        _hashCode += new Boolean(isFilterSupported()).hashCode();
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        if (getLastModified() != null) {
            _hashCode += getLastModified().hashCode();
        }
        if (getLinkage() != null) {
            _hashCode += getLinkage().hashCode();
        }
        if (getLongName() != null) {
            _hashCode += getLongName().hashCode();
        }
        if (getQueryFields() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getQueryFields());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getQueryFields(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getQueryParts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getQueryParts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getQueryParts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRankAlgorithm() != null) {
            _hashCode += getRankAlgorithm().hashCode();
        }
        _hashCode += new Boolean(isRankSupported()).hashCode();
        if (getShortName() != null) {
            _hashCode += getShortName().hashCode();
        }
        if (getStopWords() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStopWords());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStopWords(), i);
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
        new org.apache.axis.description.TypeDesc(SdartsCollection.class);

    static {
        org.apache.axis.description.FieldDesc field = new org.apache.axis.description.ElementDesc();
		field.setFieldName("classification");
		field.setXmlName(new javax.xml.namespace.QName("", "classification"));
		field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
		typeDesc.addFieldDesc(field);
		field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("collectionAbstract");
        field.setXmlName(new javax.xml.namespace.QName("", "collectionAbstract"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("contentSummary");
        field.setXmlName(new javax.xml.namespace.QName("", "contentSummary"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("filterSupported");
        field.setXmlName(new javax.xml.namespace.QName("", "filterSupported"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("language");
        field.setXmlName(new javax.xml.namespace.QName("", "language"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("lastModified");
        field.setXmlName(new javax.xml.namespace.QName("", "lastModified"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("linkage");
        field.setXmlName(new javax.xml.namespace.QName("", "linkage"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("longName");
        field.setXmlName(new javax.xml.namespace.QName("", "longName"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("queryFields");
        field.setXmlName(new javax.xml.namespace.QName("", "queryFields"));
        field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("queryParts");
        field.setXmlName(new javax.xml.namespace.QName("", "queryParts"));
        field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("rankAlgorithm");
        field.setXmlName(new javax.xml.namespace.QName("", "rankAlgorithm"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("rankSupported");
        field.setXmlName(new javax.xml.namespace.QName("", "rankSupported"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("shortName");
        field.setXmlName(new javax.xml.namespace.QName("", "shortName"));
        field.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(field);
        field = new org.apache.axis.description.ElementDesc();
        field.setFieldName("stopWords");
        field.setXmlName(new javax.xml.namespace.QName("", "stopWords"));
        field.setXmlType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string"));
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
