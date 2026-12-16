/**
 * Class written to test the generated classes from wsdl2java
 */

package samples;

import edu.columbia.cs.sdarts.SdartsSearchServiceLocator;
import edu.columbia.cs.sdarts.SdartsSearch;
import edu.columbia.cs.sdarts.SdartsCollection;
import edu.columbia.cs.sdarts.QueryDefinition;
import edu.columbia.cs.sdarts.MetaSearchQuery;
import edu.columbia.cs.sdarts.QueryResult;
import edu.columbia.cs.sdarts.CollectionResult;
import edu.columbia.cs.sdarts.CollectionResultRecord;
import edu.columbia.cs.sdarts.QueryField;
import edu.columbia.cs.sdarts.SDARTSIndex.DBSelectionAlgorithms;
import edu.columbia.cs.sdarts.SDARTSIndex.ArrayOfString;
import edu.columbia.cs.sdarts.SDARTSIndex.SDARTSIndexServiceLocator;

public class ExampleTest{

    public static void main( String args[] ){
        
        SdartsSearchServiceLocator sssl = new
            SdartsSearchServiceLocator();

        try{
            
			System.out.println("SDARTSIndex - begin testing");
			System.out.println();
			SDARTSIndexServiceLocator SDARTSIndex = new SDARTSIndexServiceLocator();
            
			double res = SDARTSIndex.getSDARTSIndexServiceSoap().getTechnicalLevel("http://sdarts.cs.columbia.edu:9090/sdarts", "", "", false);
			System.out.println("Technical Level for http://sdarts.cs.columbia.edu:9090/sdarts is " + res );
			System.out.println("");
			
			ArrayOfString strings = SDARTSIndex.getSDARTSIndexServiceSoap().selectDatabases("http://sdarts.cs.columbia.edu:9090/sdarts", "heart liver", 10, DBSelectionAlgorithms.bGLOSS, false);
			
			System.out.println("selectDatabases : bGLOSS");
			String[] results = strings.getString();
			for (int i = 0; i < results.length; i++)
				System.out.println("     " + results[i]);
				
			System.out.println("");
			
			double freq = SDARTSIndex.getSDARTSIndexServiceSoap().getDocumentFrequency("http://sdarts.cs.columbia.edu:9090/sdarts", "pubmed", "body-of-text", "heart", false);
			System.out.println("Document Frequency for word \"heart\" in \"pubmed\" collection (\"body-of-text\" field) is " + freq);
			System.out.println("");
			
			freq = SDARTSIndex.getSDARTSIndexServiceSoap().getTermFrequency("http://sdarts.cs.columbia.edu:9090/sdarts", "pubmed", "body-of-text", "heart", false);
			System.out.println("Term Frequency for word \"heart\" in \"pubmed\" collection (\"body-of-text\" field) is " + freq);
			System.out.println("");
			
			//SDARTSIndex.getSDARTSIndexServiceSoap().createShrunkContentSummary("http://sdarts.cs.columbia.edu:9090/sdarts", "medcorpus", 0.02, false);
			
			System.out.println("SDARTSIndex - end testing");
			System.out.println();
            

            SdartsSearch myService = sssl.getSdartsSearchService();
			
            //get the available servers
            String[] servers = myService.getSdartsSearchServers();
			//String[] servers = new String[]{ "http://localhost:8082/sdarts" };
			//String	 col = "pubmed";
            
            System.out.println( "<< Available Servers >>");
            for( int i = 0; i < servers.length; i++ ){
                System.out.println( servers[i] );
            }

            //get the available collections
            String[] collections =
                myService.getSearchableCollections( servers[0] );

            System.out.println( "<< Available Collections >>");
            for( int i = 0; i < collections.length; i++ ){
                System.out.println( collections[i] );

            
            //find out about a collection
            System.out.println( "<< Find Information about a collection >>" );
            
            SdartsCollection c = myService.getCollectionData(
			collections[i], servers[ 0 ] );
            System.out.println( "Shortname:"+c.getShortName() );
            System.out.println( "Longname:"+c.getLongName() );
            System.out.println( "Abstractname:"+c.getCollectionAbstract() );
            System.out.println( "Rank:"+c.getRankAlgorithm() );
            System.out.println( "Linkage:"+c.getLinkage() );
            System.out.println( "Modified:"+c.getLastModified() );
            System.out.println( "Language:"+c.getLanguage() );
            System.out.println( "Classification:"+c.getClassification() );
            String[] sws = c.getStopWords();
            if( sws != null)
                for( int j = 0; j < sws.length; j++ )
                    System.out.println( sws[ j] );
            
            res = SDARTSIndex.getSDARTSIndexServiceSoap().getTechnicalLevel("http://sdarts.cs.columbia.edu:9090/sdarts", collections[i], "", false);
			System.out.println("Technical Level:" + res );
            
            
            
				System.out.println( "---Query Parts---" );
            String[] qparts = c.getQueryParts();
            if( qparts != null )
                for( int j = 0; j < qparts.length; j++ )
                    System.out.println( qparts[j] );

				System.out.println( "---Query Fields---" );

            String[] qfields = c.getQueryFields();
            if( qfields != null )
                for( int j = 0; j < qfields.length; j++ )
                    System.out.println( qfields[j] );
           
            //get the content summary.
            //String[][] contentSummary =
            //    myService.getCollectionContentSummary( collections[i],
            //                                           servers[ 0 ] );
            //System.out.println( "<< CONTENT SUMMARY >>" );
            //for( int j = 0;j < Math.min(10, contentSummary.length);j++ )
             //   System.out.println( contentSummary[j ][ 0 ] +" "+contentSummary[ j ][ 1 ] );
			}
            //do a query
            System.out.println( "<< Do a Query >>" );
            
            // (Author=michael AND title=cancer) OR
            // (Author=john AND body-of-text=diabetes) OR 

			QueryDefinition qd1 = new QueryDefinition();
			qd1.setTitle("cancer");
			qd1.setAuthor("michael");
            
			QueryDefinition qd2 = new QueryDefinition();
            // example of adding field through QueryDefinition properties
			QueryField[] qfs = new QueryField[] { new QueryField(), new QueryField() };
			qfs[0].setField("body-of-text");
			qfs[0].setValue("diabetes");
			qfs[1].setField("author");
			qfs[1].setValue("john");
			qd2.setFields(qfs);
			
			QueryDefinition qds[] = new QueryDefinition[] { qd1, qd2 };
            

//            String[] used = qd.getUsedFieldValuePairs();
//            for( int i = 0; i<used.length; i++ )
//                System.out.println( used[ i ] );

            MetaSearchQuery msq = new MetaSearchQuery();
			msq.setUseConjunctiveForm(false);
            msq.setQueries( qds );
            msq.setQueryCollections( new String[] {collections[0], collections[1], collections[2]}  );

//			System.out.println( "*** body of text = "+qd.getBodyOfText()+" ****" );
			System.out.println( "*** max results = "+msq.getMaxResults()+" ****" );
//			System.out.println( "*** author = "+qd.getAuthor()+" ***" );
            
            QueryResult queryResult = myService.doQuery( msq, servers[0] );

			if (queryResult==null) System.exit(-1);
			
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
            
        }catch( Exception e ){
            e.printStackTrace();
        }
    }
}
