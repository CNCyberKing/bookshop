package uk.ac.lboro.bookshop;

/*
 * The Paperback child class contains attributes, constructors, and methods that can be used to create a Paperback object.
 * The class inherits each of the methods of the Book class.
 */

public class Paperback extends Book {

	//Attributes
	private int pages;
	private String condition;

	//Constructors
	public Paperback(String barcode, String type, String title, String language,
			String genre, String releaseDate, int stock, double retailPrice,
			int pages, String condition) {

		super(barcode, type, title, language, genre, releaseDate, stock, retailPrice);

		this.pages = pages;
		this.condition = condition;
		
	}

	//Methods
	public void setPages(int pages) {
		this.pages = pages;
	}
	
	public int getPages() {
		return pages;
	}
	
	public void setCondition(String condition) {
		this.condition = condition;
	}

	public String getCondition() {
		return condition;
	}

}