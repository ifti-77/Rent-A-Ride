package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AboutGUI
{
	public JFrame frame = new JFrame("About The Application");
	private JButton closeButton = new JButton("Close");

	public AboutGUI()
	{
      //Writings are in textfile in this folder use all those text.
	  //Do not use Label to visualize texts use JTextArea class to create object of it.
	  //After object creation use " .setPreferredSize(new Dimension(600,400)); " instead of setBounds.
	  //Then using this object call " .setLineWrap(true); " method to allows lines to wrap at the text area's width, preventing horizontal scrollbars.

	  /*Add textarea object to scrollpane, example: " JScrollPane scrollpane = new JScrollPane(textarea); ", 
       Using a JScrollPane provides scrolling capabilities for larger text content.*/

       //Lastly add scrollpane object to frame like example: " frame.add(scrollpane, BorderLayout.CENTER); ".
       //Add a button which will dispose the frame do it the whole thing by yourself.
       //for the UI search online by yourself how to add.
	  frame.setSize(600,400);
	  frame.setLocationRelativeTo(null);
	  frame.setLayout(null);//remove this method if you use scrollpane.
	  frame.setResizable(false);
	  frame.setVisible(true);
	}
}