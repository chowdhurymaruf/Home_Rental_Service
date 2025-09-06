package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.Home;
import EntityList.HomeList;
import Files.FileIO;

public class HomeInventoryPage extends JFrame implements ActionListener {
    Font titleFont = new Font("cambria", Font.BOLD, 30);
    Font font15 = new Font("cambria", Font.BOLD, 15);
    Font font20 = new Font("cambria", Font.BOLD, 20);

    JTextField searchTextField, deleteTextField;
    JTextArea display;

    JButton searchButton, deleteButton, clearButton, showAllButton, openDetailsButton;
    HomeList homeList = new HomeList(100);

    

    public HomeInventoryPage() {
        super("Home Rental Service GUI");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(940, 650);
        this.setLocation(150, 0);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(218, 232, 252));

        // Load Data From File
        FileIO.loadHomesFromFile(homeList);

        // Image Example
        JLabel homeImage = new JLabel(new ImageIcon("./images/homes.png"));
        homeImage.setBounds(10, 20, 200, 50);
        this.add(homeImage);

        this.setIconImage(new ImageIcon("./images/logo.jpg").getImage());

        // Title
        JLabel title = new JLabel("Home Rental Service");
        title.setBounds(280, 10, 500, 50);
        title.setFont(titleFont);
        this.add(title);

        // SubTitle
        JLabel subTitle = new JLabel("HOME INFORMATION");
        subTitle.setBounds(300, 60, 320, 50); // X, Y, W, H
        subTitle.setFont(new Font("Cambria", Font.BOLD, 25));
        this.add(subTitle);

        //---------------------- LEFT SIDE COMPONENTS ------------------------------
        // Open Details Page Button

        openDetailsButton = new JButton("Add/Update Home");
        openDetailsButton.setBounds(20, 110, 200, 30);
        openDetailsButton.setBackground(Color.GREEN);
        openDetailsButton.setFont(font15);
        openDetailsButton.addActionListener(this);
        this.add(openDetailsButton);

        //---------------------- RIGHT SIDE COMPONENTS ------------------------------
        int top = 100;
        int gap = 40;

        // Home Search Entry
        JLabel searchLabel = new JLabel("Search By Home ID");
        searchLabel.setBounds(700, top, 200, 30); // X, Y, W, H
        searchLabel.setFont(font15);
        this.add(searchLabel);

        searchTextField = new JTextField();
        searchTextField.setBounds(700, top += gap, 200, 30); // X, Y, W, H
        searchTextField.setFont(font15);
        this.add(searchTextField);

        searchButton = new JButton("SEARCH");
        searchButton.setBounds(700, top += gap, 200, 30); // X, Y, W, H
        searchButton.setBackground(Color.YELLOW);
        searchButton.setFont(font15);
        searchButton.addActionListener(this);
        this.add(searchButton);

        // Home Delete Entry
        JLabel deleteLabel = new JLabel("Delete By Home ID");
        deleteLabel.setBounds(700, top += gap, 200, 30); // X, Y, W, H
        deleteLabel.setFont(font15);
        this.add(deleteLabel);

        deleteTextField = new JTextField();
        deleteTextField.setBounds(700, top += gap, 200, 30); // X, Y, W, H
        deleteTextField.setFont(font15);
        this.add(deleteTextField);

        deleteButton = new JButton("DELETE");
        deleteButton.setBounds(700, top += gap, 200, 30); // X, Y, W, H
        deleteButton.setBackground(Color.RED);
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setFont(font15);
        deleteButton.addActionListener(this);
        this.add(deleteButton);

        // Show All Button
        showAllButton = new JButton("SHOW ALL");
        showAllButton.setBounds(700, 500, 200, 30); // X, Y, W, H
        showAllButton.setBackground(Color.PINK);
        showAllButton.setForeground(Color.WHITE);
        showAllButton.setFont(font15);
        showAllButton.addActionListener(this);
        this.add(showAllButton);

        // Clear Screen Button
        clearButton = new JButton("CLEAR SCREEN");
        clearButton.setBounds(700, 550, 200, 30); // X, Y, W, H
        clearButton.setBackground(Color.DARK_GRAY);
        clearButton.setForeground(Color.WHITE);
        clearButton.setFont(font15);
        clearButton.addActionListener(this);
        this.add(clearButton);

        // Data Display Area
        display = new JTextArea();
        display.setFont(font20);
        JScrollPane jsp = new JScrollPane(display);
        jsp.setBounds(250, 100, 400, 500);
        this.add(jsp);

        reloadData();

        // Display the frame
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == openDetailsButton) {
            // Open HomeDetailsPage
            new HomeDetailsPage(homeList);
        } else if (e.getSource() == deleteButton) {
            System.out.println("DELETE CLICKED");
            Home h = homeList.getById(deleteTextField.getText());
            if (h != null) {
                homeList.removeById(deleteTextField.getText());
                reloadData();
            } else {
                JOptionPane.showMessageDialog(this, "No Homes Found");
            }
        } else if (e.getSource() == searchButton) {
            System.out.println("SEARCH CLICKED");
            Home h = homeList.getById(searchTextField.getText());
            if (h != null) {
                display.setText(h.toString());
            } else {
                JOptionPane.showMessageDialog(this, "No Homes Found");
            }
        } else if (e.getSource() == showAllButton) {
            System.out.println("SHOW ALL CLICKED");
            reloadData();
        } else if (e.getSource() == clearButton) {
            System.out.println("CLEAR CLICKED");
            display.setText("");
        }
    }

    public void reloadData() {
        display.setText(homeList.getAllHomeAsString());
    }
}
