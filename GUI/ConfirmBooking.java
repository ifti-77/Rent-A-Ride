package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import static javax.swing.JOptionPane.*;
//import javax.swing.event.DocumentListener;
//import javax.swing.event.DocumentEvent;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

class ConfirmBooking implements ActionListener
{
  private Rent rent;
  private User user;
  private User rentees;
  private RentList rentList;
  private UserList userList;
  private NotificationList nList;
	

	JFrame frame = new JFrame("Confirmation Panel");
	JLabel myInfo,renteesInfo,carInfo,daysEnter,totalAmount;
	JTextField rUNfield,rFNfield,rCNfield,rEAfield;
	JTextField uNfield,fNfield,cNfield,eAfield;
	JTextField carMfield,carRpfield,carLnfield;
	JTextField dayCountfield,totalAmountfiled;
  JButton confirmButton,closeButton;
  private String periodofRent;

  /*ConfirmBooking(String rentersUserName,String rentersFullName,String rentersContact,String rentersEmail,
	String userName,String fullName,String phoneNo,String emailAddress,String carModel,String carRp,String carLocation)*/
  public ConfirmBooking(User user,Rent rent,UserList userList,RentList rentList,NotificationList nList)
  {
    this.user = user;
    this.rent = rent;
    this.userList = userList;
    this.rentList = rentList;
    this.nList = nList;
  	

  	frameSetup();

  }

  void frameSetup()
  {
      frame.add(allComponents());

      
      frame.setSize(460,420);
      frame.setLocationRelativeTo(null);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setLayout(null);
      frame.setVisible(true); 
  }

  JPanel allComponents()
  {
  	JPanel panel = new JPanel();
  	panel.setBounds(0,0,450,400);
  	panel.setLayout(null);
    panel.setBackground(Color.WHITE);

  	myInfo = new JLabel("My Information");
  	myInfo.setBounds(10,10,120,30);
  	renteesInfo = new JLabel("Rentees Information");
  	renteesInfo.setBounds(310,10,120,30);
  	carInfo = new JLabel("Car Information");
  	carInfo.setBounds(165,210,125,30);

  	daysEnter = new JLabel("Enter the NO. of"+ setFormateOfPeriod() +":");
  	daysEnter.setBounds(20,280,120,20);
  	totalAmount = new JLabel("Total Amount will be:");
  	totalAmount.setBounds(165,280,120,20);

    JLabel rUNLabel = new JLabel("User Name");
    rUNLabel.setBounds(175,50,100,30);
    JLabel rFNLabel = new JLabel("Full Name");
    rFNLabel.setBounds(175,90,100,30);
    JLabel rCNLabel = new JLabel("Contact NO.");
    rCNLabel.setBounds(175,130,100,30);
    JLabel rEALabel = new JLabel("EMAIL");
    rEALabel.setBounds(175,170,100,30);

    JLabel modelLabel = new JLabel("Model:");
    modelLabel.setBounds(30,220,100,30);
    JLabel locationLabel = new JLabel("Car is in:");
    locationLabel.setBounds(320,220,100,30);

    rUNfield = new JTextField(user.getUsername());
    rUNfield.setBounds(10,50,160,30);
    rUNfield.setEditable(false);
    rUNfield.setFocusable(false);

    rentees = userList.search(rent.getUsername());

    rFNfield = new JTextField(user.getFullName());
    rFNfield.setBounds(10,90,160,30);
    rFNfield.setEditable(false);
    rFNfield.setFocusable(false);

    rCNfield = new JTextField(user.getPhone());
    rCNfield.setBounds(10,130,160,30);
    rCNfield.setEditable(false);
    rCNfield.setFocusable(false);

    rEAfield = new JTextField(user.getEmail());
    rEAfield.setBounds(10,170,160,30);
    rEAfield.setEditable(false);
    rEAfield.setFocusable(false);
    
    uNfield = new JTextField(rentees.getUsername());
    uNfield.setBounds(280,50,160,30);
    uNfield.setEditable(false);
    uNfield.setFocusable(false);

    fNfield = new JTextField(rentees.getFullName());
    fNfield.setBounds(280,90,160,30);
    fNfield.setEditable(false);
    fNfield.setFocusable(false);

    cNfield = new JTextField(rentees.getPhone());
    cNfield.setBounds(280,130,160,30);
    cNfield.setEditable(false);
    cNfield.setFocusable(false);

    eAfield = new JTextField(rentees.getEmail());
    eAfield.setBounds(280,170,160,30);
    eAfield.setEditable(false);
    eAfield.setFocusable(false);

    carMfield = new JTextField(rent.getModel());
    carMfield.setBounds(20,250,120,20);
    carMfield.setEditable(false);
    carMfield.setFocusable(false);

    carRpfield = new JTextField(rent.getPrice());
    carRpfield.setBounds(165,250,120,20);
    carRpfield.setEditable(false);
    carRpfield.setFocusable(false);

    carLnfield = new JTextField(rent.getArea());
    carLnfield.setBounds(310,250,120,20);
    carLnfield.setEditable(false);
    carLnfield.setFocusable(false);

    dayCountfield = new JTextField();
    dayCountfield.setBounds(20,310,120,20);
    dayCountfield.getDocument().addDocumentListener(new DocumentListener() {
    public void insertUpdate(DocumentEvent e) {
        countingTotalAmount();
    }

    public void removeUpdate(DocumentEvent e) {
        countingTotalAmount();
    }

    public void changedUpdate(DocumentEvent e) {
        // Not needed for plain text fields
    }
});

    totalAmountfiled = new JTextField();
    totalAmountfiled.setBounds(165,310,120,20);
    totalAmountfiled.setEditable(false);
    totalAmountfiled.setFocusable(false);

    confirmButton = new JButton("Confirm");
    confirmButton.setBounds(320,280,100,40);
    confirmButton.setFocusable(false);
    confirmButton.setBackground(Color.GREEN);
    confirmButton.addActionListener(this);
    closeButton = new JButton("Close");
    closeButton.setBounds(320,330,100,40);
    closeButton.setFocusable(false);
    closeButton.setBackground(Color.RED);
    closeButton.addActionListener(this);

    panel.add(myInfo);
    panel.add(renteesInfo);
    panel.add(carInfo);
    panel.add(daysEnter);
    panel.add(totalAmount);
    panel.add(rUNLabel);
    panel.add(rFNLabel);
    panel.add(rCNLabel);
    panel.add(rEALabel);
    panel.add(modelLabel);
    panel.add(locationLabel);
    panel.add(rUNfield);
    panel.add(rFNfield);
    panel.add(rCNfield);
    panel.add(rEAfield);
    panel.add(uNfield);
    panel.add(fNfield);
    panel.add(cNfield);
    panel.add(eAfield);
    panel.add(carMfield);
    panel.add(carRpfield);
    panel.add(carLnfield);
    panel.add(dayCountfield);
    panel.add(totalAmountfiled);
    panel.add(confirmButton);
    panel.add(closeButton);//30,320,220

    return panel;
  }

