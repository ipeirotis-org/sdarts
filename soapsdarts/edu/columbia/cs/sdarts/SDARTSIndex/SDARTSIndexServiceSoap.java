/**
 * SDARTSIndexServiceSoap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis WSDL2Java emitter.
 */

package edu.columbia.cs.sdarts.SDARTSIndex;

public interface SDARTSIndexServiceSoap extends java.rmi.Remote {

    // Adds SDARTS server to the database.<br/>Returns error if SDARTS server
    // with the same URL already exists.<br/><br/>Parameters :<br/><br/>1.
    // url - SDARTS server SOAP url<br/><br/>2. description - description
    // of the SDARTS server being added<br/><br/>3. bAddCollections - Indicates
    // whether to add collections to the database or just add the record
    // for the server<br/>It is useful if not all the collections on the
    // server are supposed to be added to the database,<br/>in this case
    // one can just add the mains SDARTS server and the add desired collections
    // one by one using<br/>addSDARTSCollection()<br/><br/>Returns :<br/><br/>"ok"
    // is successful, error message if failed<br/><br/>
    public java.lang.String addSDARTSServer(java.lang.String url, java.lang.String description, boolean bAddCollections) throws java.rmi.RemoteException;

    // Deletes SDARTS server and all its collections from the database.<br/>Returns
    // error in no such SDARTS server exists in the database.<br/><br/>Parameters
    // :<br/><br/>1. url - SDARTS server SOAP url<br/><br/>Returns :<br/><br/>"ok"
    // is successful, error message if failed<br/><br/>
    public java.lang.String deleteSDARTSServer(java.lang.String url) throws java.rmi.RemoteException;

    // Adds SDARTS collection to the database.<br/>Returns error if SDARTS
    // collection specified in the arguments already exists.<br/><br/>Parameters
    // :<br/><br/>1. url - SDARTS server SOAP url<br/><br/>2. Collection
    // name - name of the collection <br/><br/>Returns :<br/><br/>"ok" is
    // successful, error message if failed<br/><br/>
    public java.lang.String addSDARTSCollection(java.lang.String SDARTSserverURL, java.lang.String collection) throws java.rmi.RemoteException;

    // Deletes SDARTS collection from the database.<br/>Returns error in
    // no such SDARTS server and collection combination exists in the database.<br/><br/>Parameters
    // :<br/><br/>1. url - SDARTS server SOAP url<br/><br/>2. Collection
    // name <br/><br/>Returns :<br/><br/>"ok" is successful, error message
    // if failed<br/><br/>
    public java.lang.String deleteSDARTSCollection(java.lang.String SDARTSserverURL, java.lang.String collection) throws java.rmi.RemoteException;

    // Gets term frequency for the specified term.<br/>Returns error (-1)
    // in no such SDARTS server, collection, field and term combination exists
    // in the database.<br/><br/>Parameters :<br/><br/>1. url - SDARTS server
    // SOAP url<br/><br/>2. CollectionName - collection name<br/><br/>3.
    // Field - field name<br/><br/>4. Word - word for which information is
    // desired<br/><br/>5. bUseShrunkContentSimmary - if true, shrunk content
    // summary is going to be used instead of the "real" one<br/><br/>Returns
    // :<br/><br/>Term Frequency if successful, -1 if failed<br/><br/>
    public double getTermFrequency(java.lang.String SDARTSserverURL, java.lang.String collectionName, java.lang.String field, java.lang.String word, boolean bUseShrunkContentSimmary) throws java.rmi.RemoteException;

    // Gets document frequency for the specified term.<br/>Returns error
    // (-1) in no such SDARTS server, collection, field and term combination
    // exists in the database.<br/><br/>Parameters :<br/><br/>1. url - SDARTS
    // server SOAP url<br/><br/>2. CollectionName - collection name<br/><br/>3.
    // Field - field name<br/><br/>4. Word - word for which information is
    // desired<br/><br/>5. bUseShrunkContentSimmary - if true, shrunk content
    // summary is going to be used instead of the "real" one<br/><br/>Returns
    // :<br/><br/>Document Frequency if successful, -1 if failed<br/><br/>
    public double getDocumentFrequency(java.lang.String SDARTSserverURL, java.lang.String collectionName, java.lang.String field, java.lang.String word, boolean bFromShrunkContentSimmary) throws java.rmi.RemoteException;

    // Computes "technical level" (complexity) of SDARTS server/collection/field.<br/>Returns
    // error in no such SDARTS server/collection/Field exists in the database.<br/><br/>Parameters
    // :<br/><br/>1. url - SDARTS server SOAP url<br/><br/>2. CollectionName
    // - collection name<br/><br/>3. Field - field name - if not supplied
    // we calculate "technical level" (complexity) accross entire SDARTS
    // server<br/><br/>Returns :<br/><br/>"Technical Level" (Complexity)
    // - avearge number of syllable in the term, -1 if failed<br/><br/>
    public double getTechnicalLevel(java.lang.String SDARTSserverURL, java.lang.String collectionName, java.lang.String field, boolean bRefresh) throws java.rmi.RemoteException;

