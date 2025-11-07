package uk.ac.lboro.bookshop;

//Imports
import java.awt.Color;
import java.awt.EventQueue;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.text.*;
import javax.swing.RowFilter;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.event.*;



import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.JSeparator;
import javax.swing.JTabbedPane;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import javax.swing.JTable;

/*
 * The CustomerFrame class is a new JFrame that can be used to search for books in the book store,
 * add books to the basket, and purchase the books in the basket. To access the CustomerFrame, click the
 * user2, user3, or user4 buttons in the MainFrame. In the CustomerFrame, you will see a text box.
 * Enter text into this box to search every field of every book. If the input cannot be found in any
 * field of a book, that book will no longer be displayed. Click on a book to be given the option to
 * add that book to the basket. You can navigate to your profile tab to view your user details, or you
 * can navigate to your basket tab to view each of the books that you have added to the basket. Here,
 * you can either press the button to empty your basket, or you can press the button the checkout each
 * book that you have in the basket. If you ever want to logout from your user account, you can press
 * the logout button.
 */

public class CustomerFrame extends JFrame {

	private UserAccount user;

	private JPanel contentPane;
	private JTextField searchInput;
	private JTable booksTable;
	private JTextField balanceText;
	private JTable basketTable;

	/**
	 * Create the frame.
	 */
	public CustomerFrame(UserAccount user) {

		////Store the current user's attributes as variables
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

				if(columnIndex == 7) {

					return Double.class;

				}

				else {

					return String.class;

				}

			}

		};
		DefaultTableModel model2 = new DefaultTableModel(attributes, 0);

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

		//Create a text box and change its value to user.getBalance()
		balanceText = new JTextField();
		balanceText.setText("£" + String.valueOf(user.getBalance()));
		balanceText.setEditable(false);
		balanceText.setBounds(410, 10, 68, 19);
		contentPane.add(balanceText);
		balanceText.setColumns(10);

		//Create a label
		JLabel balanceLabel = new JLabel("Balance:");
		balanceLabel.setBounds(354, 13, 49, 13);
		contentPane.add(balanceLabel);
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

		//Create a label
		JLabel searchLabel = new JLabel("Search Book:");
		searchLabel.setBounds(53, 53, 114, 32);
		searchLabel.setFont(new Font("Footlight MT Light", Font.BOLD, 18));
		homePanel.add(searchLabel);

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
		booksTable.getColumnModel().getColumn(7).setPreferredWidth(90);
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

				//When the user selects a book
				booksTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {

					public void valueChanged(ListSelectionEvent e) {

						int selectedRow = booksTable.getSelectedRow();
						if(selectedRow != -1) {

							Object field1 = booksTable.getValueAt(selectedRow, 0);
							if(field1 != null) {

								boolean alreadyAdded = false;

								for(int i = 0; i < basketTable.getRowCount(); ++i) {

									if(basketTable.getValueAt(i, 0).equals(booksTable.getValueAt(selectedRow, 0))) {

										alreadyAdded = true;
										break;

									}

								}

								//If the current selection is not in the basket, then ask to add it to the basket
								if(alreadyAdded == false) {

									int option = JOptionPane.showConfirmDialog(null, "Would you like to add this item to the basket?", "Item Select",
											JOptionPane.YES_NO_OPTION);

									if(option == JOptionPane.YES_OPTION) {

										DefaultTableModel model2 = (DefaultTableModel) basketTable.getModel();
										Object[] row = new Object[booksTable.getColumnCount()];

										for(int i = 0; i < booksTable.getColumnCount(); ++i) {

											row[i] = booksTable.getValueAt(selectedRow, i);
											if(row[i] == null) {

												row[i] = "";

											}

										}

										model2.addRow(row);

										JOptionPane.showMessageDialog(null,
												"Item has been added to the basket.", "Success", JOptionPane.INFORMATION_MESSAGE);

									}

								}


							}

						}

					}

				});

			}
			
			//Sort the table by stock in ascending order
			//Block abandoned as it causes the search bar to become unresponsive
			/*
			 * TableRowSorter<TableModel> sorter2 = new
			 * TableRowSorter<TableModel>(booksTable.getModel());
			 * booksTable.setRowSorter(sorter2); List<RowSorter.SortKey> sortKeys2 = new
			 * ArrayList<>(); sortKeys2.add(new RowSorter.SortKey(7, SortOrder.ASCENDING));
			 * sorter2.setSortKeys(sortKeys2); sorter2.sort();
			 */
			
		});

		timer.start();

		//Create an input box
		searchInput = new JTextField();
		searchInput.setBounds(165, 53, 354, 32);
		searchInput.setFont(new Font("Footlight MT Light", Font.BOLD, 18));
		homePanel.add(searchInput);
		searchInput.setColumns(10);
		TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>((DefaultTableModel) booksTable.getModel());
		Document doc = searchInput.getDocument();
		//When a change is made to the input box
		doc.addDocumentListener(new DocumentListener() {

			@Override
			public void insertUpdate(DocumentEvent e) {

				filter();

			}

			@Override
			public void removeUpdate(DocumentEvent e) {

				filter();

			}

			@Override
			public void changedUpdate(DocumentEvent e) {

				filter();

			}

			//Filter the table based on the current text box value
			private void filter() {

				String searchText = searchInput.getText();

				if(searchText.isEmpty() == true) {

					sorter.setRowFilter(null);

				}

				else {

					sorter.setRowFilter(RowFilter.regexFilter(searchText));

				}

			}

		});

		booksTable.setRowSorter(sorter);

		//Create the Basket panel
		JPanel basketPanel = new JPanel();
		tabbedPane.addTab("Basket", null, basketPanel, null);
		basketPanel.setLayout(null);

		//Create and format table
		basketTable = new JTable(model2);
		basketTable.setFont(new Font("Footlight MT Light", Font.PLAIN, 18));
		basketTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		basketTable.getColumnModel().getColumn(0).setPreferredWidth(100);
		basketTable.getColumnModel().getColumn(1).setPreferredWidth(100);
		basketTable.getColumnModel().getColumn(2).setPreferredWidth(200);
		basketTable.getColumnModel().getColumn(3).setPreferredWidth(75);
		basketTable.getColumnModel().getColumn(4).setPreferredWidth(160);
		basketTable.getColumnModel().getColumn(5).setPreferredWidth(125);
		basketTable.getColumnModel().getColumn(6).setPreferredWidth(50);
		basketTable.getColumnModel().getColumn(7).setPreferredWidth(75);
		basketTable.getColumnModel().getColumn(8).setPreferredWidth(50);
		basketTable.getColumnModel().getColumn(9).setPreferredWidth(50);
		basketTable.getColumnModel().getColumn(10).setPreferredWidth(75);
		basketTable.getColumnModel().getColumn(11).setPreferredWidth(75);
		JScrollPane basketScroll = new JScrollPane(basketTable);
		basketScroll.setBounds(10, 87, 354, 404);
		basketScroll.getViewport().setBackground(Color.WHITE);
		basketPanel.add(basketScroll);
		model2.setRowCount(0);

		//Create a label
		JLabel basketLabel = new JLabel("Basket:");
		basketLabel.setFont(new Font("Footlight MT Light", Font.BOLD, 18));
		basketLabel.setBounds(10, 45, 114, 32);
		basketPanel.add(basketLabel);

		//Create a button that asks to empty the basket table
		JButton clearButton = new JButton("Clear Basket");
		clearButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int option = JOptionPane.showConfirmDialog(null, "Clear each item from the basket?", "Clear Basket", JOptionPane.YES_NO_OPTION);

				if(option == JOptionPane.YES_OPTION) {

					DefaultTableModel model2 = (DefaultTableModel) basketTable.getModel();
					model2.setRowCount(0);

				}

			}
		});
		clearButton.setForeground(new Color(255, 255, 255));
		clearButton.setBackground(new Color(128, 0, 0));
		clearButton.setBounds(374, 293, 122, 52);
		basketPanel.add(clearButton);

		//Create a button that asks to purchase the items in the basket table
		JButton PurchaseButton = new JButton("Buy Now");
		PurchaseButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				int option = JOptionPane.showConfirmDialog(null, "Purchase each item in the basket?", "Checkout", JOptionPane.YES_NO_OPTION);

				if(option == JOptionPane.YES_OPTION) {

					DefaultTableModel model2 = (DefaultTableModel) basketTable.getModel();
					boolean error = false;
					double price = 0;
					double newBalance = 0;

					//Check each row of the basket to see if any of the items are out of stock
					for(int i = 0; i < model2.getRowCount(); ++i) {

						String barcode = (String) model2.getValueAt(i, 0);
						Book selectedBook = file2.get(barcode);

						if(selectedBook.getStock() <= 0) {

							error = true;
							break;

						}

					}

					if(error == true) {

						JOptionPane.showMessageDialog(null, "An item in the basket is out of stock. Please try again later.", "Out of Stock", JOptionPane.ERROR_MESSAGE);
						model2.setRowCount(0);
						return;

					}

					//Calculate the price of each item in the basket and check if the user can afford that price
					for(int i = 0; i < model2.getRowCount(); ++i) {

						String barcode = (String) model2.getValueAt(i, 0);
						Book selectedBook = file2.get(barcode);

						selectedBook.sellStock();
						int stock = selectedBook.getStock();

						model2.setValueAt(stock, i, 6);

						price += selectedBook.getRetailPrice();
						newBalance = Double.parseDouble(user.getBalance()) - price;

						if(newBalance < 0) {

							JOptionPane.showMessageDialog(null, "Insufficient funds.", "Insufficient funds", JOptionPane.ERROR_MESSAGE);
							model2.setRowCount(0);
							break;

						}

					}

					if(newBalance < 0) {

						return;

					}

					//Purchase each item in the basket, reducing the user's balance by the total price and decrementing the stock of each item in the basket before printing a receipt
					user.setBalance(newBalance);
					balanceText.setText("£" + String.format("%.2f", Double.parseDouble(user.getBalance())));

					JOptionPane.showMessageDialog(null, "Thank you for your purchase!\n£" + price + " paid and your remaining balance is £" + newBalance + ".\nYour delivery address will be door number " + user.getHouseNumber() + ", at " + user.getPostcode() + ", " + user.getCity().toUpperCase() + ".", 
							"Purchase Receipt", JOptionPane.INFORMATION_MESSAGE);

					model2.setRowCount(0);

				}

			}

		});
		PurchaseButton.setBackground(new Color(0, 255, 0));
		PurchaseButton.setBounds(374, 144, 122, 52);
		basketPanel.add(PurchaseButton);

		//Create the profile panel
		JPanel profilePanel = new JPanel();
		tabbedPane.addTab("", null, profilePanel, null);
		tabbedPane.setTitleAt(2,  username);
		tabbedPane.setTitleAt(2,  username);
		profilePanel.setLayout(null);

		//Create a text area
		JTextArea profileText = new JTextArea();
		profileText.setEditable(false);
		profileText.setBackground(new Color(240, 240, 240));
		profileText.setFont(new Font("Monospaced", Font.PLAIN, 18));
		profileText.setBounds(10, 10, 273, 383);
		profilePanel.add(profileText);

		//Set the value of the text area to the user's personal details
		profileText.append("User ID: " + userId + "\n");
		profileText.append("Username: " + username + "\n");
		profileText.append("Surname: " + surname + "\n");
		profileText.append("Address: \n\n" + houseNumber + "\n");
		profileText.append(postcode.toUpperCase() + "\n");
		profileText.append(city.toUpperCase() + "\nUnited Kingdom");

	}
}