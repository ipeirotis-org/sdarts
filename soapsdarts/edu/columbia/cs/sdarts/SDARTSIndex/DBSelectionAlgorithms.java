/**
 * DBSelectionAlgorithms.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts.SDARTSIndex;

public class DBSelectionAlgorithms implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected DBSelectionAlgorithms(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _bGLOSS = "bGLOSS";
    public static final java.lang.String _CORI = "CORI";
    public static final java.lang.String _LM = "LM";
    public static final DBSelectionAlgorithms bGLOSS = new DBSelectionAlgorithms(_bGLOSS);
    public static final DBSelectionAlgorithms CORI = new DBSelectionAlgorithms(_CORI);
    public static final DBSelectionAlgorithms LM = new DBSelectionAlgorithms(_LM);
    public java.lang.String getValue() { return _value_;}
    public static DBSelectionAlgorithms fromValue(java.lang.String value)
          throws java.lang.IllegalStateException {
        DBSelectionAlgorithms enum = (DBSelectionAlgorithms)
            _table_.get(value);
        if (enum==null) throw new java.lang.IllegalStateException();
        return enum;
    }
    public static DBSelectionAlgorithms fromString(java.lang.String value)
          throws java.lang.IllegalStateException {
        return fromValue(value);
    }
    public boolean equals(java.lang.Object obj) {return (obj == this);}
    public int hashCode() { return toString().hashCode();}
    public java.lang.String toString() { return _value_;}
    public java.lang.Object readResolve() throws java.io.ObjectStreamException { return fromValue(_value_);}
}
