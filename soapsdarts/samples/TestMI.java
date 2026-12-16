/*
 * Created on Oct 23, 2003
 * 
 * To change the template for this generated file go to Window>Preferences>Java>Code Generation>Code and Comments
 */
package samples;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import edu.columbia.cs.sdarts.CollectionResult;
import edu.columbia.cs.sdarts.CollectionResultRecord;
import edu.columbia.cs.sdarts.MetaSearchQuery;
import edu.columbia.cs.sdarts.QueryResult;
import edu.columbia.cs.sdarts.SdartsSearch;
import edu.columbia.cs.sdarts.SdartsSearchServiceLocator;
import edu.columbia.cs.sdarts.mi.*;

/**
 * @author pirot
 * 
 * To change the template for this generated type comment go to Window>Preferences>Java>Code Generation>Code and Comments
 */
public class TestMI {

	public static void main(String[] args) {

		String server = "http://sdarts.cs.columbia.edu:9090/sdarts";
		String MIxml = new String();
		try {
			SdartsSearchServiceLocator sssl = new SdartsSearchServiceLocator();
			SdartsSearch SdartsService = sssl.getSdartsSearchService();
			StringBuffer sb = new StringBuffer();
			try {
				String line;
				BufferedReader br = new BufferedReader(new FileReader(new File("sample4.xml")));
				while ((line = br.readLine()) != null) {
					sb.append(line);
				}
			} catch (FileNotFoundException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			MIxml = sb.toString();
			MIQuery mmiq = new MIQuery(server);
			MetaSearchQuery[] mq = mmiq.map(MIxml);
			System.out.println("MQ=" + mq.length);
			// QueryResult queryResult = SdartsService.doQueries(mq, server);
			for (int C=0; C<mq.length; C++) {
			System.out.println("C="+C);
 			QueryResult queryResult = SdartsService.doQuery(mq[C], server);
			CollectionResult[] crs = queryResult.getQueryResults();
			for (int i = 0; i < crs.length; i++) {
				CollectionResult cr = (CollectionResult) crs[i];
				System.out.println("\n\n<<<<<<< *** >>>>>>>");
				System.out.println(cr.getCollectionName());
				System.out.println(cr.getQueryString());
				CollectionResultRecord[] records = cr.getCollectionResults();
				System.out.println("Got " + Math.max(cr.getNumMatches(), records.length) + " matches");
				for (int j = 0; j < Math.min(3, records.length); j++) {
					System.out.println((j + 1) + ".--------------");
					System.out.println(records[j].getAuthor());
					System.out.println(records[j].getTitle());
					System.out.println(records[j].getSourceURL());
					System.out.println("\n");
				}
			}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}