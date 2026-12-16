/**
 * SDARTSIndexService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts.SDARTSIndex;

public interface SDARTSIndexService extends javax.xml.rpc.Service {

    // <b>SDARTSIndex is designed to encapsulate content summaries previously
    // held in XML files <br/>and make access time for this information faster
    // and easier.<br/><br/>SDARTSIndex implements 3 database selection algorithms
    // : bGLOSS, CORI and LM <br/><br/>Shrunk Content Summary Generation
    // Algorithm is implemented as well <br/><br/><br/></b>
    public java.lang.String getSDARTSIndexServiceSoapAddress();

    public edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoap getSDARTSIndexServiceSoap() throws javax.xml.rpc.ServiceException;

    public edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceSoap getSDARTSIndexServiceSoap(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
