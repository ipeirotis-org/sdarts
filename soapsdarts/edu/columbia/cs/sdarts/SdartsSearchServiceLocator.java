/**
 * SdartsSearchServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class SdartsSearchServiceLocator extends org.apache.axis.client.Service implements edu.columbia.cs.sdarts.SdartsSearchService {

    // Use to get a proxy class for SdartsSearchService
    private final java.lang.String SdartsSearchService_address = "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearchService";

    public java.lang.String getSdartsSearchServiceAddress() {
        return SdartsSearchService_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String SdartsSearchServiceWSDDServiceName = "SdartsSearchService";

    public java.lang.String getSdartsSearchServiceWSDDServiceName() {
        return SdartsSearchServiceWSDDServiceName;
    }

    public void setSdartsSearchServiceWSDDServiceName(java.lang.String name) {
        SdartsSearchServiceWSDDServiceName = name;
    }

    public edu.columbia.cs.sdarts.SdartsSearch getSdartsSearchService() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(SdartsSearchService_address);
        }
        catch (java.net.MalformedURLException e) {
            return null; // unlikely as URL was validated in WSDL2Java
        }
        return getSdartsSearchService(endpoint);
    }

    public edu.columbia.cs.sdarts.SdartsSearch getSdartsSearchService(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            edu.columbia.cs.sdarts.SdartsSearchServiceSoapBindingStub _stub = new edu.columbia.cs.sdarts.SdartsSearchServiceSoapBindingStub(portAddress, this);
            _stub.setPortName(getSdartsSearchServiceWSDDServiceName());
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
            if (edu.columbia.cs.sdarts.SdartsSearch.class.isAssignableFrom(serviceEndpointInterface)) {
                edu.columbia.cs.sdarts.SdartsSearchServiceSoapBindingStub _stub = new edu.columbia.cs.sdarts.SdartsSearchServiceSoapBindingStub(new java.net.URL(SdartsSearchService_address), this);
                _stub.setPortName(getSdartsSearchServiceWSDDServiceName());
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
        return new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "SdartsSearchService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("SdartsSearchService"));
        }
        return ports.iterator();
    }

}
