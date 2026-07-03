package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.Color;
import static javax.swing.JOptionPane.showMessageDialog;

public class DashBoard implements ActionListener
{
    private User user;
    private UserList userList;
    private RentList  rentList;
    private NotificationList nList;
    private Rent[] listedRent;
    private Notification notifications[];


    JFrame frame = new JFrame("DASHBOARD");
    JPanel northPanel,westPanel,centerPanel,cPanel,cImagepanel,cLowerPanel,c2ndPanel,c3rdPanel,c4thPanel;
    JScrollPane c2Scroll;
    JButton b1,b2,b3;
    JButton profile,notificationButton;

    JLabel welcomeLabel,fullNameLabel,emailLabel,phoneNoLabe,editFNLabel,editEALabel,editPNLabel,imageLabel;
    JTextField fullNameField,emailField,phoneNoField,editFNField,editEAField,editPNField;
    
    String cap[]= new String[]{"2","5","7","16"};
    String per[]= new String[]{"Daily","Weekly","Monthly","Yearly"};
    String del[]= new String[]{"Delivered","Pickup"};
    String ar[]=new String[]{"Dhaka","Barishal","Sylhet","Rajshahi","Mymensingh","Chittagong","Khulna","Rongpur"};
    JTextField[] modelArray,capacityArray,priceArray,periodArray,areaArray,deliveryArray;
    JComboBox[] capacityBoxArray,periodBoxArray,areaBoxArray,deliveryBoxArray;
    JButton rentedButton,listedButton,editButton,deleteButton,editSubmitButton;
    JButton[] listedEditButtons,listedDeleteButton,listedSaveButton,listedCancelButton;

    String rows[][];
    String collum[];
    JTable offerTable;
    JScrollPane oTS;
    
    private String un,up,fn,em,pn;

    Font font18 = new Font("Arial",Font.BOLD,18);
    Font font15 = new Font("Arial",Font.PLAIN,15);
    Font font12 = new Font("Arial",Font.PLAIN,12);
    Font font9 = new Font("Arial",Font.PLAIN,9);
    Color lightOrange = new Color(255, 165, 0);
    Color backgroundColor = new Color(0, 0, 0);
    Color buttonColor = new Color(0, 153, 204);
    Color profileButtonColor = new Color(72, 61, 139);

    //ImageIcon nbell,bellrings;
    //File file ;
/*270,90,640,510 centerpanel
  20,120,240,440 westpanel
  10,0,900,80 north panel
  820,20,60,40 notification button*/
    
    public DashBoard(){}

