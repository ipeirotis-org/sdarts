/*
 * Created on Oct 7, 2003
 *
 */
package edu.columbia.cs.sdarts.soapAPI;

/**
 * @author Alex Besidski
 *
 */
public class QueryField 
{
	private String value;
	private String field;
	
	/**
	 * set field name
	 * @param name of the field
	 * @return none
	 */
	public void setField( String field )
	{
		this.field = field;
	}

	/**
	 * Get field name
	 * @param none
	 * @return the field as a String
	 */
	public String getField()
	{
		return this.field;
	}
	
	/**
	 * set field value
	 * @param value of the field
	 * @return none
	 */
	public void setValue( String value )
	{
		this.value = value;
	}

	/**
	 * Get field value
	 * @param none
	 * @return the value as a String
	 */
	public String getValue()
	{
		return this.value;
	}
}
