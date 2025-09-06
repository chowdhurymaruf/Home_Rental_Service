package GUI;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import Files.FileIO;
import GUI.HomeInventoryPage;

class Theme{
	public Color bgColor;
	public Color button1Color;
	public Color button2Color;
	public Color button3Color;
	public Color textFieldColor;
	public Theme(Color bgColor,Color button1Color,Color button2Color,Color button3Color,Color textFieldColor){
		this.bgColor = bgColor;
		this.button1Color = button1Color;
		this.button2Color = button2Color;
		this.button3Color = button3Color;
		this.textFieldColor = textFieldColor;
	}
	public static Theme darkMode = new Theme(new Color(170,170,170),new Color(120,120,120),new Color(120,120,120),new Color(150,150,150),new Color(200,200,200));
	public static Theme blueMode = new Theme(new Color(166, 180, 222),new Color(57, 100, 230),new Color(0, 33, 133),new Color(0, 33, 133),new Color(82, 89, 112));
	public static Theme greenMode = new Theme(new Color(131, 222, 179),new Color(53, 135, 96),new Color(53, 135, 96),new Color(53, 135, 96),new Color(203, 245, 225));
	public static Theme purpleMode = new Theme(new Color(186, 152, 245),new Color(128, 59, 247),new Color(128, 59, 247),new Color(128, 59, 247),new Color(178, 170, 191));
	
}

public class LoginPage extends JFrame implements ActionListener{
	Font font20 = new Font("cambria",Font.PLAIN,20);
	Font font25 = new Font("cambria",Font.BOLD,25);
	Font font30 = new Font("cambria",Font.PLAIN,30);
	
	
	Theme activeTheme = Theme.greenMode;
	
	JLabel userLabel, passLabel, userImage;
	JTextField userTextField;
	JPasswordField userPassField;
	JButton loginBtn,registerBtn;
	
	public LoginPage(){
		super("Book Inventory Page");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(400,400);//w,h
		this.setLocation(200,100);//w,h
		this.setLayout(null);
		
		this.getContentPane().setBackground(activeTheme.bgColor);
		
		
		//User Name
		userImage = new JLabel(new ImageIcon("./images/user.png"));
		userImage.setBounds(190,0,50,50);//x,y,w,h
		//userLabel.setFont(font25);
		this.add(userImage);
		
		
		
		//User Name
		userLabel = new JLabel("User Name");
		userLabel.setBounds(100,50,200,30);//x,y,w,h
		userLabel.setFont(font25);
		this.add(userLabel);
		
		userTextField = new JTextField();
		userTextField.setBounds(100,90,200,30);
		userTextField.setFont(font25);
		userTextField.setBackground(activeTheme.textFieldColor);
		//userTextField.setForeground(Color.BLACK);
		this.add(userTextField);
		
		//User Password
		passLabel = new JLabel("Password");
		passLabel.setBounds(100,130,200,30);//x,y,w,h
		passLabel.setFont(font25);
		this.add(passLabel);
		
		userPassField = new JPasswordField();
		userPassField.setBounds(100,170,200,30);
		userPassField.setFont(font25);
		userPassField.setEchoChar('*');
		this.add(userPassField);
		
		//login button
		loginBtn = new JButton("Login");
		loginBtn.setBounds(100,210,200,30);
		loginBtn.setFont(font25);
		loginBtn.setBackground(activeTheme.button1Color);
		loginBtn.setForeground(Color.WHITE);
		loginBtn.addActionListener(this);
		this.add(loginBtn);
		
		//register button
		registerBtn = new JButton("Register");
		registerBtn.setBounds(100,250,200,30);
		registerBtn.setFont(font25);
		registerBtn.setBackground(activeTheme.button2Color);
		registerBtn.setForeground(Color.BLACK);
		registerBtn.addActionListener(this);
		this.add(registerBtn);
		
		
		this.setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource() == loginBtn){
						
			String userName = userTextField.getText();
			String password = String.valueOf( userPassField.getPassword());
			
			if(FileIO.checkUser(userName,password)){	
				JOptionPane.showMessageDialog(this,"Hello "+ userTextField.getText());
				HomeInventoryPage inventoryPage = new HomeInventoryPage();
			}
			else{
				JOptionPane.showMessageDialog(this,"Wrong User Name or Password?","Error",JOptionPane.ERROR_MESSAGE);
			}
		}
		else if(e.getSource() == registerBtn){
			JOptionPane.showMessageDialog(this,"Do you want to Register?","New User",JOptionPane.WARNING_MESSAGE);
		}
	}
}