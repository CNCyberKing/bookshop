package uk.ac.lboro.bookshop;

/*
 * The Ebook child class contains attributes, constructors, and methods that can be used to create an Ebook object.
 * The class inherits each of the methods of the Book class.
 */

public class Ebook extends Book {
	
	//Attributes
	private int pages;
	private String format;

	//Constructors
	public Ebook(String barcode, String type, String title, String language,
			String genre, String releaseDate, int stock, double retailPrice,
			int pages, String format) {
		

		super(barcode, type, title, language, genre, releaseDate, stock, retailPrice);

		this.pages = pages;
		this.format = format;
		
	}

	//Methods
	public void setPages(int pages) {
		this.pages = pages;
	}
	
	public int getPages() {
		return pages;
	}
	
	public void setFormat(String format) {
		this.format = format;
	}

	public String getFormat() {
		return format;
	}
	
}