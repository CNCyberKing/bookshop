package uk.ac.lboro.bookshop;

//Imports
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

/*
 * The UserAccount class contains attributes, constructors, and methods that can be used to create a UserAccount object.
 * The objects created with this class are user1, user2, user3, and user4.
 */

public class UserAccount {

	//Attributes
	private int userId;
	private String username;
	private String surname;
	private String houseNumber;
	private String postcode;
	private String city;
	private String balance;
	private String accessLevel;

	//Constructors
	public UserAccount(int userId, String username, String surname, String houseNumber,
			String postcode, String city, String balance, String accessLevel) {

		this.userId = userId;
		this.username = username;
		this.surname = surname;
		this.houseNumber = houseNumber;
		this.postcode = postcode;
		this.city = city;
		this.balance = balance;
		this.accessLevel = accessLevel;

	}

	//Methods
	public int getUserId() {
		return userId;
	}

	public String getUsername() {
		return username;
	}

	public String getSurname() {
		return surname;
	}

	public String getHouseNumber() {
		return houseNumber;
	}

	public String getPostcode() {
		return postcode;
	}

	public String getCity() {
		return city;
	}
	
	public void setBalance(double input) {
		this.balance = String.valueOf(input);
	}

	public String getBalance() {
		return balance;
	}

	public String getAccessLevel() {
		return accessLevel;
	}

	//Get user data from the text file and return a HashMap
	public HashMap<Integer, UserAccount> readFile1() {

		HashMap<Integer, UserAccount> file1 = new HashMap<>();

		try {

			File inputFile = new File("UserAccounts.txt");
			Scanner fileScanner = new Scanner(inputFile);

			while(fileScanner.hasNextLine()) {

				String line = fileScanner.nextLine();
				String[] parts = line.split(",");

				for(int i = 0; i < parts.length; i++) {

					parts[i] = parts[i].trim();

				}

				int key = Integer.parseInt(parts[0]);
				UserAccount value = new UserAccount(key, parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]);

				file1.put(key, value);

			}

			fileScanner.close();

		}

		catch(FileNotFoundException e) {

			System.out.println("File not found: " + e.getMessage());	

		}

		return file1;

	}

}