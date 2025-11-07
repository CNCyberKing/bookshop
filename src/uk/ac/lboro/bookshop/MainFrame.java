package uk.ac.lboro.bookshop;

//Imports
import java.util.HashMap;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/*
 * The MainFrame class is the Main Method of the application. This class will create a JFrame that will open
 * when the user runs the program. The user can then click on one of four buttons to sign in to their account.
 */

public class MainFrame extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {

		EventQueue.invokeLater(new Runnable() {

			public void run() {

				try {

					MainFrame frame = new MainFrame();
					frame.setVisible(true);

				} 

				catch (Exception e) {

					e.printStackTrace();

				}

			}

		});

	}

	/**
	 * Create the frame.
	 */
	public MainFrame() {

		//Declare the UserAccount objects
		UserAccount user1;
		UserAccount user2;
		UserAccount user3;
		UserAccount user4;

		//Assign attributes to the UserAccount objects
		UserAccount userAccount = new UserAccount(0, "", "", "", "", "", "", "");
		HashMap<Integer, UserAccount> file1 = userAccount.readFile1();

		user1 = file1.get(101);
		user2 = file1.get(102);
		user3 = file1.get(103);
		user4 = file1.get(104);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 619, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		//Create a label
		JLabel mainLabel = new JLabel("Select your user account");
		mainLabel.setFont(new Font("Footlight MT Light", Font.BOLD | Font.ITALIC, 24));
		mainLabel.setBounds(182, 142, 271, 47);
		contentPane.add(mainLabel);

		//Create a button that will open a new JFrame depending on the user's Access Level
		JButton user1Button = new JButton("");
		user1Button.addActionListener(new ActionListener() {			
			public void actionPerformed(ActionEvent e) {

				if(user1.getAccessLevel().equals("customer")) {

					CustomerFrame cFrame = new CustomerFrame(user1);
					cFrame.setVisible(true);

					dispose();

				}

				else if(user1.getAccessLevel().equals("admin")) {

					AdminFrame aFrame = new AdminFrame(user1);
					aFrame.setVisible(true);

					dispose();

				}

				else {

					JOptionPane.showMessageDialog(null,  "User Account Corrupted. Please Contact IT Maintenance For Assistance.");

				}

			}

		});
		user1Button.setBounds(123, 221, 85, 70);
		contentPane.add(user1Button);

		//Create a label and change its value to user1.getUsername()
		JLabel user1Label = new JLabel("");
		user1Label.setBounds(144, 301, 64, 21);
		contentPane.add(user1Label);

		String username = user1.getUsername();
		user1Label.setText(username);

		//Create a button that will open a new JFrame depending on the user's Access Level
		JButton user2Button = new JButton("");
		user2Button.addActionListener(new ActionListener() {			
			public void actionPerformed(ActionEvent e) {

				if(user2.getAccessLevel().equals("customer")) {

					CustomerFrame cFrame = new CustomerFrame(user2);
					cFrame.setVisible(true);

					dispose();

				}

				else if(user2.getAccessLevel().equals("admin")) {

					AdminFrame aFrame = new AdminFrame(user2);
					aFrame.setVisible(true);

					dispose();

				}

				else {

					JOptionPane.showMessageDialog(null,  "User Account Corrupted. Please Contact IT Maintenance For Assistance.");

				}

			}

		});
		user2Button.setBounds(218, 221, 85, 70);
		contentPane.add(user2Button);

		//Create a label and change its value to user2.getUsername()
		JLabel user2Label = new JLabel("<dynamic>");
		user2Label.setBounds(239, 301, 64, 21);
		contentPane.add(user2Label);

		username = user2.getUsername();
		user2Label.setText(username);

		//Create a button that will open a new JFrame depending on the user's Access Level
		JButton user3Button = new JButton("");
		user3Button.addActionListener(new ActionListener() {			
			public void actionPerformed(ActionEvent e) {

				if(user3.getAccessLevel().equals("customer")) {

					CustomerFrame cFrame = new CustomerFrame(user3);
					cFrame.setVisible(true);

					dispose();

				}

				else if(user3.getAccessLevel().equals("admin")) {

					AdminFrame aFrame = new AdminFrame(user3);
					aFrame.setVisible(true);

					dispose();

				}

				else {

					JOptionPane.showMessageDialog(null,  "User Account Corrupted. Please Contact IT Maintenance For Assistance.");

				}

			}

		});
		user3Button.setBounds(313, 221, 85, 70);
		contentPane.add(user3Button);

		//Create a label and change its value to user3.getUsername()
		JLabel user3Label = new JLabel("<dynamic>");
		user3Label.setBounds(334, 301, 64, 21);
		contentPane.add(user3Label);

		username = user3.getUsername();
		user3Label.setText(username);

		//Create a button that will open a new JFrame depending on the user's Access Level
		JButton user4Button = new JButton("");
		user4Button.addActionListener(new ActionListener() {			
			public void actionPerformed(ActionEvent e) {

				if(user4.getAccessLevel().equals("customer")) {

					CustomerFrame cFrame = new CustomerFrame(user4);
					cFrame.setVisible(true);

					dispose();

				}

				else if(user4.getAccessLevel().equals("admin")) {

					AdminFrame aFrame = new AdminFrame(user4);
					aFrame.setVisible(true);

					dispose();

				}

				else {

					JOptionPane.showMessageDialog(null,  "User Account Corrupted. Please Contact IT Maintenance For Assistance.");

				}

			}

		});
		user4Button.setBounds(408, 221, 85, 70);
		contentPane.add(user4Button);

		//Create a label and change its value to user4.getUsername()
		JLabel user4Label = new JLabel("<dynamic>");
		user4Label.setBounds(429, 301, 64, 21);
		contentPane.add(user4Label);

		username = user4.getUsername();
		user4Label.setText(username);

	}

}