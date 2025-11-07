package uk.ac.lboro.bookshop;

/*
 * The Audiobook child class contains attributes, constructors, and methods that can be used to create an Audiobook object.
 * The class inherits each of the methods of the Book class.
 */

public class Audiobook extends Book {
	
	//Attributes
	private double length; 
	private String format;

	//Constructors
	public Audiobook(String barcode, String type, String title, String language,
			String genre, String releaseDate, int stock, double retailPrice,
			double length, String format) {

		super(barcode, type, title, language, genre, releaseDate, stock, retailPrice);

		this.length = length; 
		this.format = format;
		
	}

	//Methods
	public void setLength(double length) {
		this.length = length;
	}
	
	public double getLength() { 
		return length; 
	} 
	
	public void setFormat(String format) {
		this.format = format;
	}

	public String getFormat() { 
		return format; 
	}
	
}