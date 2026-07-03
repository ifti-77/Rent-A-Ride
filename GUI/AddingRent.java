package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import javax.swing.filechooser.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.text.*;
import static javax.swing.JOptionPane.showMessageDialog;
import java.io.*;
//import javax.swing.text.NumberFormatter;

public class AddingRent implements ActionListener
{
   private User user;
   private UserList userList;
   private RentList rentList;
   private NotificationList nList;

	JFrame frame = new JFrame("Adding Rent");
	JPanel panel = new JPanel();
   JLabel carmodel,seatcapacity,rentalprice,rentalperiod,deliveryoptions,areaLabel;
   JTextField model;
   JFormattedTextField price;
   JComboBox capacity,period,delivery,area;
   String cap[]= new String[]{"2","5","7","16"};
   String per[]= new String[]{"Daily","Weekly","Monthly","Yearly"};
   String del[]= new String[]{"Delivered","Pickup"};
   String ar[]=new String[]{"Dhaka","Barishal","Sylhet","Rajshahi","Mymensingh","Chittagong","Khulna","Rongpur"};
	JButton attachButton = new JButton("Attach Picture");
   JButton removeButton = new JButton("Remove Picture");
   JButton submitButton = new JButton("Submit");
   JButton backButton = new JButton("Back");
   JLabel label = new JLabel();
    File file;
    String un,up,fn,em,pn;
    String s;//storing path of the selected picture
    
    ImageIcon attachButtonImage = new ImageIcon("image\\add-image.gif");
    ImageIcon removeButtonImage = new ImageIcon("image\\remove-image.gif");
    ImageIcon attachLabelImage = new ImageIcon("image\\folder.gif");
    ImageIcon lScaledImage;

	AddingRent(User user,UserList userList,RentList rentList,NotificationList nList)
	{
      
      this.user = user;
      this.userList = userList;
      this.rentList = rentList;
      this.nList = nList;
       
       NumberFormat format = NumberFormat.getInstance();
       NumberFormatter formatter = new NumberFormatter(format);
       //formatter.setValueClass(Double.class);
       formatter.setAllowsInvalid(false);
       formatter.setMinimum(0);

      attachButton.setBounds(425,425,60,60);
      attachButton.addActionListener(this);
      attachButton.setVisible(true);
      attachButton.setBackground(Color.WHITE);
      attachButton.setBorder(null);
      Image reAttachImage = attachButtonImage.getImage();
      Image newAttachImage = reAttachImage.getScaledInstance(attachButton.getWidth(), attachButton.getHeight(),Image.SCALE_FAST);
      ImageIcon aScaledImage = new ImageIcon(newAttachImage);
      attachButton.setIcon(aScaledImage);    

      removeButton.setBounds(425,425,60,60);
      removeButton.addActionListener(this);
      removeButton.setVisible(false);
      removeButton.setBackground(Color.WHITE);
      removeButton.setBorder(null);
      Image reremoveImage = removeButtonImage.getImage();
      Image newremoveImage = reremoveImage.getScaledInstance(removeButton.getWidth(), removeButton.getHeight(), Image.SCALE_DEFAULT);
      ImageIcon rScaledImage = new ImageIcon(newremoveImage);
      removeButton.setIcon(rScaledImage);    

      submitButton.setBounds(360,495,140,40);
      submitButton.addActionListener(this);

      backButton.setBounds(30,530,100,30);
      backButton.addActionListener(this);


      carmodel =new JLabel("Car Model:");
      seatcapacity = new JLabel("Seat Capacity:");
      rentalprice = new JLabel("Rental Price(Bdt):");
      rentalperiod = new JLabel("Rental period:");
      deliveryoptions= new JLabel("Delivery Options:");
      areaLabel = new JLabel("Select the area:");

      capacity = new JComboBox(cap);
      period = new JComboBox(per);
      delivery = new JComboBox(del);
      area = new JComboBox(ar);


      model = new JTextField();
      price = new JFormattedTextField(formatter);

      carmodel.setBounds(640,30,210,30);
      seatcapacity.setBounds(640,90,210,30);
      rentalprice.setBounds(640,160,210,30);
      rentalperiod.setBounds(640,220,210,30);
      deliveryoptions.setBounds(640,280,210,30);
      areaLabel.setBounds(330,30,210,30);


      model.setBounds(640,60,210,30);
      price.setBounds(640,190,210,30);

      capacity.setBounds(640,120,210,30);
      period.setBounds(640,250,210,30);
      delivery.setBounds(640,310,210,30);
      area.setBounds(330,60,210,30);

      label.setBounds(290,120,290,300);
      Image reLabelImage = attachLabelImage.getImage();
      Image newLabelImage = reLabelImage.getScaledInstance(label.getWidth(), label.getHeight(),Image.SCALE_DEFAULT);
      lScaledImage = new ImageIcon(newLabelImage);
      label.setIcon(lScaledImage);

      frame.add(carmodel);
      frame.add(seatcapacity);
      frame.add(rentalprice);
      frame.add(rentalperiod);
      frame.add(deliveryoptions);
      frame.add(model);
      frame.add(price);
      frame.add(capacity);
      frame.add(period);
      frame.add(delivery);
      frame.add(areaLabel);
      frame.add(area);
      frame.add(label);

      frame.add(attachButton);
      frame.add(removeButton);
      frame.add(submitButton);

      frame.add(backButton);
      frame.setSize(920,620);
      frame.setLocationRelativeTo(null);
      frame.getContentPane().setBackground(Color.WHITE);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setLayout(null);
      frame.setVisible(true);
      frame.setResizable(false);

      un = user.getUsername();
      fn = user.getFullName();
      em = user.getEmail();
      pn = user.getPhone();        
	}

