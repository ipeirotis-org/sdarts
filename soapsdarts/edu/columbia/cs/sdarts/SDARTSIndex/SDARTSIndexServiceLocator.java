/**
 * SDARTSIndexServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts.SDARTSIndex;

public class SDARTSIndexServiceLocator extends org.apache.axis.client.Service implements edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexService {

    // <b>SDARTSIndex is designed to encapsulate content summaries previously
    // held in XML files <br/>and make access time for this information faster
    // and easier.<br/><br/>SDARTSIndex implements 3 database selection algorithms
    // : bGLOSS, CORI and LM <br/><br/>Shrunk Content Summary Generation
    // Algorithm is implemented as well <br/><br/><br/></b>

    // Use to get a proxy class for SDARTSIndexServiceSoap
    private final java.lang.String SDARTSIndexServiceSoap_address = "http://db-pc08.cs.columbia.edu/SDARTSIndex/SDARTSIndex.asmx";

    public java.lang.String getSDARTSIndexServiceSoapAddress() {
        return SDARTSIndexServiceSoap_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String SDARTSIndexServiceSoapWSDDServiceName = "SDARTSIndexServiceSoap";

    public java.lang.String getSDARTSIndexServiceSoapWSDDServiceName() {
        return SDARTSIndexServiceSoapWSDDServiceName;
    }

    public void setSDARTSIndexServiceSoapWSDDServiceName(java.lang.String name) {
        SDARTSIndexServiceSoapWSDDServiceName = name;
    }

    public edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoap getSDARTSIndexServiceSoap() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(SDARTSIndexServiceSoap_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getSDARTSIndexServiceSoap(endpoint);
    }

    public edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoap getSDARTSIndexServiceSoap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoapStub _stub = new edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoapStub(portAddress, this);
            _stub.setPortName(getSDARTSIndexServiceSoapWSDDServiceName());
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
            if (edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoap.class.isAssignableFrom(serviceEndpointInterface)) {
                edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoapStub _stub = new edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoapStub(new java.net.URL(SDARTSIndexServiceSoap_address), this);
                _stub.setPortName(getSDARTSIndexServiceSoapWSDDServiceName());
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
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        String inputPortName = portName.getLocalPart();
        if ("SDARTSIndexServiceSoap".equals(inputPortName)) {
            return getSDARTSIndexServiceSoap();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://SDARTSIndex.sdarts.cs.columbia.edu", "SDARTSIndexService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("SDARTSIndexServiceSoap"));
        }
        return ports.iterator();
    }

}
