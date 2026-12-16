/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: SdartsSoapTestClient.java,v $
 * Revision 1.2  2003/10/04 16:50:48  dli2test
 * Created a "doc" directory with the documentation.
 * 
 * Made minor changed to ExampleTest.java 
 * 
 * Changed default sdarts server to sdarts.cs.columbia.edu:9090/sdarts
 *
 * Revision 1.1  2003/06/29 18:31:25  dli2test
 * *** empty log message ***
 *
 * Revision 1.7  2003/06/27 04:51:55  dli2test
 * Removed useless imports
 *
 * Revision 1.6  2003/02/09 19:32:17  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 *
 * THis is just a java class that tests all the classes used in making
 * the SDARTS Soap webservice
 */

package edu.columbia.cs.sdarts.soapAPI;

import javax.xml.namespace.QName;
import javax.xml.rpc.ParameterMode;
import javax.xml.rpc.encoding.XMLType;

import org.apache.axis.AxisFault;
import org.apache.axis.client.Call;
import org.apache.axis.client.Service;

public class SdartsSoapTestClient{

    public static void main( String args[] ) throws Exception{
        String endpointURL = "http://sdarts.cs.columbia.edu:8080/axis/services/";

        Service  service = new Service();
        Call     call    = (Call) service.createCall();
        QName    metaSearchQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "MetaSearchQuery" );
        QName    queryDefQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryDefinition" );
        QName    crQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "CollectionResult" );
        QName    crrQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "CollectionResultRecord" );
        QName    sdartsCollQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "SdartsCollection" );
        QName    qrQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "QueryResult" );
        // QName    array2dQN      = new QName( "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "ArrayOfArrayOf_xsd_string" );


        call.registerTypeMapping(MetaSearchQuery.class, metaSearchQN,
                      new org.apache.axis.encoding.ser.BeanSerializerFactory(MetaSearchQuery.class, metaSearchQN),        
                      new
                          org.apache.axis.encoding.ser.BeanDeserializerFactory(MetaSearchQuery.class, metaSearchQN));        

        call.registerTypeMapping(QueryDefinition.class, queryDefQN,
                      new org.apache.axis.encoding.ser.BeanSerializerFactory(QueryDefinition.class, queryDefQN),        
                      new
                          org.apache.axis.encoding.ser.BeanDeserializerFactory(QueryDefinition.class, queryDefQN));        

        call.registerTypeMapping(QueryResult.class, qrQN,
                      new org.apache.axis.encoding.ser.BeanSerializerFactory(QueryResult.class, qrQN),        
                      new
                          org.apache.axis.encoding.ser.BeanDeserializerFactory(QueryResult.class, qrQN));        

        call.registerTypeMapping(CollectionResult.class, crQN,
                      new org.apache.axis.encoding.ser.BeanSerializerFactory(CollectionResult.class, crQN),        
                      new
                          org.apache.axis.encoding.ser.BeanDeserializerFactory(CollectionResult.class, crQN));        

        call.registerTypeMapping(CollectionResultRecord.class, crrQN,
                      new org.apache.axis.encoding.ser.BeanSerializerFactory(CollectionResultRecord.class, crrQN),        
                      new
                          org.apache.axis.encoding.ser.BeanDeserializerFactory(CollectionResultRecord.class, crrQN));        
        call.registerTypeMapping(SdartsCollection.class, sdartsCollQN,
                      new org.apache.axis.encoding.ser.BeanSerializerFactory(SdartsCollection.class, sdartsCollQN),        
                      new
                          org.apache.axis.encoding.ser.BeanDeserializerFactory(SdartsCollection.class, sdartsCollQN));        


        try {
            Call c1 = (Call) service.createCall();
            c1.setTargetEndpointAddress( new java.net.URL( endpointURL) );
            c1.setOperationName( new QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "getSdartsSearchServers") );