    // Computes top K collections based on a given query for a given server.<br/>Returns
    // error in no such SDARTS server exists in the database.<br/>See <a
    // href="http://www1.cs.columbia.edu/~gravano/Papers/2004/sigmod2004.pdf">documentation</a>
    // for algorithm details<br/><br/>Parameters :<br/><br/>1. url - SDARTS
    // server SOAP url<br/><br/>2. Query<br/><br/>3. topK - number of top-ranked
    // collections to return<br/><br/>4. algorithm : DBSelectionAlgorithms.bGLOSS
    // | DBSelectionAlgorithms.CORI | DBSelectionAlgorithms.LM<br/><br/>5.
    // bUseShrunkContentSummaries - if set, use "shrunk" content summaries
    // instead of the "real ones"<br/><br/>Returns :<br/><br/>Sorted array
    // of collection names in order of relevance (top score first).<br/><br/>
    public edu.columbia.cs.sdarts.SDARTSIndex.ArrayOfString selectDatabases(java.lang.String SDARTSserverURL, java.lang.String query, long topK, edu.columbia.cs.sdarts.SDARTSIndex.DBSelectionAlgorithms algorithm, boolean bUseShrunkContentSummaries) throws java.rmi.RemoteException;

    // Computes bGLOSS scores for chosen server/collection.<br/>Returns error
    // in no such SDARTS server exists in the database.<br/>See <a href="http://www1.cs.columbia.edu/~gravano/Papers/2004/sigmod2004.pdf">documentation</a>
    // for algorithm details<br/><br/>Parameters :<br/><br/>1. url - SDARTS
    // server SOAP url<br/><br/>2. CollectionName - name of the collection,
    // if empty, results for all the collections on the server are computed<br/><br/>3.
    // Query<br/><br/>4. bUseShrunkContentSummaries - if set, use "shrunk"
    // content summaries instead of the "real ones"<br/><br/>Returns :<br/><br/>XML
    // with bGLOSS score(s) for chosen server/collection.<br/><br/>
    public java.lang.String get_bGLOSS_score(java.lang.String SDARTSserverURL, java.lang.String collectionName, java.lang.String query, boolean bUseShrunkContentSummaries) throws java.rmi.RemoteException;

    // Computes CORI scores for chosen server/collection.<br/>Returns error
    // in no such SDARTS server exists in the database.<br/>See <a href="http://www1.cs.columbia.edu/~gravano/Papers/2004/sigmod2004.pdf">documentation</a>
    // for algorithm details<br/><br/>Parameters :<br/><br/>1. url - SDARTS
    // server SOAP url<br/><br/>2. CollectionName - name of the collection,
    // if empty, results for all the collections on the server are computed<br/><br/>3.
    // Query<br/><br/>4. bUseShrunkContentSummaries - if set, use "shrunk"
    // content summaries instead of the "real ones"<br/><br/>Returns :<br/><br/>XML
    // with CORI score(s) for chosen server/collection.<br/><br/>
    public java.lang.String get_CORI_score(java.lang.String SDARTSserverURL, java.lang.String collectionName, java.lang.String query, boolean bUseShrunkContentSummaries) throws java.rmi.RemoteException;

    // Computes LM scores for chosen server/collection.<br/>Returns error
    // in no such SDARTS server exists in the database.<br/>See <a href="http://www1.cs.columbia.edu/~gravano/Papers/2004/sigmod2004.pdf">documentation</a>
    // for algorithm details<br/><br/>Parameters :<br/><br/>1. url - SDARTS
    // server SOAP url<br/><br/>2. CollectionName - name of the collection,
    // if empty, results for all the collections on the server are computed<br/><br/>3.
    // Query<br/><br/>4. bUseShrunkContentSummaries - if set, use "shrunk"
    // content summaries instead of the "real ones"<br/><br/>Returns :<br/><br/>XML
    // with LM score(s) for chosen server/collection.<br/><br/>
    public java.lang.String get_LM_score(java.lang.String SDARTSserverURL, java.lang.String collectionName, java.lang.String query, boolean bUseShrunkContentSummaries) throws java.rmi.RemoteException;

    // Generates Shrunk Content Summary for chosen collection.<br/>Returns
    // error in no such SDARTS server exists in the database.<br/>Attention
    // : this function migth take up to 1 hour to complete!!!<br/>See <a
    // href="http://www1.cs.columbia.edu/~gravano/Papers/2004/sigmod2004.pdf">documentation</a>
    // for algorithm details<br/><br/>Parameters :<br/><br/>1. url - SDARTS
    // server SOAP url<br/><br/>2. CollectionName - name of the collection<br/><br/>3.
    // minDelta - max. difference of any lambda between iterations for the
    // alrogithm to complete<br/><br/>4. bRefresh - Refresh Caterory Content
    // Summaries<br/><br/>Returns :<br/><br/>"ok" if successfull, error message
    // otherwise.<br/><br/>
    public java.lang.String createShrunkContentSummary(java.lang.String SDARTSserverURL, java.lang.String collectionName, double minDelta, boolean bRefresh) throws java.rmi.RemoteException;
}
