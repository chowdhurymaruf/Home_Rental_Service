package GUI;

import javax.swing.*;
import Entity.Home;
import EntityList.HomeList;
import Files.FileIO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomeDetailsPage extends JFrame implements ActionListener {
    Font font15 = new Font("Cambria", Font.BOLD, 15);
    
    JTextField idTextField, addressTextField, typeTextField, sqftAreaTextField, bedroomsTextField, bathroomsTextField, rentTextField, serviceChargeTextField, contactNumberTextField, availableUnitsTextField;
    JButton addButton, updateButton;
    HomeList homeList;
    
    public HomeDetailsPage(HomeList homeList) {
        super("Home Details");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setSize(400, 500);
        this.setLayout(null);
        this.getContentPane().setBackground(new Color(218,232,252));

           // Load Data From File
        //FileIO.loadHomesFromFile(homeList);
		this.homeList = homeList;
        
        int top = 20;
        int gap = 30;
        
        // Home ID
        JLabel idLabel = new JLabel("Home ID:");
        idLabel.setBounds(20, top, 150, 25);
        idLabel.setFont(font15);
        this.add(idLabel);

        idTextField = new JTextField();
        idTextField.setBounds(180, top, 180, 25);
        this.add(idTextField);
        
        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(20, top += gap, 150, 25);
        addressLabel.setFont(font15);
        this.add(addressLabel);

        addressTextField = new JTextField();
        addressTextField.setBounds(180, top, 180, 25);
        this.add(addressTextField);
        
        // Home Type
        JLabel typeLabel = new JLabel("Home Type:");
        typeLabel.setBounds(20, top += gap, 150, 25);
        typeLabel.setFont(font15);
        this.add(typeLabel);

        typeTextField = new JTextField();
        typeTextField.setBounds(180, top, 180, 25);
        this.add(typeTextField);
        
        // Total Area (sqft)
        JLabel sqftAreaLabel = new JLabel("Total Area *(Sqft):");
        sqftAreaLabel.setBounds(20, top += gap, 150, 25);
        sqftAreaLabel.setFont(font15);
        this.add(sqftAreaLabel);

        sqftAreaTextField = new JTextField();
        sqftAreaTextField.setBounds(180, top, 180, 25);
        this.add(sqftAreaTextField);
        
        // Bedrooms
        JLabel bedroomsLabel = new JLabel("Bedrooms:");
        bedroomsLabel.setBounds(20, top += gap, 150, 25);
        bedroomsLabel.setFont(font15);
        this.add(bedroomsLabel);

        bedroomsTextField = new JTextField();
        bedroomsTextField.setBounds(180, top, 180, 25);
        this.add(bedroomsTextField);
        
        // Bathrooms
        JLabel bathroomsLabel = new JLabel("Bathrooms:");
        bathroomsLabel.setBounds(20, top += gap, 150, 25);
        bathroomsLabel.setFont(font15);
        this.add(bathroomsLabel);

        bathroomsTextField = new JTextField();
        bathroomsTextField.setBounds(180, top, 180, 25);
        this.add(bathroomsTextField);
        
        // Rent
        JLabel rentLabel = new JLabel("Rent:");
        rentLabel.setBounds(20, top += gap, 150, 25);
        rentLabel.setFont(font15);
        this.add(rentLabel);

        rentTextField = new JTextField();
        rentTextField.setBounds(180, top, 180, 25);
        this.add(rentTextField);
        
        // Service Charge
        JLabel serviceChargeLabel = new JLabel("Service Charge:");
        serviceChargeLabel.setBounds(20, top += gap, 150, 25);
        serviceChargeLabel.setFont(font15);
        this.add(serviceChargeLabel);

        serviceChargeTextField = new JTextField();
        serviceChargeTextField.setBounds(180, top, 180, 25);
        this.add(serviceChargeTextField);
        
        // Contact Number
        JLabel contactNumberLabel = new JLabel("Contact Number:");
        contactNumberLabel.setBounds(20, top += gap, 150, 25);
        contactNumberLabel.setFont(font15);
        this.add(contactNumberLabel);

        contactNumberTextField = new JTextField();
        contactNumberTextField.setBounds(180, top, 180, 25);
        this.add(contactNumberTextField);

        // Available Units
        JLabel availableUnitsLabel = new JLabel("Available Units:");
        availableUnitsLabel.setBounds(20, top += gap, 150, 25);
        availableUnitsLabel.setFont(font15);
        this.add(availableUnitsLabel);

        availableUnitsTextField = new JTextField();
        availableUnitsTextField.setBounds(180, top, 180, 25);
        this.add(availableUnitsTextField);

        // Add Button
        addButton = new JButton("ADD");
        addButton.setBounds(20, top += gap + 40, 200, 30);
        addButton.setBackground(Color.GREEN);
        addButton.addActionListener(this);
        this.add(addButton);

        // Update Button
        updateButton = new JButton("UPDATE");
        updateButton.setBounds(20, top += gap, 200, 30);
        updateButton.setBackground(Color.BLUE);
        updateButton.setForeground(Color.WHITE);
        updateButton.addActionListener(this);
        this.add(updateButton);

        this.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            System.out.println("ADD Home clicked");

            Home h = homeList.getById(idTextField.getText());
            if (h == null) {
                if (!idTextField.getText().isEmpty() && !addressTextField.getText().isEmpty() &&
                    !typeTextField.getText().isEmpty() && !sqftAreaTextField.getText().isEmpty() &&
                    !bedroomsTextField.getText().isEmpty() && !bathroomsTextField.getText().isEmpty() &&
                    !rentTextField.getText().isEmpty() && !serviceChargeTextField.getText().isEmpty() &&
                    !contactNumberTextField.getText().isEmpty() && !availableUnitsTextField.getText().isEmpty()) {

                    Home newHome = new Home(
                        idTextField.getText(),
                        addressTextField.getText(),
                        typeTextField.getText(),
                        Integer.parseInt(sqftAreaTextField.getText()), 
                        Integer.parseInt(bedroomsTextField.getText()), 
                        Integer.parseInt(bathroomsTextField.getText()), 
                        Double.parseDouble(rentTextField.getText()), 
                        Integer.parseInt(serviceChargeTextField.getText()), 
                        contactNumberTextField.getText(), 
                        Integer.parseInt(availableUnitsTextField.getText())
                    );
                    homeList.insert(newHome);
                    FileIO.writeHomeInFile(newHome);
                    reloadData();
                } else {
                    JOptionPane.showMessageDialog(this, "Provide All Information");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Home ID Already Used");
            }
        } else if (e.getSource() == updateButton) {
            System.out.println("UPDATE Home clicked");

            Home h = homeList.getById(idTextField.getText());
            if (h != null) {
                if (!addressTextField.getText().isEmpty()) {
                    h.setAddress(addressTextField.getText());
                }
                if (!typeTextField.getText().isEmpty()) {
                    h.setHomeType(typeTextField.getText());
                }
                if (!sqftAreaTextField.getText().isEmpty()) {
                    h.setSqftArea(Integer.parseInt(sqftAreaTextField.getText()));
                }
                if (!bedroomsTextField.getText().isEmpty()) {
                    h.setBedrooms(Integer.parseInt(bedroomsTextField.getText()));
                }
                if (!bathroomsTextField.getText().isEmpty()) {
                    h.setBathrooms(Integer.parseInt(bathroomsTextField.getText()));
                }
                if (!rentTextField.getText().isEmpty()) {
                    h.setRent(Double.parseDouble(rentTextField.getText()));
                }
                if (!serviceChargeTextField.getText().isEmpty()) {
                    h.setServiceCharge(Integer.parseInt(serviceChargeTextField.getText()));
                }
                if (!contactNumberTextField.getText().isEmpty()) {
                    h.setContactNumber(contactNumberTextField.getText());
                }
                if (!availableUnitsTextField.getText().isEmpty()) {
                    h.setAvailableUnits(Integer.parseInt(availableUnitsTextField.getText()));
                }

                reloadData();
                JOptionPane.showMessageDialog(this, "Home Updated");
            } else {
                JOptionPane.showMessageDialog(this, "No Home Found");
            }
        }
    }
    
    private void reloadData() {
        // Method to reload data after add/update operations
    }
}