//            call.addParameter( "arg1", qn, ParameterMode.IN );
//            call.setReturnType( org.apache.axis.encoding.XMLType.XSD_STRING );

            String[] result = (String[]) c1.invoke( new Object[] {} );
            for( int i = 0; i< result.length; i++ )
                System.out.println( result[ i ] );

            String server = result[ 0 ];

            Call c2 = (Call) service.createCall();
            c2.setTargetEndpointAddress( new java.net.URL( endpointURL) );
            c2.setOperationName( new QName(
                "http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch", "getSearchableCollections") );
            c2.addParameter( "arg1", XMLType.XSD_STRING, ParameterMode.IN );
            c2.setReturnType( org.apache.axis.encoding.XMLType.SOAP_ARRAY );

            result = (String[]) c2.invoke( new Object[] { server } );
            for( int i = 0; i< result.length; i++ )
                System.out.println( result[ i ] );

            Call c3 = (Call) service.createCall();
            c3.setTargetEndpointAddress( new java.net.URL( endpointURL) );
            c3.setOperationName( new QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch",
                                           "getCollectionData") );
            c3.addParameter( "arg1", XMLType.XSD_STRING,
                             ParameterMode.IN );
            c3.addParameter( "arg2", XMLType.XSD_STRING, ParameterMode.IN );
            c3.setReturnType( sdartsCollQN );
            SdartsCollection c = ( SdartsCollection)c3.invoke( new
                Object[]{ "pubmed", server } );
            System.out.println( "<<< Collection Info >>>" );
            System.out.println( c.getShortName() );
            System.out.println( c.getLongName() );
            System.out.println( c.getCollectionAbstract() );
            System.out.println( c.getRankAlgorithm() );
            System.out.println( c.getLinkage() );
            System.out.println( c.getLastModified() );
            System.out.println( c.getLanguage() );
            String[] sws = c.getStopWords();
            if( sws != null )
                for( int i = 0; i < sws.length; i++ )
                    System.out.println( sws[ i] );
            String[] qparts = c.getQueryParts();
            if( qparts != null )
                for( int i = 0; i < qparts.length; i++ )
                    System.out.println( qparts[ i] );
            String[] qfields = c.getQueryFields();
            if( qfields != null )
                for( int i = 0; i < qfields.length; i++ )
                    System.out.println( qfields[ i] );
            
            //do a query
            call.setTargetEndpointAddress( new java.net.URL( endpointURL) );
            call.setOperationName( new QName("http://sdarts.cs.columbia.edu:8080/axis/services/SdartsSearch",
                                             "doQuery") );
            call.addParameter( new QName( "", "arg1" ), metaSearchQN, ParameterMode.IN );
            call.addParameter( "arg2", XMLType.XSD_STRING, ParameterMode.IN );
            call.setReturnType( qrQN );

            System.out.println( "<< queryDefinition >>" );
            QueryDefinition qd = new QueryDefinition();
            qd.setAny( "breast cancer" );
            qd.setAuthor( "john" );
            qd.setLinkage( "i don't know" );
            qd.setTitle( "breast" );
//            String[] used = qd.getUsedFieldValuePairs();
//            for( int i = 0; i<used.length; i++ )
//                System.out.println( used[ i ] );
            
            MetaSearchQuery msq = new MetaSearchQuery();
            msq.setQuery( qd );
            msq.setQueryCollections( new String[]{ "pubmed", "medcorpus" } );
            
            QueryResult queryResult = (QueryResult)call.invoke( new Object[]{ msq, server } );
            System.out.println( queryResult );
            
            CollectionResult[] crs = queryResult.getQueryResults();
            for( int i = 0; i < crs.length; i++ ){

                CollectionResult cr = (CollectionResult)crs[i];
                System.out.println( "\n\n<<<<<<< HERE'S THE RESULTS >>>>>>>" );
                System.out.println( cr.getCollectionName() );
                System.out.println( cr.getQueryString() );
                
                CollectionResultRecord[] records = cr.getCollectionResults();
                
                for( int j = 0; j < records.length; j++ ){
                    System.out.println( records[ j ].getAuthor() );
                    System.out.println( records[ j ].getTitle() );
                    System.out.println( records[ j ].getSourceURL() );
                    System.out.println( "\n" );
                }
            }

        } catch (AxisFault fault) {
            System.out.println(  "Error : " + fault.toString() );
        }
    }
}