    public DashBoard(User user,UserList userList,RentList  rentList,NotificationList nList)
    {
        this.user = user;
        this.userList = userList;
        this.rentList = rentList;
        this.nList = nList;

        northPanel = new JPanel();
        northPanel.setPreferredSize(new Dimension(900,80));
        northPanel.setLayout(null);
        northPanel.setBackground(backgroundColor);

        JPanel northShowCase = new JPanel();
        northShowCase.setBounds(10,0,890,70);
        northShowCase.setLayout(null);
        northShowCase.setBackground(new Color(64,64,64));

        westPanel = new JPanel();
        westPanel.setPreferredSize(new Dimension(260,440));
        westPanel.setLayout(null);
        westPanel.setBackground(backgroundColor);

        JPanel westShowCase = new JPanel();
        westShowCase.setBounds(10,0,240,490);
        westShowCase.setLayout(null);
        westShowCase.setBackground(new Color(64,64,64));

        centerPanel = new JPanel(new BorderLayout());
        centerPanel.setPreferredSize(new Dimension(640,510));
        //centerPanel.setLayout(null);
        centerPanel.setBackground(backgroundColor);

        cPanel = new JPanel();
        //cPanel.setBounds(0,0,640,550);
        cPanel.setPreferredSize(new Dimension(640,200));
        cPanel.setLayout(null);
        cPanel.setBackground(backgroundColor);
        cPanel.setVisible(false);

        cImagepanel = new JPanel();
        //cImagepanel.setBounds(0,0,640,550);
        cImagepanel.setPreferredSize(new Dimension(640,550));
        cImagepanel.setLayout(null);
        cImagepanel.setBackground(backgroundColor);

        imageLabel = new JLabel();
        imageLabel.setBounds(0,0,640,550);
        ImageIcon image = new ImageIcon("image//Rent A.gif");
        Image reImage = image.getImage();
        Image newImage = reImage.getScaledInstance(imageLabel.getWidth(), imageLabel.getHeight(), Image.SCALE_FAST);
        ImageIcon scaledImage = new ImageIcon(newImage);
        imageLabel.setIcon(scaledImage);
        cImagepanel.add(imageLabel);
        
        //For Rented and Listed components
        c3rdPanel = new JPanel();
        c3rdPanel.setPreferredSize(new Dimension(620,290));
        c3rdPanel.setBackground(new Color(64,64,64));
        c3rdPanel.setLayout(null);

        c4thPanel = new JPanel();
        c4thPanel.setPreferredSize(new Dimension(620,290));
        c4thPanel.setBackground(new Color(64,64,64));
        c4thPanel.setLayout(new BorderLayout());

        c2ndPanel = new JPanel();
        c2ndPanel.setLayout(new GridLayout(0,1,5,5));
        c2ndPanel.setPreferredSize(new Dimension(600,600));//10,210,
        c2ndPanel.setBackground(new Color(64,64,64));
        c2Scroll = new JScrollPane(c2ndPanel,ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        
        

        

      b1=new JButton("Ride for Rent");
      b1.setBounds(20,30,220,70);
      b1.setFont(new Font("Arial",Font.BOLD,20));
      b1.setBackground(buttonColor);
      b1.setForeground(new Color(255, 255, 255));
      b1.setFocusable(false);
      b1.addActionListener(this);

      b2=new JButton("Rent Your Ride");
      b2.setBounds(20,140,220,70);
      b2.setFont(new Font("Arial",Font.BOLD,20));
      b2.setBackground(buttonColor);
      b2.setForeground(new Color(255, 255, 255));
      b2.setFocusable(false);
      b2.addActionListener(this);

      b3=new JButton("Logout");
      b3.setBounds(60,430,140,40);
      b3.setBackground(buttonColor);
      b3.setForeground(new Color(255, 255, 255));
      b3.setFocusable(false);
      b3.addActionListener(this);

      profile = new JButton("Profile");
      profile.setBounds(355,25,150,40);
      profile.setFont(new Font("Arial",Font.ITALIC | Font.BOLD,18));
      profile.setBackground(profileButtonColor);
      profile.setForeground(new Color(173, 216, 230));
      profile.setFocusable(false);
      profile.addActionListener(this);

      notificationButton = new JButton();
      notificationButton.setBounds(820,20,60,40);
      notificationButton.addActionListener(this);
      notificationButton.setBackground(Color.YELLOW);

      ImageIcon nbell = new ImageIcon("image//notification.png");
      Image reNImage = nbell.getImage();
      Image newNImage = reNImage.getScaledInstance(notificationButton.getWidth(), notificationButton.getHeight(), Image.SCALE_SMOOTH);
      ImageIcon nbellScaled = new ImageIcon(newNImage);
      notificationButton.setIcon(nbellScaled);

      /*bellrings = new ImageIcon("notificationRings.gif");
      Image reImage = image.getImage();
      Image newImage = reImage.getScaledInstance(notificationButton.getWidth(), notificationButton.getHeight(), Image.SCALE_SMOOTH);
      ImageIcon bellringsScaled = new ImageIcon(newImage);*/

      //File file

      
      welcomeLabel = new JLabel("Welcome "+user.getUsername());
      welcomeLabel.setBounds(30,20,300,50);
      welcomeLabel.setFont(font18);
      welcomeLabel.setForeground(lightOrange);

      /*un=user;
      up=pass;
      fn=fullName;
      em=email;
      pn=phoneNo;*/

      un = user.getUsername();
      fn = user.getFullName();
      em = user.getEmail();
      pn = user.getPhone();             

      northPanel.add(profile);
      northPanel.add(welcomeLabel);
      northPanel.add(northShowCase);
      northPanel.add(notificationButton);

      westPanel.add(b1);
      westPanel.add(b2);
      westPanel.add(b3);
      westPanel.add(westShowCase);

      centerPanel.add(cImagepanel,BorderLayout.CENTER);
      centerPanel.add(cPanel,BorderLayout.NORTH);
      //centerPanel.add(c2Scroll,BorderLayout.CENTER);
      centerPanelComponents();
      
      frame.add(northPanel, BorderLayout.NORTH);
      frame.add(westPanel, BorderLayout.WEST);
      frame.add(centerPanel, BorderLayout.CENTER);

      frame.setSize(920,620);
      frame.getContentPane().setBackground(backgroundColor);
      frame.setLocationRelativeTo(null);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //frame.setLayout(null);
      frame.setVisible(true);
      frame.revalidate();
      frame.repaint();
      frame.setResizable(false);

    }

    void centerPanelComponents()
    {
      fullNameField = new JTextField(user.getFullName());
      fullNameField.setBounds(30,10,150,40);
      fullNameField.setFocusable(false);
      fullNameField.setEditable(false);
      fullNameField.setBackground(backgroundColor);
      fullNameField.setForeground(lightOrange);
      fullNameField.setFont(new Font("Arial",Font.BOLD,14));

      emailField = new JTextField(user.getEmail());
      emailField.setBounds(240,10,160,40);
      emailField.setFocusable(false);
      emailField.setEditable(false);
      emailField.setBackground(backgroundColor);
      emailField.setForeground(lightOrange);
      emailField.setFont(new Font("Arial",Font.BOLD,14));

      phoneNoField = new JTextField(user.getPhone());
      phoneNoField.setBounds(460,10,150,40);
      phoneNoField.setFocusable(false);
      phoneNoField.setEditable(false);
      phoneNoField.setBackground(backgroundColor);
      phoneNoField.setForeground(lightOrange);
      phoneNoField.setFont(new Font("Arial",Font.BOLD,14));

      fullNameLabel = new JLabel("Full Name");
      fullNameLabel.setBounds(75,50,115,20);
      fullNameLabel.setForeground(new Color(34, 139, 34));
      fullNameLabel.setFont(new Font("Arial",Font.ITALIC,12));

      emailLabel = new JLabel("Email Address");
      emailLabel.setBounds(285,50,115,20);
      emailLabel.setForeground(new Color(34, 139, 34));
      emailLabel.setFont(new Font("Arial",Font.ITALIC,12));

      phoneNoLabe = new JLabel("Contact NO.");
      phoneNoLabe.setBounds(500,50,115,20);
      phoneNoLabe.setForeground(new Color(34, 139, 34));
      phoneNoLabe.setFont(new Font("Arial",Font.ITALIC,12));

      rentedButton = new JButton("Rented");
      rentedButton.setBounds(10,160,120,30);
      rentedButton.addActionListener(this);
      rentedButton.setFocusable(false);
      rentedButton.setBackground(buttonColor);
      //rentedButton.setBorder(null);

      listedButton = new JButton("Listed");
      listedButton.setBounds(180,160,120,30);
      listedButton.addActionListener(this);
      listedButton.setFocusable(false);
      listedButton.setBackground(buttonColor);
      //listedButton.setBorder(null);

      editButton = new JButton("Edit");
      editButton.setBounds(350,160,120,30);
      editButton.addActionListener(this);
      editButton.setFocusable(false);
      editButton.setBackground(profileButtonColor);
      editButton.setForeground(Color.WHITE);
      //editButton.setBorder(null);

      deleteButton = new JButton("Delete");
      deleteButton.setBounds(510,160,120,30);
      deleteButton.addActionListener(this);
      deleteButton.setFocusable(false);
      deleteButton.setBackground(Color.RED);
      //deleteButton.setBorder(null);

      cPanel.add(fullNameField);
      cPanel.add(emailField); 
      cPanel.add(phoneNoField); 
      cPanel.add(fullNameLabel); 
      cPanel.add(emailLabel); 
      cPanel.add(phoneNoLabe); 
      cPanel.add(rentedButton); 
      cPanel.add(listedButton); 
      cPanel.add(editButton); 
      cPanel.add(deleteButton);     
    }

    void centerPanel2ndComponents()
    {
        listedRent = rentList.returnAllRents();

        listedEditButtons = new JButton[listedRent.length];
        listedDeleteButton = new JButton[listedRent.length];
        listedSaveButton = new JButton[listedRent.length];
        listedCancelButton = new JButton[listedRent.length];
        modelArray = new JTextField[listedRent.length];
        capacityArray = new JTextField[listedRent.length];
        priceArray = new JTextField[listedRent.length];
        periodArray = new JTextField[listedRent.length];
        areaArray = new JTextField[listedRent.length];
        deliveryArray = new JTextField[listedRent.length];
        capacityBoxArray = new JComboBox[listedRent.length];
        periodBoxArray = new JComboBox[listedRent.length];
        areaBoxArray = new JComboBox[listedRent.length];
        deliveryBoxArray = new JComboBox[listedRent.length];

        c2ndPanel.removeAll();
        int check = 0;

        for(int i = 0; i<listedRent.length;i++)
        {
            if(listedRent[i]!=null)
            {
                if(listedRent[i].getUsername().equals(user.getUsername()))
                {
                    listedEditButtons[i] = listedEditButtonsReturn();
                    listedDeleteButton[i] = listedDeleteButtonsReturn();
                    listedSaveButton[i] = listedSaveButtonsReturn();
                    listedCancelButton[i] = listedCancelButtonsReturn();
                      modelArray[i] = returnModelField(); 
                      capacityArray[i] = returnCapacityField();
                      priceArray[i] = returnPriceField();
                      periodArray[i] = returnPeriodField();
                      areaArray[i] = returnAreaField();
                      deliveryArray[i] = returnDeliveryField();
                      capacityBoxArray[i] = returnCapacityBox();
                      periodBoxArray[i] = returnPeriodBox();
                      areaBoxArray[i] =  returnAreaBox();
                      deliveryBoxArray[i] = returnDeliveryBox();

                    if(listedEditButtons[i]==null)
                        {System.out.println("couldint add button!");}
                    c2ndPanel.add(listedRentsAdding(listedRent[i],listedEditButtons[i],listedDeleteButton[i],listedSaveButton[i],listedCancelButton[i]
                                                    ,modelArray[i],capacityArray[i],periodArray[i],priceArray[i],areaArray[i],deliveryArray[i]
                                                    ,capacityBoxArray[i],periodBoxArray[i] ,areaBoxArray[i],deliveryBoxArray[i]));
                    System.out.println("adding"+listedRent[i].getModel());
                    check++;
                }
            }
        }
        if(check==0)
        {
            JLabel noAd = new JLabel("You haven't yet Listed any Rent");
            noAd.setSize(300,100);
            noAd.setFont(new Font("Arial",Font.BOLD,18));
            noAd.setForeground(Color.RED);
            c2ndPanel.add(noAd);
        }   
    }

    void centerPanel3rdComponents()
    {
        //620,290

        c3rdPanel.removeAll();

        Font font14BOLD = new Font("Arial",Font.BOLD,14);

           editFNLabel = new JLabel("Full Name");
           editFNLabel.setBounds(10,10,100,30);
           editFNLabel.setFont(font14BOLD);
           editFNLabel.setForeground(new Color(34, 139, 34));

           editEALabel = new JLabel("EMAIL");
           editEALabel.setBounds(170,10,100,30);
           editEALabel.setFont(font14BOLD);
           editEALabel.setForeground(new Color(34, 139, 34));

           editPNLabel = new JLabel("CONTACT");
           editPNLabel.setBounds(330,10,100,30);
           editPNLabel.setFont(font14BOLD);
           editPNLabel.setForeground(new Color(34, 139, 34));

           editFNField = new JTextField();
           editFNField.setBounds(10,50,150,30);
           editFNField.setFont(font12);

           editEAField = new JTextField();
           editEAField.setBounds(170,50,150,30);
           editEAField.setFont(font12);

           editPNField = new JTextField();
           editPNField.setBounds(330,50,150,30);
           editPNField.setFont(font12);

           editSubmitButton = new JButton("Submit");
           editSubmitButton.setBounds(490,15,100,40);
           editSubmitButton.addActionListener(this);
           editSubmitButton.setBackground(lightOrange);
           editSubmitButton.setForeground(Color.WHITE);
           editSubmitButton.setFont(new Font("Arial",Font.BOLD,14));
           editSubmitButton.setFocusable(false);

           c3rdPanel.add(editFNLabel);
           c3rdPanel.add(editEALabel);
           c3rdPanel.add(editPNLabel);
           c3rdPanel.add(editFNField);
           c3rdPanel.add(editEAField);
           c3rdPanel.add(editPNField);
           c3rdPanel.add(editSubmitButton);
    }

    void centerPanel4thComponents()
    {
        //620,290
        boolean flag = false;
        notifications = nList.returnAllNotification();
        rows = new String[notifications.length][notifications.length];

        try{
            for(int i = notifications.length-1; i>=0;i--)
        {
            if(notifications[i]!=null)
            {

              if(user.getUsername().equals(notifications[i].getNotificationFrom()))
              {


                rows[i][0]=notifications[i].getNotificationFrom();
                rows[i][1]=notifications[i].getNotification();
                rows[i][2]=notifications[i].getNotificationTo();
                rows[i][3]=notifications[i].getStatus();
                flag = true;    
              }
                
            }
        }
        if(flag==false)
            {
                rows[1][1]="No new Notification";
            }
    }catch(NullPointerException ex)
    {
        System.out.println(ex);
    }

        collum = new String[]{"From","NOTIFICATION","TO","Status"};
        offerTable = new JTable(rows,collum);
        oTS = new JScrollPane(offerTable);
        c4thPanel.add(oTS,BorderLayout.CENTER);
        TableColumnModel columnModel = offerTable.getColumnModel();
        TableColumn columnObject = columnModel.getColumn(1);
        columnObject.setPreferredWidth(300);
    }

    JPanel listedRentsAdding(Rent r,JButton eButton,JButton dButton,JButton sButton,JButton cButton,JTextField model,JTextField capacity,JTextField period,
                      JTextField price,JTextField area,JTextField delivery,JComboBox cBox,JComboBox pBox,JComboBox aBox,JComboBox dBox)
    {
        JPanel tempListPanel = new JPanel(null);
        tempListPanel.setPreferredSize(new Dimension(520,200));
        //tempListPanel.setBounds(5,5,600,200);
        tempListPanel.setLayout(null);

        JLabel carImage = new JLabel();
        carImage.setBounds(0,0,120,200);
        ImageIcon image = new ImageIcon(r.getPicturePath());
        Image reImage = image.getImage();
        ImageIcon scaledImage = new ImageIcon(reImage.getScaledInstance(carImage.getWidth(),carImage.getHeight(),Image.SCALE_SMOOTH));
        carImage.setIcon(scaledImage);

        
        
        
        JLabel modelLabel = new JLabel("Model:");
        modelLabel.setBounds(125,5,100,20);
        
        model.setText(r.getModel());

        JLabel capacityLabel = new JLabel("Capacity:");
        capacityLabel.setBounds(125,50,100,20);
        
        capacity.setText(r.getCapacity());
        

        
        
        JLabel periodLabel = new JLabel("Rental Period:");
        periodLabel.setBounds(230,5,100,20);
        
        period.setText(r.getPeriod());
        
        

        JLabel areaLabel = new JLabel("Car Is In:");
        areaLabel.setBounds(230,50,100,20);
        
        area.setText(r.getArea());
        

        JLabel priceLabel = new JLabel("Rental Price:");
        priceLabel.setBounds(335,5,100,20);
        
        price.setText(r.getPrice());

       JLabel deliveryLabel = new JLabel("Car Can Be:");
        deliveryLabel.setBounds(335,50,100,20);
        
        delivery.setText(r.getDelivery());
             
        

        //have to add edit and delete button;;
        eButton.setBounds(440,10,80,30);
        eButton.setVisible(true);
        dButton.setBounds(440,50,80,30);
        dButton.setVisible(true);

        sButton.setBounds(440,10,80,30);
        sButton.setVisible(false);
        cButton.setBounds(440,50,80,30);
        cButton.setVisible(false);

        tempListPanel.add(carImage);
        tempListPanel.add(modelLabel);
        tempListPanel.add(model);
        tempListPanel.add(capacity);
        tempListPanel.add(capacityLabel);
        tempListPanel.add(price);
        tempListPanel.add(priceLabel);
        tempListPanel.add(period);
        tempListPanel.add(periodLabel);
        tempListPanel.add(area);
        tempListPanel.add(areaLabel);
        tempListPanel.add(delivery);
        tempListPanel.add(deliveryLabel);
        tempListPanel.add(cBox);
        tempListPanel.add(pBox);
        tempListPanel.add(aBox);
        tempListPanel.add(dBox);
        /*tempListPanel(modelLabel);
        tempListPanel(modelLabel);*/
        tempListPanel.add(eButton);
        tempListPanel.add(dButton);
        tempListPanel.add(sButton);
        tempListPanel.add(cButton);

        return tempListPanel;

    }

    JButton listedEditButtonsReturn()
    {
        JButton temButton = new JButton ("Update");
        //temButton.setSize(80,30);
        temButton.addActionListener(this);
        temButton.setFocusable(false);
        temButton.setBackground(profileButtonColor);
        temButton.setForeground(Color.WHITE);
        
        return temButton;
    }
    JButton listedDeleteButtonsReturn()
    {
        JButton temButton = new JButton ("Delete");
        //temButton.setBounds(305,50,80,30);
        temButton.addActionListener(this);
        temButton.setFocusable(false);
        temButton.setBackground(Color.RED);

        return temButton;
    }
    JButton listedSaveButtonsReturn()
    {
        JButton temButton = new JButton ("Save");
        //temButton.setSize(80,30);
        temButton.addActionListener(this);
        temButton.setFocusable(false);
        temButton.setBackground(profileButtonColor);
        temButton.setForeground(Color.WHITE);
        
        return temButton;
    }
    JButton listedCancelButtonsReturn()
    {
        JButton temButton = new JButton ("Cancel");
        //temButton.setBounds(305,50,80,30);
        temButton.addActionListener(this);
        temButton.setFocusable(false);
        temButton.setBackground(Color.RED);

        return temButton;
    }
    JTextField returnModelField()
    {
        JTextField modelField = new JTextField();
        modelField.setBounds(125,25,100,20);
        modelField.setEditable(false);

        return modelField;
    }
    JTextField returnCapacityField()
    {
        JTextField capacityField = new JTextField();
        capacityField.setBounds(125,70,100,20);
        capacityField.setEditable(false);

        return capacityField;
    }
    JTextField returnPeriodField()
    {
        JTextField periodField = new JTextField();
        periodField.setBounds(230,25,100,20);
        periodField.setEditable(false);

        return periodField;
    }
    JTextField returnPriceField()
    {
        JTextField priceField = new JTextField();
        priceField.setBounds(335,25,100,20);
        priceField.setEditable(false);

        return priceField;
    }
    JTextField returnAreaField()
    {
        JTextField areaField = new JTextField();
        areaField.setBounds(230,70,100,20);
        areaField.setEditable(false);

        return areaField;
    }
    JTextField returnDeliveryField()
    {
        JTextField deliveryField = new JTextField();
        deliveryField.setBounds(335,70,100,20);
        deliveryField.setEditable(false);

        return deliveryField;
    }

    JComboBox returnCapacityBox()
    {
        JComboBox capacityBox = new JComboBox(cap);
        capacityBox.setBounds(125,70,100,20);
        capacityBox.setVisible(false);

        return capacityBox;
    }
    JComboBox returnPeriodBox()
    {
        JComboBox periodBox = new JComboBox(per);
        periodBox.setBounds(230,25,100,20);
        periodBox.setVisible(false);

        return periodBox;
    }
    JComboBox returnAreaBox()
    {
        JComboBox areaBox = new JComboBox(ar);
        areaBox.setBounds(230,70,100,20);
        areaBox.setVisible(false);

        return areaBox;
    }
    JComboBox returnDeliveryBox()
    {
        JComboBox deliveryBox = new JComboBox(del);
        deliveryBox.setBounds(335,70,100,20);
        deliveryBox.setVisible(false);

        return deliveryBox;
    }


    public void actionPerformed(ActionEvent e)
    {
    try{

        if(e.getSource().equals(b1)) //veiw list of rent
        {
            //dash board to renters frame
            new RentInventoryGUI(user,userList,rentList,nList);
            frame.dispose();
        }
        if(e.getSource().equals(b2)) // to add new rent
        {
            //dash board to rent givers frame
            new AddingRent(user,userList,rentList,nList);
            frame.dispose();
        }
        if(e.getSource().equals(b3)) //logout
        {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure?", "Delete This Rent", JOptionPane.YES_NO_OPTION);
            if(response==JOptionPane.YES_OPTION)
            {
                new Login(userList,rentList,nList);
                frame.dispose();
            }
        }
        if(e.getSource().equals(profile)) // view profile
        {
            cImagepanel.setVisible(false);
            cPanel.setVisible(true);
        }
        if(e.getSource().equals(notificationButton)) //notification
            {
                new NotificationFrame(user,userList,rentList,nList);
                System.out.println("click");
            }

        if(e.getSource().equals(rentedButton))
        {
            centerPanel4thComponents();
            c2Scroll.setVisible(false);
            c3rdPanel.setVisible(false);
            
            c4thPanel.setVisible(true);
            c4thPanel.revalidate();
            c4thPanel.repaint();
            centerPanel.add(c4thPanel,BorderLayout.CENTER);
            centerPanel.revalidate();
            centerPanel.repaint();
        }

        if(e.getSource().equals(listedButton)) // to see listed rents
        {
            c3rdPanel.setVisible(false);
            c4thPanel.setVisible(false);
            //c2ndPanel.setVisible(true);
            c2Scroll.setVisible(true);
            
            centerPanel2ndComponents();
            c2ndPanel.revalidate();
            c2ndPanel.repaint();
            centerPanel.add(c2Scroll,BorderLayout.CENTER);
            centerPanel.revalidate();
            centerPanel.repaint();

            
            frame.revalidate();
            frame.repaint();
            
        }
        if(e.getSource().equals(editButton)) //to edit profile
        {
            centerPanel3rdComponents();
            c2Scroll.setVisible(false);
            c4thPanel.setVisible(false);
            //c2ndPanel.setVisible(false);
            centerPanel.add(c3rdPanel,BorderLayout.CENTER);
            c3rdPanel.setVisible(true);
            c3rdPanel.revalidate();
            c3rdPanel.repaint();
            centerPanel.revalidate();
            centerPanel.repaint();
        }

        if(e.getSource().equals(editSubmitButton)) // to submit edit profile
        {
          int response = JOptionPane.showConfirmDialog(null, "Are you sure?", "Update Profile", JOptionPane.YES_NO_OPTION);
          if(response==JOptionPane.YES_OPTION)
          {
            String fullname = editFNField.getText();
            String email = editEAField.getText();
            String contact = editPNField.getText();

            boolean flag = userList.updateProfile(user,fullname,email,contact);

            if(flag)
            {
                showMessageDialog(null,"Your Profile is Updated!");
                userList.updateUsersFile();
                //centerPanel.removeAll();
                //centerPanel.add(cPanel,BorderLayout.NORTH);
                cPanel.removeAll();
                centerPanelComponents();
                cPanel.setVisible(true);
                cPanel.revalidate();
                cPanel.repaint();
                //System.out.println("Profile Update Successfull\n"+user.getFullName()+"\n"+user.getEmail()+"\n"+user.getPhone());
            }else
            {
                showMessageDialog(null,"Not Everything is Filled!");
                //System.out.println("Couldn't update!");
            }
          }
        }

        if(e.getSource().equals(deleteButton)) // to delete account 
        {
            int response = JOptionPane.showConfirmDialog(null, "Are you sure?", "Delete Profile", JOptionPane.YES_NO_OPTION);
             if(response==JOptionPane.YES_OPTION)
             {
                boolean flag = userList.delete(user.getUsername());
                if(flag)
                {
                    rentList.accDelete(user.getUsername());
                    userList.updateUsersFile();
                    rentList.updateRentsFile();
                    showMessageDialog(null,"Your Account and its data has Successfully Deleted!");
                    new Login(userList,rentList,nList);
                    frame.dispose();
                }else{
                    showMessageDialog(null,"Something went wrong!");
                }
             }
        }

        for(int i = 0; i<listedDeleteButton.length;i++) //for deleting single rent
        {
            if(listedDeleteButton[i]!=null)
            {

                if(e.getSource().equals(listedDeleteButton[i]))
                {
                    int response = JOptionPane.showConfirmDialog(null, "Are you sure?", "Delete This Rent", JOptionPane.YES_NO_OPTION);
                    if(response==JOptionPane.YES_OPTION)
                    {
                        boolean flag = rentList.delete(listedRent[i].getUsername(),listedRent[i].getModel());
                        if(flag)
                        {
                            showMessageDialog(null,"This Rent has Deleted!");
                            rentList.updateRentsFile();
                            centerPanel2ndComponents();
                            c2Scroll.setVisible(true);
                            centerPanel.revalidate();
                            centerPanel.repaint();
                        }
                        else{
                            showMessageDialog(null,"Something went wrong!");
                        }
                    }
                }
            }
        }

        for(int i = 0; i<listedEditButtons.length;i++) //for editing single rent
        {
            if(listedEditButtons[i]!=null)
            {

                if(e.getSource().equals(listedEditButtons[i]))
                {
                    modelArray[i].setEditable(true);
                    capacityArray[i].setVisible(false);
                    periodArray[i].setVisible(false);
                    priceArray[i].setEditable(true);
                    areaArray[i].setVisible(false);
                    deliveryArray[i].setVisible(false);

                    capacityBoxArray[i].setVisible(true);
                    periodBoxArray[i].setVisible(true);
                    areaBoxArray[i].setVisible(true);
                    deliveryBoxArray[i].setVisible(true);

                    listedEditButtons[i].setVisible(false);
                    listedDeleteButton[i].setVisible(false);
                    listedSaveButton[i].setVisible(true);
                    listedCancelButton[i].setVisible(true);

                    centerPanel.revalidate();
                    centerPanel.repaint();
                    
                }
            }
        }

        for(int i = 0; i<listedSaveButton.length;i++) // to save edit rent
        {
            if(listedSaveButton[i]!=null)
            {

                if(e.getSource().equals(listedSaveButton[i]))
                {
                  int response = JOptionPane.showConfirmDialog(null, "Are you sure?", "Delete This Rent", JOptionPane.YES_NO_OPTION);
                  if(response==JOptionPane.YES_OPTION)
                  {
                    String tempModel = modelArray[i].getText();
                    String tempPrice = priceArray[i].getText();

                    String tempcap = capacityBoxArray[i].getSelectedItem().toString();
                    String tempPer = periodBoxArray[i].getSelectedItem().toString();
                    String tempArea = areaBoxArray[i].getSelectedItem().toString();
                    String tempDel = deliveryBoxArray[i].getSelectedItem().toString();
                    
                    boolean flag = rentList.updateRents(listedRent[i] ,tempModel,tempcap,tempPer,tempPrice,tempArea,tempDel);

                    if(flag)
                        {
                            showMessageDialog(null,"This Rent has Updated!");
                            rentList.updateRentsFile();
                            centerPanel2ndComponents();
                            c2Scroll.setVisible(true);
                            centerPanel.revalidate();
                            centerPanel.repaint();
                        }
                        else{
                            showMessageDialog(null,"Something went wrong!");
                        }                   
                   }
                }
            }
        }

        for(int i = 0; i<listedCancelButton.length;i++) //cancel editing
        {
            if(listedCancelButton[i]!=null)
            {

                if(e.getSource().equals(listedCancelButton[i]))
                {
                    modelArray[i].setEditable(false);
                    capacityArray[i].setVisible(true);
                    periodArray[i].setVisible(true);
                    priceArray[i].setEditable(false);
                    areaArray[i].setVisible(true);
                    deliveryArray[i].setVisible(true);

                    capacityBoxArray[i].setVisible(false);
                    periodBoxArray[i].setVisible(false);
                    areaBoxArray[i].setVisible(false);
                    deliveryBoxArray[i].setVisible(false);

                    listedEditButtons[i].setVisible(true);
                    listedDeleteButton[i].setVisible(true);
                    listedSaveButton[i].setVisible(false);
                    listedCancelButton[i].setVisible(false);

                    centerPanel.revalidate();
                    centerPanel.repaint();
                    
                }
            }
        }

        


        
    }catch(NullPointerException ex)
            {
                System.out.println(ex);
            }catch(Exception ex)
            {
                System.out.println(ex);
            }
    }

    public static void main(String[]error)
    {
        //new DashBoard("userNameIFTI","pass","fullName","email","phoneNo");
    }
}