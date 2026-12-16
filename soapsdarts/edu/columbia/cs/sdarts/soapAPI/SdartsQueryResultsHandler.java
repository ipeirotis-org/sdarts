/**
 * SDARTS soap api
 * @author Boyle M Lee
 *
 * $Log: SdartsQueryResultsHandler.java,v $
 * Revision 1.2  2003/09/30 03:53:16  dli2test
 * fixed the handler to work with xml format changes
 *
 * Revision 1.1  2003/06/29 18:31:27  dli2test
 * *** empty log message ***
 *
 * Revision 1.6  2003/06/27 04:51:55  dli2test
 * Removed useless imports
 *
 * Revision 1.5  2003/02/09 19:32:17  dli2test
 * add cvs loggin, fix can't use different server bug
 *
 * This is an interally used class to parse the XML returned from an
 * SDARTS qyery and create a ColletionResult object.  This can only
 * handle the XML query resuls for a single collection.
 * This XML parser is implemented as a SAX parser that extends DefaultHandler
 */
package edu.columbia.cs.sdarts.soapAPI;

import java.io.IOException;
import java.util.Vector;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

import edu.columbia.cs.sdarts.webclient.SDARTSClient_utilities;

public class SdartsQueryResultsHandler extends DefaultHandler{

    XMLReader myReader = null;
    
    //no state
    final private int NONE = 0;

    //possible states for QNames
    private int qNameState = -1;
    final private int SOURCE = 1;
    final private int VALUE = 2;

    //possible states of document fields
    private int documentFieldState = 0;
    final private int TITLE = 1;
    final private int AUTHOR = 2;
    final private int LINK = 3;

    private boolean isFilter = false;
    private boolean isTerm   = false;

    private boolean isSqrDocument = false;
    private boolean isDocTerm = false;

    private String querySource = null;
    private String queryString = null;
    private int numAvailable = 0;

    private String title = null;
    private String author = null;
    private String link = null;

    //just to have.
    private int count = 0;

    private CollectionResult myResult = null;
    private Vector myResultRecords = null;
    private SDARTSClient_utilities cu = new SDARTSClient_utilities();

    /**
     * Emtpy Constructor
     */
    public SdartsQueryResultsHandler() 
        throws SAXException, ParserConfigurationException{
        myReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
        myReader.setContentHandler( this );

        this.qNameState = 0; 
        this.querySource = "";
        this.queryString = "";
        this.numAvailable = 0;
        this.title = new String();
        this.author = new String();
        this.link = new String();
        this.myResult = new CollectionResult();
        this.myResultRecords = new Vector();
    };

    /**
     * Gets the parser used to parse the XML
     * @param none
     * @return an XMLReader that parses the SDARTS query result XML
     */
    public XMLReader getParser(){
        return this.myReader;
    }

    /**
     * Uses the parser to parse the InputSource.  As a result, the
     * result member variable will be populated with results from the
     * SDARTS query.
     * @param is is an InputSource to parse
     * @return none
     */
    public void parse( InputSource is ) 
        throws SAXException, IOException{
        
        this.myReader.parse( is );
        
        //after we're finished parsing, create the
        //CollectionResult object
        this.myResult.setQueryString( this.queryString );
        this.myResult.setCollectionName( this.querySource );
        this.myResult.setNumMatches( this.numAvailable );
        this.myResult.setCollectionResults( ( CollectionResultRecord[] )( myResultRecords.toArray(
            new CollectionResultRecord[0] ) ) );
    }

    /**
     * Gets the CollectionResult object that was populated after
     * parsing the SDARTS query result XML
     * @param none
     * @return a CollectionResult containing all the results for the
     * collection
     */
    public CollectionResult getQueryResult(){
        return this.myResult;
    }

