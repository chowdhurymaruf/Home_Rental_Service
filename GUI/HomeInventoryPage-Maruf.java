package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Entity.Home;
import EntityList.*;
import Files.FileIO;

public class HomeInventoryPage extends JFrame implements ActionListener{
	Font titleFont = new Font("cambria", Font.BOLD, 30);
	Font font15 = new Font ("cambria", Font.BOLD,15);
	Font font20 = new Font ("cambria", Font.BOLD,20);
	
	JTextField idTextField, addressTextField, typeTextField, sqftAreaTextField, bedroomsTextField, bathroomsTextField, rentTextField, serviceChargeTextField, availableUnitsTextField;
	JTextField searchTextField,deleteTextField;
	JTextArea display;
	
	JButton addButton, updateButton, searchButton, deleteButton, clearButton, showAllButton;
	
	HomeList homeList = new HomeList(100);
	
	public HomeInventoryPage(){
		super("Home Rental Service GUI");
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(940,650);
		this.setLocation(150,0);
		this.setLayout (null);
		
		//===========Load Data From File=================

		FileIO.loadHomeFromFile(homeList);
		
		//Title
		JLabel title = new JLabel("Home Rental Service");
		title.setBounds(230,10,500,50);
		title.setFont(titleFont);
		//SubTitle
		JLabel subTitle = new JLabel("HOME INFORMATIONS");
		subTitle.setBounds(300,60,320,50);
		subTitle.setBounds(300,60,320,50); //X,Y,W,H
		subTitle.setFont(new Font("Cambria",Font.BOLD,25));
		
		//////////////////////////////////////////////////////////////////////////////
		//---------------------- LEFT SIDE COMPONENTS ------------------------------//
		//////////////////////////////////////////////////////////////////////////////
		
		//============Book Entry Form ===========
		int top = 100;
		int gap = 40;
		//Home ID Entry //
		JLabel idLabel = new JLabel("Home ID");
		idLabel.setBounds(20,top,200,30); //X,Y,W,H
		idLabel.setFont(font15);
		
		idTextField = new JTextField();
		idTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		idTextField.setFont(font15);
		
		//Address//
		JLabel addressLabel = new JLabel("Address");
		addressLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		addressLabel.setFont(font15);
		
		addressTextField = new JTextField();
		addressTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		addressTextField.setFont(font15);
		
		//Type//
		JLabel typeLabel = new JLabel("Home Type");
		typeLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		typeLabel.setFont(font15);
		
		typeTextField = new JTextField();
		typeTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		typeTextField.setFont(font15);
		
		//Sqft area
		JLabel sqftAreaLabel = new JLabel("Total Area");
		sqftAreaLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		sqftAreaLabel.setFont(font15);
		
		sqftAreaTextField = new JTextField();
		sqftAreaTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		sqftAreaTextField.setFont(font15);
		
		//bedrooms
		JLabel bedroomsLabel = new JLabel("Bedrooms");
		bedroomsLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		bedroomsLabel.setFont(font15);
		
		bedroomsTextField = new JTextField();
		bedroomsTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		bedroomsTextField.setFont(font15);

		//bathrooms
		JLabel bathroomsLabel = new JLabel("Bathrooms");
		bathroomsLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		bathroomsLabel.setFont(font15);
		
		bathroomsTextField = new JTextField();
		bathroomsTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		bathroomsTextField.setFont(font15);

		//Rent
		JLabel rentLabel = new JLabel("Rent");
		rentLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		rentLabel.setFont(font15);
		
		rentTextField = new JTextField();
		rentTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		rentTextField.setFont(font15);

		//Service charge
		JLabel serviceChargeLabel = new JLabel("Service Charge");
		serviceChargeLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		serviceChargeLabel.setFont(font15);
		
		serviceChargeTextField = new JTextField();
		serviceChargeTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		serviceChargeTextField.setFont(font15);

		// Contact Number
		JLabel contactNumberLabel = new JLabel("Contact Number");
		contactNumberLabel.setBounds(20, top += gap, 200, 30);
        contactNumberLabel.setFont(font15);

        contactNumberTextField = new JTextField();
        contactNumberTextField.setBounds(20, top += gap, 200, 30);
        contactNumberTextField.setFont(font15);


		//available units
		JLabel availableUnitsLabel = new JLabel("Available Units");
		availableUnitsLabel.setBounds(20,top+=gap,200,30); //X,Y,W,H
		typeLabel.setFont(font15);
		
		availableUnitsTextField = new JTextField();
		availableUnitsTextField.setBounds(20,top+=gap,200,30); //X,Y,W,H
		availableUnitsTextField.setFont(font15);

		//============Home Entry  Buttons===========
		addButton = new JButton("ADD");
		addButton.setBounds(20,top+=gap+20,200,30); //X,Y,W,H
		addButton.setBackground(Color.GREEN);
		addButton.setFont(font15);
		addButton.addActionListener(this);
		
		
		updateButton = new JButton("UPDATE");
		updateButton.setBounds(20,top+=gap,200,30); //X,Y,W,H
		updateButton.setBackground(Color.BLUE);
		updateButton.setForeground(Color.WHITE);
		updateButton.setFont(font15);
		updateButton.addActionListener(this);
		
		//============RIGHT SIDE COMPONENTS=========
		top = 100;
		gap = 40;
		//============Home Search Entry  ===========
		JLabel searchLabel = new JLabel("Search By Home ID");
		searchLabel.setBounds(700,top,200,30); //X,Y,W,H
		searchLabel.setFont(font15);
		
		searchTextField = new JTextField();
		searchTextField.setBounds(700,top+=gap,200,30); //X,Y,W,H
		searchTextField.setFont(font15);
		
		searchButton = new JButton("SEARCH");
		searchButton.setBounds(700,top+=gap,200,30); //X,Y,W,H
		searchButton.setBackground(Color.YELLOW);
		searchButton.setFont(font15);
		searchButton.addActionListener(this);

		//============Home Delete Entry  ===========
		JLabel deleteLabel = new JLabel("Delete By Home ID");
		deleteLabel.setBounds(700,top+=gap,200,30); //X,Y,W,H
		deleteLabel.setFont(font15);
		
		deleteTextField = new JTextField();
		deleteTextField.setBounds(700,top+=gap,200,30); //X,Y,W,H
		deleteTextField.setFont(font15);
		
		deleteButton = new JButton("DELETE");
		deleteButton.setBounds(700,top+=gap,200,30); //X,Y,W,H
		deleteButton.setBackground(Color.RED);
		deleteButton.setForeground(Color.WHITE);
		deleteButton.setFont(font15);
		deleteButton.addActionListener(this);
		
		///////////////// Show All Room information ///////////////
		
		showAllButton = new JButton("SHOW ALL");
		showAllButton.setBounds(700,500,200,30); //X,Y,W,H
		showAllButton.setBackground(Color.PINK);
		showAllButton.setForeground(Color.WHITE);
		showAllButton.setFont(font15);
		showAllButton.addActionListener(this);
		
		///////////////// Clear Screen ///////////////
		
		clearButton = new JButton("CLEAR SCREEN");
		clearButton.setBounds(700,550,200,30); //X,Y,W,H
		clearButton.setBackground(Color.DARK_GRAY);
		clearButton.setForeground(Color.WHITE);
		clearButton.setFont(font15);
		clearButton.addActionListener(this);
		
		//Data Display Area 250,100,400,500
		display = new JTextArea();
		display.setFont(font20);
		
		JScrollPane jsp = new JScrollPane(display);
		jsp.setBounds(250,100,400,500);
		this.add(jsp);
		reloadData();

		//================= ADD ALL THE COMPONENTS TO CONTAINER ======================//
		this.add(title);
		this.add(subTitle);
		this.add(idLabel);
		this.add(idTextField);
		this.add(addressLabel);
		this.add(addressTextField);
		this.add(typeLabel);
		this.add(typeTextField);
		this.add(sqftAreaLabel);
		this.add(sqftAreaTextField);
		this.add(bedroomsLabel);
		this.add(bedroomsTextField);
		this.add(bathroomsLabel);
		this.add(bathroomsTextField);
		this.add(rentLabel);
		this.add(rentTextField);
		this.add(serviceChargeLabel);
		this.add(serviceChargeTextField);
		this.add(contactNumberLabel);
		this.add(contactNumberTextField);
		this.add(availableUnitsLabel);
		this.add(availableUnitsTextField);
		this.add(addButton);
		this.add(updateButton);
		this.add(searchLabel);
		this.add(searchTextField);
		this.add(searchButton);
		this.add(deleteLabel);
		this.add(deleteTextField);
		this.add(deleteButton);
		this.add(clearButton);
		this.add(showAllButton);

		//================= DISPLAY THE FRAME ======================//
		this.setVisible(true);
	}

