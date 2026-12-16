/**
 * GetQueries_PortType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.snowball;

public interface GetQueries_PortType extends java.rmi.Remote {
    public java.lang.String[] getQueriesFromExamples(java.lang.String[] example_Strings, double[] example_Weights, int max_Results) throws java.rmi.RemoteException;
}
