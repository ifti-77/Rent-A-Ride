package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import static javax.swing.JOptionPane.showMessageDialog;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;

public class SignUp implements ActionListener
{
    private UserList userList;
    private RentList  rentList;
    private NotificationList nList;

	JFrame frame=new JFrame("SignUp Page");
    JPanel panel=new JPanel();
	JButton backbutton=new JButton("Back");
	JButton signupbutton= new JButton("SIGN UP");
	
	JLabel fullnamelabel=new JLabel("Full name:");
	JLabel usernamelabel=new JLabel("Username:");
	JLabel mobilelabel=new JLabel("MobileNumber");
	JLabel emailaddresslabel=new JLabel("Email Address:");
	JLabel passwordlabel=new JLabel("Password:");
	JLabel confirmpasswordlabel=new JLabel("Confirm password:");
	JLabel imageLabel = new JLabel();
	
	
	JTextField fullnametextfield=new JTextField();
	JTextField usernametextfield=new JTextField();
	JTextField emailaddresstextfield=new JTextField();
	JTextField mobiletextfield=new JTextField();
	JPasswordField passwordtextfield=new JPasswordField();
	JPasswordField confirmpasswordtextfield=new JPasswordField();
	
    JCheckBox showPassword = new JCheckBox("Show Password");

    Color c=new Color(255, 165, 0);

	 String un;
	 String up;
	 String fullName;
	 String phone;
	 String email; 

	SignUp(UserList userList,RentList  rentList, NotificationList nList)
	{
		this.userList=userList;
		this.rentList = rentList;
		this.nList = nList;

		imageLabel.setBounds(0,0,500,510);
        ImageIcon image = new ImageIcon("image//Rent A Ride.gif");
        Image reImage = image.getImage();
        Image newImage = reImage.getScaledInstance(imageLabel.getWidth(), imageLabel.getHeight(), Image.SCALE_FAST);
        ImageIcon scaledImage = new ImageIcon(newImage);
        imageLabel.setIcon(scaledImage);

        fullnamelabel.setBounds(550,30,210,30);
		usernamelabel.setBounds(550,90,210,30);
        emailaddresslabel.setBounds(550,150,210,30);
		mobilelabel.setBounds(550,210,210,30);
		passwordlabel.setBounds(550,270,210,30);
		confirmpasswordlabel.setBounds(550,330,210,30);	
		
		
        fullnametextfield.setBounds(550,60,210,30);
		usernametextfield.setBounds(550,120,210,30);
        emailaddresstextfield.setBounds(550,180,210,30);
		mobiletextfield.setBounds(550,240,210,30);
	    passwordtextfield.setBounds(550,300,210,30);
		confirmpasswordtextfield.setBounds(550,360,210,30);
		
		
        backbutton.setBounds(660,450,120,30);
        signupbutton.setBounds(510,450,120,30);
        showPassword.setBounds(550,400,140,15);
        Color sp = new Color(241, 199, 166);
        showPassword.setBackground(c);

        backbutton.addActionListener(this);
        signupbutton.addActionListener(this);
        showPassword.addActionListener(this);

        frame.add(usernamelabel);
        frame.add(fullnamelabel);
        frame.add(emailaddresslabel);
		frame.add(mobilelabel);
        frame.add(passwordlabel);
        frame.add(confirmpasswordlabel);
		frame.add(usernametextfield);
	    frame.add(fullnametextfield); 
		frame.add(emailaddresstextfield);
		frame.add(mobiletextfield);
	    frame.add(passwordtextfield);
		frame.add(confirmpasswordtextfield);
		frame.add(imageLabel);
		
        frame.add(backbutton);
        frame.add(signupbutton);
        frame.add(showPassword);
        

        panel.setBounds(490,10,290,500);
        panel.setBackground(c); 
        
        frame.add(panel);


        frame.setSize(800,550);
        Color bg = new Color(255, 100, 50);
        frame.getContentPane().setBackground(new Color(0,0,0));
        frame.setLocationRelativeTo(null);
        frame.setLayout (null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

	}

	public void actionPerformed(ActionEvent e)
	{
        if((e.getSource()).equals(showPassword))
        {
            if (showPassword.isSelected()) {
                passwordtextfield.setEchoChar((char) 0);
                confirmpasswordtextfield.setEchoChar((char)0);
            } 
            else {
                passwordtextfield.setEchoChar('•');
                confirmpasswordtextfield.setEchoChar('•');
            }

           //passwordtextfield.setEchoChar(showPassword.isSelected() ? '\0' : '•');
        }		

		if((e.getSource()).equals(signupbutton))
		{
			if(passwordtextfield.getText().equals(confirmpasswordtextfield.getText()))
			{
			    un = usernametextfield.getText();
				boolean flag = userList.checkUserNameExists(un);
			 if(flag)
			 {
               showMessageDialog(null,"This User Name is already in use");
			 }else{

		     up = passwordtextfield.getText();
		     fullName = fullnametextfield.getText();
		     email = emailaddresstextfield.getText();
		     phone = mobiletextfield.getText();
		     User u = new User(un,up,fullName,email,phone);
		     userList.insert(u);
		     userList.updateUsersFile();
		     frame.setVisible(false);
		     new Login(userList,rentList,nList);
			 }	
			}
			else
			{
				showMessageDialog(null,"Password doesn't match!");
			}
		} 

		if(e.getSource().equals(backbutton))
		{
			frame.setVisible(false);
			new Login(userList,rentList,nList);
		}
	}

	public static void main(String[] login)
	{
		
		   //new SignUp(); 
	}

}