	public void actionPerformed(ActionEvent e)
	{

      String m = model.getText();
      String cap = capacity.getSelectedItem().toString();
      //String pr = price.getText();
      String pr = price.getText();
      String per = period.getSelectedItem().toString();
      System.out.println("period:" + per);
      String del = delivery.getSelectedItem().toString();
      String ar = area.getSelectedItem().toString();
      String picturePath = s;//storing path of the selected picture
         if(e.getSource().equals(attachButton))
         {
            JFileChooser fileChooser = new JFileChooser();
            FileNameExtensionFilter filter = new FileNameExtensionFilter("JPG, GIF, and PNG Images", "jpg", "gif","png");
            fileChooser.setFileFilter(filter);
    
             int response = fileChooser.showOpenDialog(null);
             if(response == JFileChooser.APPROVE_OPTION) 
             {
                file = new File(fileChooser.getSelectedFile().getAbsolutePath());
                s= new String(fileChooser.getSelectedFile().getAbsolutePath());
                System.out.println(file);

                

                ImageIcon image = new ImageIcon(s);
                Image reImage = image.getImage();
                Image newImage = reImage.getScaledInstance(label.getWidth(), label.getHeight(), Image.SCALE_SMOOTH);
                ImageIcon scaledImage = new ImageIcon(newImage);
                label.setIcon(scaledImage);
                attachButton.setVisible(false);
                removeButton.setVisible(true);
            }
         }

         if(e.getSource().equals(removeButton))
         {
            label.setIcon(lScaledImage);
            removeButton.setVisible(false);
            attachButton.setVisible(true);
            System.out.println("Removed");
         }

         if(e.getSource().equals(backButton))
        {
            new DashBoard(user,userList,rentList,nList);
            frame.dispose();
        }
        if(e.getSource().equals(submitButton))
        {
         try{

         if(m.isEmpty()==false &&cap.isEmpty()==false &&pr.isEmpty()==false &&per.isEmpty()==false &&del.isEmpty()==false &&
            ar.isEmpty()==false &&picturePath.isEmpty()==false)
         {
            int response = JOptionPane.showConfirmDialog(null,"Are you sure?","Confirm Submission",JOptionPane.YES_NO_OPTION);
            if(response==JOptionPane.YES_OPTION)
            {   
            Rent r = new Rent(un,m,cap,pr,per,del,ar,picturePath);
            rentList.insert(r);
            rentList.updateRentsFile();
            showMessageDialog(null,"Your Rent has Attached");
            new AddingRent(user,userList,rentList,nList);
            frame.dispose();
            }
         }else{
            showMessageDialog(null,"not evrything is filled!");
         }
         }catch(NullPointerException ex)
         {
            showMessageDialog(null,"Picture is not Attached!");
         }
        }
	}
}