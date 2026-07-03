package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import static javax.swing.JOptionPane.showMessageDialog;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Login implements ActionListener
{
    private UserList userList;
    private RentList  rentList;
    private NotificationList nList;

    JFrame frame=new JFrame("Login Page");
    JPanel panel=new JPanel();
    JButton loginbutton=new JButton("LOGIN");
    JButton signupbuttion= new JButton("SIGN UP");
    JButton contributionButton = new JButton("Contributions");
    JButton aboutButton = new JButton("About");
    JLabel userlabel=new JLabel("UserName:");
    JLabel passwordlabel=new JLabel("UserPassword:");
    JLabel imageLabel = new JLabel();
    JTextField usertextfield=new JTextField();
    JPasswordField passwordtextfield=new JPasswordField();
    JCheckBox showPassword = new JCheckBox("Show Password");
    JLabel mlabel =new JLabel("LOGIN successful!");
    Color c=new Color(255, 165, 0);

    //public Login(){}

    public Login(UserList userList, RentList  rentList, NotificationList nList)
    {   
        this.userList = userList;
        this.rentList = rentList;
        this.nList = nList;

        imageLabel.setBounds(0,0,500,500);
        ImageIcon image = new ImageIcon("image//Rent A Ride.gif");
        Image reImage = image.getImage();
        Image newImage = reImage.getScaledInstance(imageLabel.getWidth(), imageLabel.getHeight(), Image.SCALE_FAST);
        ImageIcon scaledImage = new ImageIcon(newImage);
        imageLabel.setIcon(scaledImage);


        userlabel.setBounds(550,60,210,30);
        passwordlabel.setBounds(550,140,210,30);
        usertextfield.setBounds(550,100,210,30);
        passwordtextfield.setBounds(550,180,210,30);
        loginbutton.setBounds(510,330,120,30);
        signupbuttion.setBounds(660,330,120,30);
        showPassword.setBounds(550,220,140,15);
        Color sp = new Color(255, 100, 50);
        showPassword.setBackground(c);

        mlabel.setBounds(400,400,150,50);
        mlabel.setVisible(false);

        loginbutton.addActionListener(this);
        signupbuttion.addActionListener(this);
        showPassword.addActionListener(this);

        loginbutton.setBackground(Color.WHITE);
        signupbuttion.setBackground(Color.WHITE);

        contributionButton.setBounds(5,5,120,40);
        contributionButton.addActionListener(this);
        contributionButton.setBackground(Color.WHITE);
        contributionButton.setFocusable(false);

        aboutButton.setBounds(135,5,80,40);
        aboutButton.addActionListener(this);
        aboutButton.setBackground(Color.WHITE);
        aboutButton.setFocusable(false);


        frame.add(userlabel);
        frame.add(passwordlabel);
        frame.add(usertextfield);
        frame.add(passwordtextfield);
        frame.add(loginbutton);
        frame.add(signupbuttion);
        frame.add(showPassword);
        frame.add(mlabel);
        frame.add(imageLabel);
        imageLabel.add(contributionButton);
        imageLabel.add(aboutButton);

        panel.setBounds(490,10,290,300);
        panel.setBackground(c); 
            
        frame.add(panel);


        frame.setSize(800,430);
        Color bg = new Color(241, 199, 166);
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
            } 
            else {
                passwordtextfield.setEchoChar('•');
            }

           //passwordtextfield.setEchoChar(showPassword.isSelected() ? '\0' : '•');
        }

        if((e.getSource()).equals(signupbuttion))
        {
            frame.setVisible(false);
            new SignUp(userList,rentList,nList);
        }

      if((e.getSource()).equals(loginbutton))
            {
                String userName=usertextfield.getText();
                String passWord=passwordtextfield.getText();

            boolean flag = userList.checkUserPassword(userName,passWord); 

            if(flag)
            {
                showMessageDialog(null,"login successful");
                    new DashBoard(userList.returnLoggedInUser(),userList,rentList,nList);
                    frame.setVisible(false);
            }
            else if(userName.equals("admin")&&passWord.equals("admin"))
            {
                new PanelAdmin(userList,rentList);
            }
            else 
            {
                showMessageDialog(null, "Invalid Username or Password");
            }
               
            }

            if(e.getSource().equals(contributionButton))
            {
                new contribution();
                System.out.println("clicked");
            }
             if(e.getSource().equals(aboutButton))
            {
                new AboutGUI();
                System.out.println("clicked");
            }
    }

    public static void main(String[] login)
    {
        
           //new Login();
            
    }
}