  public String setFormateOfPeriod()
  {
    periodofRent = "";
    if(rent.getPeriod().equals("Daily"))
    {
      periodofRent = "Day";
    }
    if(rent.getPeriod().equals("Weekly"))
    {
      periodofRent = "Week";
    }
    if(rent.getPeriod().equals("Monthly"))
    {
      periodofRent = "Month";
    }
    if(rent.getPeriod().equals("Yearly"))
    {
      periodofRent = "Year";
    }

    return periodofRent;
  }

  public void countingTotalAmount()
  {
    String tempText = dayCountfield.getText();
    
    if (!tempText.isEmpty())
    {

      try{
        char charToRemove = ',';
        String modifiedString = rent.getPrice().replace(String.valueOf(charToRemove), "");

      int tempday = Integer.parseInt(dayCountfield.getText());
      double tempRP = Double.parseDouble(modifiedString);//have to debug
      String tempTotal = Double.toString(tempday*tempRP);
      totalAmountfiled.setText(tempTotal);
      }catch(Exception ex)
      {
        System.out.println(ex);
        showMessageDialog(null,"Enter a valid number","Invalid Input",JOptionPane.ERROR_MESSAGE);
        //dayCountfield.setText("");
      }
    }else
      {
        totalAmountfiled.setText("");
      }
    
  }
  

  

  public void actionPerformed(ActionEvent e)
  {
     if(e.getSource().equals(confirmButton))
     {

      if(dayCountfield.getText().isEmpty()==false)
      {

      int response = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirm", JOptionPane.YES_NO_OPTION);
      if(response==JOptionPane.YES_OPTION)
      {
        String timePeriod = dayCountfield.getText();
        String tAmount = totalAmountfiled.getText();
        String message = "**Books "+rent.getModel()+" for "+timePeriod+" "+periodofRent+"total Amount of:"+tAmount+" Vehicle of**";
        String status = "Pending";
        Notification n = new Notification(user.getUsername(),rent.getUsername(),message,status);
        nList.insert(n);
        nList.upgradeNotificationFile();
        showMessageDialog(null,"Booking is in pending!\nPlease be paintent till Rentees Confirmation");
        frame.dispose();
      }


      }else{
        showMessageDialog(null,"Not evrything is filled!");
      }
     //}else{
       //showMessageDialog(null,"Same person can't Book same car twice!","Booking Already is in pending",JOptionPane.ERROR_MESSAGE);
    }

     if(e.getSource().equals(closeButton))
     {
       frame.dispose();
     }   
  }
   
   public static void main(String[]cb)
   {
   	//new ConfirmBooking("a","aa","aaa","aaaa","b","bb","a","aa","aaa","100","b");
   }
	



}