    /**
     * The expected startElement event handler for a SAX parser
     */
    public void startElement( String uri, String localName, 
                              String qName, Attributes attributes )
        throws SAXException
    {
		qName = cu.removeNamespace(qName);

        if( qName.equals( "sqresults" ) && attributes != null ){
            for( int i = 0; i< attributes.getLength(); i++ ){
                if( attributes.getQName( i ).equals( "numavailable" ) )
                    this.numAvailable = Integer.parseInt( attributes.getValue( i ) );
            }
        }
        else if( qName.equals( "source" ) )
            this.qNameState = SOURCE;
        else if ( qName.equals( "filter" ) ){
            this.isFilter = true;
            this.queryString += "( ";
        }
        else if( qName.equals( "term" ) )
            this.isTerm = true;
        else if( this.isFilter && this.isTerm ){
            if( qName.equals( "field" ) &&
                attributes != null ){
                for( int i = 0; i< attributes.getLength(); i++ ){
                    if( attributes.getQName( i ).equals( "name" ) )
                        this.queryString += attributes.getValue( i ) +
                            "=";
                }
            }
            
            if( qName.equals( "value" ) )
                this.qNameState = VALUE;
        }
        else if( qName.equals( "boolean-op" ) &&
            attributes != null ){
            for( int i = 0; i< attributes.getLength(); i++ ){
                if( attributes.getQName( i ).equals( "name" ) )
                    this.queryString += " " + attributes.getValue( i ) +
                        " ";
            }
        }
        else if( qName.equals( "sqrdocument" ) )
            this.isSqrDocument = true;
        else if( qName.equals( "doc-term" ) )
            this.isDocTerm = true;
        else if( this.isSqrDocument && this.isDocTerm ){
            if( qName.equals( "field" ) &&
                attributes != null ){
                for( int i = 0; i< attributes.getLength(); i++ ){
                    if( attributes.getQName( i ).equals( "name" ) ){
                        String value = attributes.getValue( i );
                        if( value.equals( "title" ) )
                            this.documentFieldState = TITLE;
                        else if( value.equals( "author" ) )
                            this.documentFieldState = AUTHOR;
                        else if( value.equals( "linkage" ) )
                            this.documentFieldState = LINK;
                    }
                }
            }
            
            if( qName.equals( "value" ) )
                this.qNameState = VALUE;
        }
    }
    
    /**
     * The expected endElement even handler for this SAX parser
     */
    public void endElement( String uri, String localName, 
                            String qName )
        throws SAXException
    {
		qName = cu.removeNamespace(qName);
        
        this.qNameState = NONE;
        
        if( qName.equals( "filter" ) ){
            this.isFilter = false;
            this.queryString += " ) ";
        }
        else if( qName.equals( "term" ) ) 
            this.isTerm = false;
        else if( qName.equals( "doc-term" ) )
        {
            this.isDocTerm = false;
			this.documentFieldState = NONE;
        }
//      else if( this.isSqrDocument && this.isDocTerm )
//		{
//            if( qName.equals( "field" ) )
//                this.documentFieldState = NONE;
//      }
        else if( qName.equals( "sqrdocument" ) ){
            this.isSqrDocument = false;
            this.count++;
//            System.out.println( "TITLE:  " + this.title );
//            System.out.println( "AUTHOR: " + this.author );
//            System.out.println( "LINK:   " + this.link );
//            System.out.println( "\n" );

            CollectionResultRecord crr = new CollectionResultRecord();
            crr.setAuthor( this.author );
            crr.setTitle( this.title );
            crr.setSourceURL( this.link );

            this.myResultRecords.add( crr );

            this.title = new String();
            this.author = new String();
            this.link = new String();
        }
    }

    /**
     * The expectd characters event handler for this SAX parser
     */
    public void characters( char[] ch, int start, int length )
    {
        if( this.qNameState == SOURCE )
            this.querySource = new String( ch, start, length );

        if( this.isFilter && this.isTerm ){
            if( this.qNameState == VALUE )
                this.queryString += new String( ch, start, length );
        }

        if( this.isSqrDocument && this.isDocTerm ){
            if( this.qNameState == VALUE ){
                if( this.documentFieldState == TITLE )
                    this.title += new String( ch, start, length );
                else if( this.documentFieldState == AUTHOR )
                    this.author += new String( ch, start, length );
                else if( this.documentFieldState == LINK )
                    this.link += new String( ch, start, length );
            }
        }
    }               
    
    /**
     * Get the source for this query.  AKA, the name of the
     * collection.
     */
    public String getQuerySource(){
        return this.querySource;
    }

    /**
     * Get the query string that was actually executed to retrieve
     * these results
     */
    public String getQueryString(){
        return this.queryString;
    }

    /**
     * Get the count of the number of results returned.
     */
    public int getCount(){
        return this.count;
    }

    /**
     * Get the number of available matches 
     */
    public int getNumAvailable(){
        return this.numAvailable;
    }

    /** 
     * A simple main method used to test this class as a singleton
     */
    public static void main( String args[] ){
        
        try {
            SdartsQueryResultsHandler program = new
                SdartsQueryResultsHandler();
        
            program.parse( new InputSource( new java.io.FileReader(
                "results.xml" ) ) );

            System.out.println( "\n" );
            System.out.println( "The Source is: " +
                                program.getQuerySource() );
            System.out.println( "The query string is: " +
                                program.getQueryString() );
            System.out.println( "The number of documents is: " +
                                program.getCount() );
            System.out.println( "The number of available matches is: "
                                + program.getNumAvailable() );

            CollectionResultRecord[] records = program.getQueryResult().getCollectionResults();
            System.out.println( "Found "+records.length+" results" );
            for( int j = 0; j < records.length; j++ ){
                System.out.println( records[ j ].getAuthor() );
                System.out.println( records[ j ].getTitle() );
                System.out.println( records[ j ].getSourceURL() );
                System.out.println( "\n" );
            }
            
        }catch( Exception e ){
            e.printStackTrace();
        }
    }
}
