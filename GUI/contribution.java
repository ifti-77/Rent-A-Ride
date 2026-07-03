package GUI;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Scanner;

public class contribution //extends JFrame //implements ActionListener 
{
	JFrame frame;
	ImageIcon img;
	JLabel imgLabel,iftiNameLabel,iftiIdLabel;
	JTextArea iftiTextField;
	JButton backbtn;
	JPanel panel;
	Font myFont,font;
	String aboutMe1,aboutMe2,aboutMe3,aboutMe4,aboutMe5;
	String more;

	public contribution()
	{
		myDescription();
		frame = new JFrame("Contribution");
		frame.setSize(770,330);
		frame.setVisible(true);
		frame.setLayout(null);
		frame.setLocationRelativeTo(null);
		frame.getContentPane().setBackground(Color.WHITE);
		//this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		myFont = new Font("Agency FB", Font.BOLD, 20);
		font = new Font("Arial", Font.BOLD, 12);
			
		
		
		//Name and id Ifti
        iftiNameLabel = new JLabel("Name: Eshraque Jabid Ifti");
        iftiNameLabel.setBounds(10, 160, 406, 25);
        iftiNameLabel.setFont(myFont);
        frame.add(iftiNameLabel);

        JLabel aboutLabel = new JLabel("About:");
        aboutLabel.setBounds(10,180,60,30);
        aboutLabel.setFont(new Font("Arial", Font.BOLD, 14));
        frame.add(aboutLabel);

        iftiTextField = new JTextArea();
        iftiTextField.setText(aboutMe1 + "\n" +aboutMe2+ "\n" +aboutMe3+ "\n" +aboutMe4+ "\n" +aboutMe5);
        iftiTextField.setBounds(10, 205, 770, 100);
        iftiTextField.setLineWrap(true);
        iftiTextField.setWrapStyleWord(true);
        iftiTextField.setEditable(false);
        iftiTextField.setFocusable(false);
        iftiTextField.setBorder(null);
        iftiTextField.setFont(font);
        frame.add(iftiTextField);
	   
		
		imgLabel = new JLabel();
		imgLabel.setBounds(10, 10, 150, 150);
		img = new ImageIcon("image/ifti.jpg");
		Image reimage = img.getImage().getScaledInstance(imgLabel.getWidth(), imgLabel.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon scaledImage = new ImageIcon(reimage);
        imgLabel.setIcon(scaledImage);
		frame.add(imgLabel);

	}
	
	public void myDescription()
	{
		try{

        File file = new File("data//myDescription.txt");

        if(file.exists())
        {
        	Scanner sc = new Scanner(file);
        	while(sc.hasNextLine())
        	{
        		aboutMe1 = sc.nextLine();
        		aboutMe2 = sc.nextLine();
        		aboutMe3 = sc.nextLine();
        		aboutMe4 = sc.nextLine();
        		aboutMe5 = sc.nextLine();

        	}
        }
		}catch(Exception ex)
		{
			System.out.println(ex);
		}
	}

	public static void main(String[] args)
	{
		contribution c1=new contribution();
		//c1.setVisible(true);
	}
	
}