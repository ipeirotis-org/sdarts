/**
 * SdartsSearchServiceSoapBindingStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts;

public class SdartsSearchServiceSoapBindingStub extends org.apache.axis.client.Stub implements edu.columbia.cs.sdarts.SdartsSearch {
    private java.util.Vector cachedSerClasses = new java.util.Vector();
    private java.util.Vector cachedSerQNames = new java.util.Vector();
    private java.util.Vector cachedSerFactories = new java.util.Vector();
    private java.util.Vector cachedDeserFactories = new java.util.Vector();

    public SdartsSearchServiceSoapBindingStub() throws org.apache.axis.AxisFault {
         this(null);
    }

    public SdartsSearchServiceSoapBindingStub(java.net.URL endpointURL, javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
         this(service);
         super.cachedEndpoint = endpointURL;
    }

    public SdartsSearchServiceSoapBindingStub(javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
        if (service == null) {
            super.service = new org.apache.axis.client.Service();
        } else {
            super.service = service;
        }
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryDefinition");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.QueryDefinition.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "SdartsCollection");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.SdartsCollection.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryField");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.QueryField.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "CollectionResult");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.CollectionResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfCollectionResult");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.CollectionResult[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfQueryDefinition");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.QueryDefinition[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfCollectionResultRecord");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.CollectionResultRecord[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "CollectionResultRecord");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.CollectionResultRecord.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryResult");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.QueryResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfQueryField");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.QueryField[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfMetaSearchQuery");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.MetaSearchQuery[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_double");
            cachedSerQNames.add(qName);
            cls = double[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "MetaSearchQuery");
            cachedSerQNames.add(qName);
            cls = edu.columbia.cs.sdarts.MetaSearchQuery.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfArrayOf_xsd_string");
            cachedSerQNames.add(qName);
            cls = java.lang.String[][].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

    }

    private org.apache.axis.client.Call createCall() throws java.rmi.RemoteException {
        try {
            org.apache.axis.client.Call _call =
                    (org.apache.axis.client.Call) super.service.createCall();
            if (super.maintainSessionSet) {
                _call.setMaintainSession(super.maintainSession);
            }
            if (super.cachedUsername != null) {
                _call.setUsername(super.cachedUsername);
            }
            if (super.cachedPassword != null) {
                _call.setPassword(super.cachedPassword);
            }
            if (super.cachedEndpoint != null) {
                _call.setTargetEndpointAddress(super.cachedEndpoint);
            }
            if (super.cachedTimeout != null) {
                _call.setTimeout(super.cachedTimeout);
            }
            if (super.cachedPortName != null) {
                _call.setPortName(super.cachedPortName);
            }
            java.util.Enumeration keys = super.cachedProperties.keys();
            while (keys.hasMoreElements()) {
                java.lang.String key = (java.lang.String) keys.nextElement();
                if(_call.isPropertySupported(key))
                    _call.setProperty(key, super.cachedProperties.get(key));
                else
                    _call.setScopedProperty(key, super.cachedProperties.get(key));
            }
            // All the type mapping information is registered
            // when the first call is made.
            // The type mapping information is actually registered in
            // the TypeMappingRegistry of the service, which
            // is the reason why registration is only needed for the first call.
            synchronized (this) {
                if (firstCall()) {
                    // must set encoding style before registering serializers
                    _call.setEncodingStyle(org.apache.axis.Constants.URI_SOAP11_ENC);
                    for (int i = 0; i < cachedSerFactories.size(); ++i) {
                        java.lang.Class cls = (java.lang.Class) cachedSerClasses.get(i);
                        javax.xml.namespace.QName qName =
                                (javax.xml.namespace.QName) cachedSerQNames.get(i);
                        java.lang.Class sf = (java.lang.Class)
                                 cachedSerFactories.get(i);
                        java.lang.Class df = (java.lang.Class)
                                 cachedDeserFactories.get(i);
                        _call.registerTypeMapping(cls, qName, sf, df, false);
                    }
                }
            }
            return _call;
        }
        catch (java.lang.Throwable t) {
            throw new org.apache.axis.AxisFault("Failure trying to get the Call object", t);
        }
    }

    public java.lang.String[] getSdartsSearchServers() throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string"), java.lang.String[].class);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "getSdartsSearchServers"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (java.lang.String[]) _resp;
            } catch (java.lang.Exception _exception) {
                return (java.lang.String[]) org.apache.axis.utils.JavaUtils.convert(_resp, java.lang.String[].class);
            }
        }
    }

    public java.lang.String[] getSearchableCollections(java.lang.String in0) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.addParameter(new javax.xml.namespace.QName("", "in0"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_string"), java.lang.String[].class);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "getSearchableCollections"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {in0});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (java.lang.String[]) _resp;
            } catch (java.lang.Exception _exception) {
                return (java.lang.String[]) org.apache.axis.utils.JavaUtils.convert(_resp, java.lang.String[].class);
            }
        }
    }

    public edu.columbia.cs.sdarts.SdartsCollection getCollectionData(java.lang.String in0, java.lang.String in1) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.addParameter(new javax.xml.namespace.QName("", "in0"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in1"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "SdartsCollection"), edu.columbia.cs.sdarts.SdartsCollection.class);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "getCollectionData"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {in0, in1});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (edu.columbia.cs.sdarts.SdartsCollection) _resp;
            } catch (java.lang.Exception _exception) {
                return (edu.columbia.cs.sdarts.SdartsCollection) org.apache.axis.utils.JavaUtils.convert(_resp, edu.columbia.cs.sdarts.SdartsCollection.class);
            }
        }
    }

    public java.lang.String[][] getCollectionContentSummary(java.lang.String in0, java.lang.String in1) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.addParameter(new javax.xml.namespace.QName("", "in0"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in1"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfArrayOf_xsd_string"), java.lang.String[][].class);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "getCollectionContentSummary"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {in0, in1});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (java.lang.String[][]) _resp;
            } catch (java.lang.Exception _exception) {
                return (java.lang.String[][]) org.apache.axis.utils.JavaUtils.convert(_resp, java.lang.String[][].class);
            }
        }
    }

    public edu.columbia.cs.sdarts.QueryResult doQuery(edu.columbia.cs.sdarts.MetaSearchQuery in0, java.lang.String in1) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.addParameter(new javax.xml.namespace.QName("", "in0"), new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "MetaSearchQuery"), edu.columbia.cs.sdarts.MetaSearchQuery.class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in1"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryResult"), edu.columbia.cs.sdarts.QueryResult.class);
		_call.setTimeout(new Integer(300000)); // Wait for 5 minutes for the answer
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "doQuery"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {in0, in1});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (edu.columbia.cs.sdarts.QueryResult) _resp;
            } catch (java.lang.Exception _exception) {
                return (edu.columbia.cs.sdarts.QueryResult) org.apache.axis.utils.JavaUtils.convert(_resp, edu.columbia.cs.sdarts.QueryResult.class);
            }
        }
    }

    public edu.columbia.cs.sdarts.QueryResult doQueries(edu.columbia.cs.sdarts.MetaSearchQuery[] in0, java.lang.String in1) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.addParameter(new javax.xml.namespace.QName("", "in0"), new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfMetaSearchQuery"), edu.columbia.cs.sdarts.MetaSearchQuery[].class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in1"), new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, javax.xml.rpc.ParameterMode.IN);
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryResult"), edu.columbia.cs.sdarts.QueryResult.class);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "doQueries"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {in0, in1});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (edu.columbia.cs.sdarts.QueryResult) _resp;
            } catch (java.lang.Exception _exception) {
                return (edu.columbia.cs.sdarts.QueryResult) org.apache.axis.utils.JavaUtils.convert(_resp, edu.columbia.cs.sdarts.QueryResult.class);
            }
        }
    }

    public edu.columbia.cs.sdarts.MetaSearchQuery doFeedback(edu.columbia.cs.sdarts.MetaSearchQuery in0, edu.columbia.cs.sdarts.QueryResult in1, double[] in2, edu.columbia.cs.sdarts.CollectionResultRecord[] in3) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.addParameter(new javax.xml.namespace.QName("", "in0"), new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "MetaSearchQuery"), edu.columbia.cs.sdarts.MetaSearchQuery.class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in1"), new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryResult"), edu.columbia.cs.sdarts.QueryResult.class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in2"), new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOf_xsd_double"), double[].class, javax.xml.rpc.ParameterMode.IN);
        _call.addParameter(new javax.xml.namespace.QName("", "in3"), new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfCollectionResultRecord"), edu.columbia.cs.sdarts.CollectionResultRecord[].class, javax.xml.rpc.ParameterMode.IN);
        _call.setReturnType(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "MetaSearchQuery"), edu.columbia.cs.sdarts.MetaSearchQuery.class);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("");
        _call.setOperationStyle("rpc");
        _call.setOperationName(new javax.xml.namespace.QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "doFeedback"));

        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {in0, in1, in2, in3});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            try {
                return (edu.columbia.cs.sdarts.MetaSearchQuery) _resp;
            } catch (java.lang.Exception _exception) {
                return (edu.columbia.cs.sdarts.MetaSearchQuery) org.apache.axis.utils.JavaUtils.convert(_resp, edu.columbia.cs.sdarts.MetaSearchQuery.class);
            }
        }
    }

}
