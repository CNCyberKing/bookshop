package uk.ac.lboro.bookshop;

//Imports
import java.util.*;
import javax.swing.table.*;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JSeparator;
import javax.swing.JTabbedPane;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JTable;

/*
 * The AdminFrame class is a new JFrame that can be used to add new books to the book store.
 * To access the AdminFrame, click the user1 button in the MainFrame. In the AdminFrame, you
 * will see a text box. Enter an existing book ID (or click on a book in the book list) to
 * increase the stock of that book. Enter a valid book, including each of the attributes,
 * seperated by ", " characters, to add a new book to the book store. You can navigate to
 * your profile tab to view your user details. If you ever want to logout from your user
 * account, you can press the logout button.
 */

public class AdminFrame extends JFrame {

	private UserAccount user;

	private JPanel contentPane;
	private JTextField appendInput;
	private JTable booksTable;

	/**
	 * Create the frame.
	 */
	public AdminFrame(UserAccount user) {

		//Store the current user's attributes as variables
		this.user = user;

		int userId = user.getUserId();
		String surname = user.getSurname();
		String houseNumber = user.getHouseNumber();
		String postcode = user.getPostcode();
		String city = user.getCity();
		String balance = user.getBalance();
		String accessLevel = user.getAccessLevel();

		//Store each book object in a HashMap
		Book book = new Book("", "", "", "", "", "", 0, 0.0);
		HashMap<String, Book> file2 = book.readFile2();

		//Format the table columns
		String [] attributes = {"Barcode", "Type", "Title", "Language", "Genre", "Release Date", "Stock", "Retail Price", "Pages", "Length", "Condition", "Format"};
		DefaultTableModel model = new DefaultTableModel(attributes, 0) {

			private static final long serialVersionUID = 1L;

			@Override
			public Class<?> getColumnClass(int columnIndex) {

				if(columnIndex == 6) {

					return Integer.class;

				}

				else {

					return String.class;

				}

			}

		};

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 621, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		String username = user.getUsername();

		//Create a button that will return the user to the MainFrame
		JButton logoutButton = new JButton("Logout");
		logoutButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				MainFrame mFrame = new MainFrame();
				mFrame.setVisible(true);

				dispose();

			}

		});
		logoutButton.setFont(new Font("Tahoma", Font.PLAIN, 9));
		logoutButton.setBounds(488, 10, 68, 18);
		contentPane.add(logoutButton);

		//Create a tabbed pane
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(10, 10, 587, 528);
		contentPane.add(tabbedPane);

		//Create the Home tab panel
		JPanel homePanel = new JPanel();
		tabbedPane.addTab("Home", null, homePanel, null);
		homePanel.setLayout(null);

		//Create an input box
		appendInput = new JTextField();
		appendInput.setBounds(177, 53, 342, 32);
		appendInput.setFont(new Font("Footlight MT Light", Font.BOLD, 18));
		homePanel.add(appendInput);
		appendInput.setColumns(10);

		appendInput.addKeyListener(new KeyListener() {

			@Override
			public void keyPressed(KeyEvent event) {

				//Wait for the user to press the Enter key
				if(event.getKeyCode() == KeyEvent.VK_ENTER) {

					//Split the user input into 1 or 10 parts if possible
					String input = appendInput.getText();
					String[] inputParts = input.split(",");
					boolean exists = false;

					if(inputParts.length == 10) {

						boolean valid = true;

						String barcode = inputParts[0].trim();
						String type = inputParts[1].trim();
						String title = inputParts[2].trim();
						String language = inputParts[3].trim();
						String genre = inputParts[4].trim();
						String releaseDate = inputParts[5].trim();
						String stock = inputParts[6].trim();
						String retailPrice = inputParts[7].trim();
						String pagesOrLength = inputParts[8].trim();
						String conditionOrFormat = inputParts[9].trim();

						//Validate the input when adding a new book
						if(type.equals("paperback") == false && type.equals("ebook") == false && type.equals("audiobook") == false) {

							valid = false;

						}

						if(title.isEmpty()) {

							valid = false;

						}

						if(language.equals("English") == false && language.equals("French") == false) {

							valid = false;

						}

						if(genre.equals("Politics") == false && genre.equals("Business") == false && genre.equals("Computer Science") == false && genre.equals("Biography") == false) {

							valid = false;

						}

						if(releaseDate.matches("\\d{2}-\\d{2}-\\d{4}") == false) {

							valid = false;

						}

						try {

							int stockInt = Integer.parseInt(stock);
							if(stockInt < 0) {

								valid = false;

							}

						}

						catch(NumberFormatException e) {

							valid = false;

						}

						try {

							double retailPriceDouble = Double.parseDouble(retailPrice);
							if(retailPriceDouble < 0) {

								valid = false;

							}

						}

						catch(NumberFormatException e) {

							valid = false;

						}

						try {

							double pagesOrLengthDouble = Double.parseDouble(pagesOrLength);
							if (pagesOrLengthDouble < 0) {

								valid = false;

							}

						}

						catch(NumberFormatException e) {

							valid = false;

						}

						if(conditionOrFormat.length() < 3 || conditionOrFormat.length() > 4) {

							valid = false;

						}

						if (valid == false) {

							JOptionPane.showMessageDialog(null,
									"Please enter a valid book in the following format:\n'Barcode, Type, Title, Language, Genre, Release Date, Stock, Retail Price, Pages/Length, Condition/Format'.",
									"Error", JOptionPane.ERROR_MESSAGE);

						}

						else {

							boolean duplicate = false;

							for(int i = 0; i < model.getRowCount(); ++i) {

								Object[] row = model.getDataVector().get(i).toArray();

								if(barcode.equals(row[0])) {

									duplicate = true;
									break;

								}

							}

							if(duplicate) {

								JOptionPane.showMessageDialog(null, "This book already exists.", "Error", JOptionPane.ERROR_MESSAGE);

							}

							else {

								//Create a different type of object depending on the type attribute of the user input
								if(type.equals("paperback")) {

									Paperback newBook = new Paperback(barcode, type, title, language, genre, releaseDate, Integer.parseInt(stock), Double.parseDouble(retailPrice), Integer.parseInt(pagesOrLength), conditionOrFormat);
									file2.put(barcode, newBook);
									JOptionPane.showMessageDialog(null,	"Your book has been successfully added to the stock.", "Error", JOptionPane.ERROR_MESSAGE);

								}

								else if(type.equals("ebook")) {

									Ebook newBook = new Ebook(barcode, type, title, language, genre, releaseDate, Integer.parseInt(stock), Double.parseDouble(retailPrice), Integer.parseInt(pagesOrLength), conditionOrFormat);
									file2.put(barcode, newBook);
									JOptionPane.showMessageDialog(null,	"Your book has been successfully added to the stock.", "Error", JOptionPane.ERROR_MESSAGE);

								}

								else if(type.equals("audiobook")) {

									Audiobook newBook = new Audiobook(barcode, type, title, language, genre, releaseDate, Integer.parseInt(stock), Double.parseDouble(retailPrice), Double.parseDouble(pagesOrLength), conditionOrFormat);
									file2.put(barcode, newBook);
									JOptionPane.showMessageDialog(null,	"Your book has been successfully added to the stock.", "Error", JOptionPane.ERROR_MESSAGE);

								}

							}

						}

					}

					else if(inputParts.length == 1) {

						for(int i = 0; i < model.getRowCount(); ++i) {

							Object[] row = model.getDataVector().get(i).toArray();
							boolean match = false;

							String value = inputParts[0].trim();
							String element;

							//Validate the user input against each row of the table
							if(row[0] == null) {

								element = "";

							}

							else {

								element = row[0].toString().trim();

							}

							if(value.length() >= 9 && value.charAt(8) == ',') {

								if (value.substring(0, 8).equals(element)) {

									match = true;

								}

							}

							else {

								if(value.equals(element)) {

									match = true;

								}

							}

							if(match == true) {

								exists = true;

								if(input.length() >= 9 && input.charAt(8) == ',') {

									JOptionPane.showMessageDialog(null,
											"Please enter a valid book in the following format:\n'Barcode, Type, Title, Language, Genre, Release Date, Stock, Retail Price, Pages/Length, Condition/Format'.",
											"Error", JOptionPane.ERROR_MESSAGE);

								}

								else {

									String barcode = (String) row[0];
									Book selectedBook = file2.get(barcode);

									int option = JOptionPane.showConfirmDialog(null, "Would you like to increase your stock?", "Stock Update",
											JOptionPane.YES_NO_OPTION);

									if(option == JOptionPane.YES_OPTION) {

										//Increment the stock of the selected book ID
										selectedBook.buyStock();
										int stock = selectedBook.getStock();

										model.setValueAt(stock, i, 6);

									}

								}

								break;

							}

						}

					}

					else {

						JOptionPane.showMessageDialog(null,
								"Please enter a valid book in the following format:\n'Barcode, Type, Title, Language, Genre, Release Date, Stock, Retail Price, Pages/Length, Condition/Format'.",
								"Error", JOptionPane.ERROR_MESSAGE);

					}

					if(exists == false && inputParts.length == 1) {

						JOptionPane.showMessageDialog(null, "Book ID does not exist.", "Error", JOptionPane.ERROR_MESSAGE);

					}

					appendInput.setText("");

				}

			}

			@Override
			public void keyReleased(KeyEvent keyEvent) {}

			@Override
			public void keyTyped(KeyEvent keyEvent) {}

		});

		//Create a label
		JLabel appendLabel = new JLabel("Register Book:");
		appendLabel.setBounds(53, 53, 114, 32);
		appendLabel.setFont(new Font("Footlight MT Light", Font.BOLD, 18));
		homePanel.add(appendLabel);

		//Create and format a table
		booksTable = new JTable(model);
		booksTable.setFont(new Font("Footlight MT Light", Font.PLAIN, 18));
		booksTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		booksTable.getColumnModel().getColumn(0).setPreferredWidth(100);
		booksTable.getColumnModel().getColumn(1).setPreferredWidth(100);
		booksTable.getColumnModel().getColumn(2).setPreferredWidth(200);
		booksTable.getColumnModel().getColumn(3).setPreferredWidth(75);
		booksTable.getColumnModel().getColumn(4).setPreferredWidth(160);
		booksTable.getColumnModel().getColumn(5).setPreferredWidth(125);
		booksTable.getColumnModel().getColumn(6).setPreferredWidth(50);
		booksTable.getColumnModel().getColumn(7).setPreferredWidth(75);
		booksTable.getColumnModel().getColumn(8).setPreferredWidth(50);
		booksTable.getColumnModel().getColumn(9).setPreferredWidth(50);
		booksTable.getColumnModel().getColumn(10).setPreferredWidth(75);
		booksTable.getColumnModel().getColumn(11).setPreferredWidth(75);
		JScrollPane booksScroll = new JScrollPane(booksTable);
		booksScroll.setBounds(53, 95, 466, 396);
		booksScroll.getViewport().setBackground(Color.WHITE);
		homePanel.add(booksScroll);
		//Update the table with up-to-date values once per second
		Timer timer = new Timer(1000, t -> {

			//Empty the table before updating it
			model.setRowCount(0);

			for(Book b : file2.values()) {

				//Populate the table with books from file2, using methods depending on the type of the book
				Object [] row = new Object [] {b.getBarcode(), b.getType(), b.getTitle(), b.getLanguage(), b.getGenre(), b.getReleaseDate(), b.getStock(), b.getRetailPrice(), null, null, null, null};
				if(b instanceof Paperback) {

					Paperback p = (Paperback) b;
					row [8] = p.getPages();
					row [10] = p.getCondition();

				}

				else if(b instanceof Ebook) {

					Ebook e = (Ebook) b;
					row [8] = e.getPages();
					row [11] = e.getFormat();

				}

				else if(b instanceof Audiobook) {

					Audiobook a = (Audiobook) b;
					row [9] = a.getLength();
					row [11] = a.getFormat();

				}

				model.addRow(row);

			}

			//Sort the table by stock in ascending order
			TableRowSorter<TableModel> sorter = new TableRowSorter<TableModel>(booksTable.getModel());
			booksTable.setRowSorter(sorter);
			List<RowSorter.SortKey> sortKeys = new ArrayList<>();
			sortKeys.add(new RowSorter.SortKey(6, SortOrder.ASCENDING));
			sorter.setSortKeys(sortKeys);
			sorter.sort();

		});

		timer.start();

		//When the user selects a book
		booksTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {

			public void valueChanged(ListSelectionEvent e) {

				int selectedRow = booksTable.getSelectedRow();
				if(selectedRow != -1) {

					Object field1 = booksTable.getValueAt(selectedRow, 0);
					if(field1 != null) {

						//Set the value of the text box to the barcode of the selected book
						appendInput.setText(field1.toString());
						appendInput.requestFocusInWindow();

					}

				}

			}

		});

		//Create the Profile tab panel
		JPanel profilePanel = new JPanel();
		tabbedPane.addTab("", null, profilePanel, null);
		profilePanel.setLayout(null);

		//Create a text area
		JTextArea profileText = new JTextArea();
		profileText.setEditable(false);
		profileText.setBackground(new Color(240, 240, 240));
		profileText.setFont(new Font("Monospaced", Font.PLAIN, 18));
		profileText.setBounds(10, 10, 273, 383);
		profilePanel.add(profileText);
		tabbedPane.setTitleAt(1,  username);

		//Set the value of the text area to the user's personal details
		profileText.append("User ID: " + userId + "\n");
		profileText.append("Username: " + username + "\n");
		profileText.append("Surname: " + surname + "\n");
		profileText.append("Address: \n\n" + houseNumber + "\n");
		profileText.append(postcode.toUpperCase() + "\n");
		profileText.append(city.toUpperCase() + "\nUnited Kingdom");

	}

}