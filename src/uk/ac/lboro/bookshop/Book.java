package uk.ac.lboro.bookshop;

//Imports
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

/*
 * The Book Abstract class contains attributes, constructors, and methods that can be used to create any type of book object.
 * The child classes that inherit these methods are Paperback, Audiobook, and Ebook.
 */

public class Book {

	//Attributes
	private String barcode;
	private String type;
	private String title;
	private String language;
	private String genre;
	private String releaseDate;
	private int stock;
	private double retailPrice;

	//Constructors
	public Book(String barcode, String type, String title, String language,
			String genre, String releaseDate, int stock, double retailPrice) {

		this.barcode = barcode;
		this.type = type;
		this.title = title;
		this.language = language;
		this.genre = genre;
		this.releaseDate = releaseDate;
		this.stock = stock;
		this.retailPrice = retailPrice;

	}

	//Methods
	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}

	public String getBarcode() {
		return barcode;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getType() {
		return type;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public String getLanguage() {
		return language;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getGenre() {
		return genre;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int getStock() {
		return stock;
	}

	public int buyStock() {
		++stock;
		return stock;
	}

	public int sellStock() {
		--stock;
		return stock;
	}

	public void setRetailPrice(double retailPrice) {
		this.retailPrice = retailPrice;
	}

	public double getRetailPrice() {
		return retailPrice;
	}

	//Get book data from the text file and return a HashMap
	public HashMap<String, Book> readFile2() {

		HashMap<String, Book> file2 = new HashMap<>();

		try {

			File inputFile = new File("Stock.txt");
			Scanner fileScanner = new Scanner(inputFile);

			while (fileScanner.hasNextLine()) {

				String line = fileScanner.nextLine();
				String[] parts = line.split(",");

				for (int i = 0; i < parts.length; i++) {

					parts[i] = parts[i].trim();

				}

				String key = parts[0];
				Book value;

				if (parts[1].equals("paperback")) {

					value = new Paperback(key, parts[1], parts[2], parts[3], parts[4], parts[5],
							Integer.parseInt(parts[6]), Double.parseDouble(parts[7]),
							Integer.parseInt(parts[8]), parts[9]);

				} 

				else if (parts[1].equals("ebook")) {

					value = new Ebook(key, parts[1], parts[2], parts[3], parts[4], parts[5],
							Integer.parseInt(parts[6]), Double.parseDouble(parts[7]),
							Integer.parseInt(parts[8]), parts[9]);
				} 

				else if (parts[1].equals("audiobook")) {

					value = new Audiobook(key, parts[1], parts[2], parts[3], parts[4], parts[5],
							Integer.parseInt(parts[6]), Double.parseDouble(parts[7]),
							Double.parseDouble(parts[8]), parts[9]);
				} 

				else {

					continue;

				}

				file2.put(key, value);

			}

			fileScanner.close();

		}

		catch(FileNotFoundException e) {

			System.out.println("File not found: " + e.getMessage());

		}

		return file2;

	}

}