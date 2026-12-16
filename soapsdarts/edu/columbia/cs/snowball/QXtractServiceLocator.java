/**
 * QXtractServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.snowball;

public class QXtractServiceLocator extends org.apache.axis.client.Service implements edu.columbia.cs.snowball.QXtractService {

    // Use to get a proxy class for TnsGetQueries_PortType
    private final java.lang.String TnsGetQueries_PortType_address = "http://sdarts.cs.columbia.edu:8080";

    public java.lang.String getTnsGetQueries_PortTypeAddress() {
        return TnsGetQueries_PortType_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String TnsGetQueries_PortTypeWSDDServiceName = "TnsGetQueries_PortType";

    public java.lang.String getTnsGetQueries_PortTypeWSDDServiceName() {
        return TnsGetQueries_PortTypeWSDDServiceName;
    }

    public void setTnsGetQueries_PortTypeWSDDServiceName(java.lang.String name) {
        TnsGetQueries_PortTypeWSDDServiceName = name;
    }

    public edu.columbia.cs.snowball.GetQueries_PortType getTnsGetQueries_PortType() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(TnsGetQueries_PortType_address);
        }
        catch (java.net.MalformedURLException e) {
            return null; // unlikely as URL was validated in WSDL2Java
        }
        return getTnsGetQueries_PortType(endpoint);
    }

    public edu.columbia.cs.snowball.GetQueries_PortType getTnsGetQueries_PortType(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            edu.columbia.cs.snowball.GetQueriesFromExamples_BindingStub _stub = new edu.columbia.cs.snowball.GetQueriesFromExamples_BindingStub(portAddress, this);
            _stub.setPortName(getTnsGetQueries_PortTypeWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (edu.columbia.cs.snowball.GetQueries_PortType.class.isAssignableFrom(serviceEndpointInterface)) {
                edu.columbia.cs.snowball.GetQueriesFromExamples_BindingStub _stub = new edu.columbia.cs.snowball.GetQueriesFromExamples_BindingStub(new java.net.URL(TnsGetQueries_PortType_address), this);
                _stub.setPortName(getTnsGetQueries_PortTypeWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        java.rmi.Remote _stub = getPort(serviceEndpointInterface);
        ((org.apache.axis.client.Stub) _stub).setPortName(portName);
        return _stub;
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("QXtractService", "QXtractService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("TnsGetQueries_PortType"));
        }
        return ports.iterator();
    }

}
