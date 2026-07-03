package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static javax.swing.JOptionPane.*;
public class PanelAdmin implements ActionListener {

    private User[] users;
    private Rent [] rents;
    private UserList uList;
    private RentList rList;

    JFrame frame = new JFrame("Admin panel");
    JPanel panel = new JPanel();
    JLabel searchFieldlabel=new JLabel("Search Field");
    JButton insertButton = new JButton("Insert");
    JButton userButton = new JButton("User");
    JButton rentButton = new JButton("Rent");
    JButton searchButton = new JButton("Search");
    JButton deleteButton = new JButton("Delete");
    JButton logoutButton = new JButton("LOGOUT");
    JButton cancelButton;
    JFrame userFrame,rentFrame;
    JTable jt;
    JTable userTable;
    JTable rentTable;
    JScrollPane sp;
    
    String signal;

    public PanelAdmin(UserList uList,RentList rList) {

        this.uList=uList;
        this.rList=rList;
        users = uList.returnAllUsers();
        rents = rList.returnAllRents();
        
        userButton.setBounds(100, 40, 120, 30);
		rentButton.setBounds(100, 140, 120, 30);
        searchButton.setBounds(100, 240, 120, 30);
        deleteButton.setBounds(100, 340, 120, 30);
		logoutButton.setBounds(100, 440, 120, 30);
		
     
    
        userButton.addActionListener(this);
		rentButton.addActionListener(this);
        searchButton.addActionListener(this);
        deleteButton.addActionListener(this);
		logoutButton.addActionListener(this);

        panel.setBounds(10, 5, 290, 500);
        Color c = new Color(241, 199, 166);
        panel.setBackground(c);
		
		ImageIcon imageIcon = new ImageIcon("Screenshot 2023-12-27 224824.png"); //  path to your image
        JLabel imageLabel = new JLabel(imageIcon);
        imageLabel.setBounds(10, 10, 200, 200);
        frame.add(imageLabel);


        frame.add(panel);

        frame.setSize(800, 550);
        Color bg = new Color(255, 100, 50);
        frame.getContentPane().setBackground(bg); 
        frame.setLayout(new BorderLayout());
       

        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        panel.setLayout(null);
       
        panel.add(userButton);
		panel.add(rentButton);
        panel.add(searchButton);
        panel.add(deleteButton);
		panel.add(logoutButton);

        frame.setVisible(true);
    }


public void actionPerformed(ActionEvent e) {
      if (e.getSource() == userButton) {
        showUserTable();
     
    } else if (e.getSource() == rentButton) {
         showRentTable();

    }
    if(e.getSource().equals(logoutButton))
    {
        frame.dispose();
    }
    if(e.getSource().equals(cancelButton))
    {
        if(signal.equals("Rent List"))
        {

        rentFrame.dispose();
        }
        if(signal.equals("User List"))
        {
          userFrame.dispose();
        }
    }
     else if (e.getSource() == searchButton) {
        showMessage("Search button clicked");
    } else if (e.getSource() == deleteButton) {
        int uselectedRow = userTable.getSelectedRow();
        if(uselectedRow!=-1)
        {
            boolean flag;
  
                Object un = userTable.getValueAt(uselectedRow, 0);
                String username = (String)un;
                flag = uList.delete(username);
                if(flag)
                {
                    uList.updateUsersFile();
                    showMessageDialog(null,"user deleted!");
                }
        } 
        int rselectedRow = rentTable.getSelectedRow();
        if(rselectedRow!=-1)
        {
                boolean flag;
                Object un = rentTable.getValueAt(rselectedRow, 0);
                Object m = rentTable.getValueAt(rselectedRow,1);
                String username = (String)un;
                String model =(String) m;
                flag = rList.delete(username,model);
                if(flag)
                {
                    rList.updateRentsFile();
                    showMessageDialog(null,"rent deleted!");
                }
        }       
            
            
        }
         
    }


    public void showUserTable() {
        String[][] userData = new String[users.length][4];
        for(int i = users.length-1;i>=0;i--)
        {
            if(users[i]!=null) 
            {
                   userData[i][0] = users[i].getUsername();
                   userData[i][1] = users[i].getFullName();
                   userData[i][2] = users[i].getPhone();
                   userData[i][3] = users[i].getEmail();
            }
        }
        String[] userColumn = {"Full name ","User name", "Phone number", "Email"};
       userShowTable("User List",userData,userColumn);
    }

    public void showRentTable() {
       String[][] rentData = new String[rents.length][7];
        for(int i = rents.length-1;i>=0;i--)
        {
            if(rents[i]!=null) 
            {
                   rentData[i][0] = rents[i].getUsername();
                   rentData[i][1] = rents[i].getModel();
                   rentData[i][2] = rents[i].getCapacity();
                   rentData[i][3] = rents[i].getPrice();
                   rentData[i][4] = rents[i].getPeriod();
                   rentData[i][5] = rents[i].getDelivery();
                   rentData[i][6] = rents[i].getArea();
            }
        }
        String[] rentColumn = {"User name ","model", "capacity", "Rental Price","Rental period","delivery","location"};                                                                 
        rentShowTable("Rent List", rentData, rentColumn);
    }

      public void userShowTable(String title, String[][] tableData,String[] column) {
        userTable = new JTable(tableData, column);
        JScrollPane dataScrollPane = new JScrollPane(userTable);

        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(this);
        deleteButton.setSize(80, 30);// Register the ActionListener for the Cancel button
        deleteButton.addActionListener(this);

        signal = title; 

        userFrame = new JFrame(title);
        userFrame.setLayout(new BorderLayout());
        userFrame.add(dataScrollPane, BorderLayout.EAST);
        userFrame.add(deleteButton,BorderLayout.WEST);
        userFrame.add(cancelButton, BorderLayout.SOUTH); // Add Cancel button 

        userFrame.setSize(600, 400);
        userFrame.setLocationRelativeTo(null);
        userFrame.setVisible(true);
    }
    public void rentShowTable(String title, String[][] tableData,String[] column) {
        rentTable = new JTable(tableData, column);
        JScrollPane dataScrollPane = new JScrollPane(rentTable);

        cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(this);
        deleteButton.setSize(80, 30);// Register the ActionListener for the Cancel button
        deleteButton.addActionListener(this);

        signal = title; 

        rentFrame = new JFrame(title);
        rentFrame.setLayout(new BorderLayout());
        rentFrame.add(dataScrollPane, BorderLayout.EAST);
        rentFrame.add(deleteButton,BorderLayout.WEST);
        rentFrame.add(cancelButton, BorderLayout.SOUTH); // Add Cancel button 

        rentFrame.setSize(600, 400);
        rentFrame.setLocationRelativeTo(null);
        rentFrame.setVisible(true);
    }

 public void performLogout() {
        frame.dispose();
    }

  


    public void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
    }

    public static void main(String[] login) {
        //new PanelAdmin();
    }
}