	public void actionPerformed(ActionEvent e){
		if(addButton == e.getSource()){
			System.out.println("ADD CLICKED");			
			Home h = homeList.getById(idTextField.getText());
			if(b==null){
				if(idTextField.getText().isEmpty() &&
				!addressTextField.getText().isEmpty() &&
				!typeTextField.getText().isEmpty() &&
				!sqftAreaTextField.getText().isEmpty() &&
				!bedroomsTextField.getText().isEmpty() &&
				!bathroomsTextField.getText().isEmpty() &&
				!rentTextField.getText().isEmpty() &&
				!serviceChargeTextField.getText().isEmpty() &&
				!contactNumberTextField.getText().isEmpty() &&
				!availableUnitsTextField.getText().isEmpty() ) {
					Home temph = new Home(
						idTextField.getText(),
						addressTextField.getText(),
						typeTextField.getText(),
						Integer.parseInt(sqftAreaTextField.getText()), // Convert to int
						Integer.parseInt(bedroomsTextField.getText()), // Convert to int
						Integer.parseInt(bathroomsTextField.getText()), // Convert to int
						Double.parseDouble(rentTextField.getText()),    // Convert to double
						Integer.parseInt(serviceChargeTextField.getText()), // Convert to int
						contactNumberTextField.getText(), // String
						Integer.parseInt(availableUnitsTextField.getText()) // Convert to int
					);
					homeList.insert(temph);
					FileIO.writeHomeInFile(temph);
					reloadData();

				}
				else{
					JOptionPane.showMessageDialog(this, "Provide All Information");
				}
			}
			else{
				JOptionPane.showMessageDialog(this,"Book Id Already Used");
			}
		
		}
		else if(updateButton == e.getSource()){
			System.out.println("UPDATE CLICKED");
			Home h = homeList.getById(idTextField.getText());
			if(h!=null){
				if (!addressTextField.getText().isEmpty()) {
					h.setAddress(addressTextField.getText());
				}
				if (!typeTextField.getText().isEmpty()) {
					h.setHomeType(typeTextField.getText());
				}
				if (!sqftAreaTextField.getText().isEmpty()) {
					h.setSqftArea(Integer.parseInt(sqftAreaTextField.getText())); // Convert to int
				}
				if (!bedroomsTextField.getText().isEmpty()) {
					h.setBedrooms(Integer.parseInt(bedroomsTextField.getText())); // Convert to int
				}
				if (!bathroomsTextField.getText().isEmpty()) {
					h.setBathrooms(Integer.parseInt(bathroomsTextField.getText())); // Convert to int
				}
				if (!rentTextField.getText().isEmpty()) {
					h.setRent(Double.parseDouble(rentTextField.getText())); // Convert to double
				}
				if (!serviceChargeTextField.getText().isEmpty()) {
					h.setServiceCharge(Integer.parseInt(serviceChargeTextField.getText())); // Convert to int
				}
				if(!contactNumberTextField.getText().isEmpty()) {
					h.setContactNumber(contactNumberTextField.getText());
				}
				if (!availableUnitsTextField.getText().isEmpty()) {
					h.setAvailableUnits(Integer.parseInt(availableUnitsTextField.getText())); // Convert to int
				}
				
				reloadData();
				JOptionPane.showMessageDialog(this,"Homes Updated");
			}
			else{
				JOptionPane.showMessageDialog(this,"No Homes Found");
			}
		}
		else if(deleteButton == e.getSource()){
			System.out.println("DELETE CLICKED");
			Home b = homeList.getById(deleteTextField.getText());
			if(b!=null){
				homeList.removeById(deleteTextField.getText());
				reloadData();
			}
			else{
				JOptionPane.showMessageDialog(this,"No Homes Found");
			}
		}
		else if(showAllButton == e.getSource()){
			System.out.println("SHOW ALL CLICKED");
			reloadData();
		}
		else if(clearButton == e.getSource()){
			System.out.println("CLEAR CLICKED");
		}
	}
	public void reloadData(){
		display.setText(homeList.getAllHomeAsString());
	}
}
