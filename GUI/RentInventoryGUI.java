package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import javax.swing.border.*;
import javax.imageio.*;
import java.awt.event.*;
import java.util.*;
import static javax.swing.JOptionPane.*;


public class RentInventoryGUI implements ActionListener
{
	  private User user;
    private UserList userList;
    private RentList rentList;
    private NotificationList nList;
    private Rent rents[];

	JFrame frame = new JFrame("Rent List Page");
	JPanel mainPanel,northPanel,westPanel,eastPanel;
	JLabel label,imageLabel;
	JButton cb,fb,sb,backButton;//bookNowButton; //button,
	JTextField textField,userNameField,modelField,capacityField,priceField,periodField,areaField,deliveryField,descriptionField,phoneNOField;
	JTextField modelSearchField;
	JComboBox <String> periodSearchBox,areaSearchBox;
	JScrollPane scrollPane,scrollPane2;
	JButton detailsButtons[];
	JButton bookButtons[];
	String ar[]=new String[]{"Dhaka","Barishal","Sylhet","Rajshahi","Mymensingh","Chittagong","Khulna","Rongpur"};
	String per[]= new String[]{"Daily","Weekly","Monthly","Yearly"};
    private String un,up,fn,em,pn;

	Font font16 = new Font("Times New Roman",Font.BOLD,16);
	Font font18 = new Font("Times New Roman",Font.BOLD,18);
	Font font22 = new Font("Times New Roman",Font.BOLD,22);

	Color lightOrange = new Color(255, 165, 0);

	RentInventoryGUI(User user,UserList userList,RentList rentList,NotificationList nList) //Constructor
	{
	  this.user = user;
      this.userList = userList;
      this.rentList = rentList;
      this.nList =  nList;

	  un = user.getUsername();
      fn = user.getFullName();
      em = user.getEmail();
      pn = user.getPhone(); 

      rents = rentList.returnAllRents();
      detailsButtons = new JButton[rents.length];
      bookButtons = new JButton[rents.length];

		//Initializing Back Button
		backButton = new JButton("Back");
		backButton.setBounds(20,660,100,50);
		backButton.setBackground(Color.WHITE);
		backButton.addActionListener(this);
		backButton.setFocusable(false);

		//Main panel where all ads will be displayed
		mainPanel = new JPanel();
		mainPanel.setPreferredSize(new Dimension(620,2070));
		//mainPanel.setSize(620,420);
		mainPanel.setBackground(Color.WHITE);
		//mainPanel.setLayout(new GridLayout(5,0,5,5));
		mainPanel.setLayout(new GridLayout(0,1, 5, 5));
		//mainPanel.setLayout(new BoxLayout(mainPanel,BoxLayout.Y_AXIS));
          
    
        //North panel where the title will be shown
		northPanel = new JPanel();
		northPanel.setPreferredSize(new Dimension(620, 40));
		//northPanel.setSize(620,420);
		northPanel.setBackground(new Color(0,0,0));
		northPanel.setLayout(null);

		JLabel title = new JLabel("List  Of  Cars  For  Rent");
        title.setBounds(390,10,300,30);
        title.setFont(font22);
        title.setForeground(Color.WHITE);
        northPanel.add(title);


		//South panel no use
		/*JPanel southPanel = new JPanel();
		southPanel.setPreferredSize(new Dimension(620, 40));
		//southPanel.setSize(620,420);
		southPanel.setBackground(Color.BLACK);*/

		//West panel where user can filter and search
	    westPanel = new JPanel();
		westPanel.setPreferredSize(new Dimension(280, 420));
		//westPanel.setSize(620,420);
		westPanel.setBackground(new Color(0,0,0));
		westPanel.setLayout(null);

		//East panel no use
		eastPanel = new JPanel();
		eastPanel.setPreferredSize(new Dimension(280, 420));
		//eastPanel.setSize(620,420);
		eastPanel.setBackground(Color.WHITE);
		eastPanel.setLayout(null);

        //for adding all ads in one panel
        mainPanelComponents();

        //adding westpanel components
	    westPanel.add(westPanelComponents());
	    westPanel.add(westPanel2ndPartComponents());
	    westPanel.add(backButton);

		
		scrollPane = new JScrollPane(mainPanel, ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
		//scrollPane.getVerticalScrollBar().setVisible(true); //_ALWAYS
		
		frame.getContentPane().add(scrollPane,BorderLayout.CENTER);
		frame.add(northPanel,BorderLayout.NORTH);
		//frame.add(southPanel,BorderLayout.SOUTH);
		frame.add(westPanel,BorderLayout.WEST);
		frame.add(eastPanel,BorderLayout.EAST);
		//frame.add(panel);
		frame.revalidate();
        frame.repaint();

        frame.setSize(1050,800);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//frame.setLayout(new BorderLayout());
		frame.setVisible(true);
		
		
	}

	void mainPanelComponents()
	{
		try{
			for(int i = rents.length-1; i>=0; i--)
		{
			if(rents[i]!=null)
			{

			detailsButtons[i]=returnButton();
			System.out.println("Adding: " + rents[i]);
			mainPanel.add(addingList(rents[i],detailsButtons[i]));
			bookButtons[i]=returnBookButton();
			}
		}
	        }catch(Exception e)
	        {
	        	System.out.println(e);
	        }
	}
	JPanel addingList(Rent r,JButton button)
	{
		JPanel listPanel = new JPanel();
		listPanel.setBackground(Color.WHITE);
		//listPanel.setSize(400,200);
		listPanel.setPreferredSize(new Dimension(400,200));
		listPanel.setLayout(null);

		JLabel pictureLabel = new JLabel();
		pictureLabel.setBounds(0,0,150,150);
		String s = r.getPicturePath();
		ImageIcon image = new ImageIcon(s);
		Image reImage = image.getImage();
        Image newImage = reImage.getScaledInstance(pictureLabel.getWidth(), pictureLabel.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon scaledImage = new ImageIcon(newImage);
		pictureLabel.setIcon(scaledImage);

		JTextField modelLabel = new JTextField("Model: "+r.getModel());
		modelLabel.setBounds(160,10,200,30);
		modelLabel.setEditable(false);
		modelLabel.setFocusable(false);
		modelLabel.setFont(font18);
		modelLabel.setBackground(Color.WHITE);
		modelLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(150, 0, 255)));

		JTextField periodLabel = new JTextField("Rental Perid: "+r.getPeriod());
		periodLabel.setBounds(160,50,200,30);
		periodLabel.setEditable(false);
		periodLabel.setFocusable(false);
		periodLabel.setFont(font18);
		periodLabel.setBackground(Color.WHITE);
		periodLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(150, 0, 255)));

		JTextField priceLabel = new JTextField("Rental Price: "+r.getPrice());
		priceLabel.setBounds(160,90,200,30);
		priceLabel.setEditable(false);
		priceLabel.setFocusable(false);
		priceLabel.setFont(font18);
		priceLabel.setBackground(Color.WHITE);
		priceLabel.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(150, 0, 255)));

		button.setBounds(160,120,100,30);
		
		listPanel.add(pictureLabel);
		listPanel.add(modelLabel);
		listPanel.add(periodLabel);
		listPanel.add(priceLabel);
		listPanel.add(button);
		return listPanel;
	}

	JButton returnButton()
	{
		JButton button = new JButton("View details");
        button.setSize(100,30);
        button.setFocusable(false);
        button.addActionListener(this);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        return button;
	}

	JPanel westPanelComponents()
	{
		JPanel wListPanel = new JPanel();
		wListPanel.setBounds(5,5,270,410);
		wListPanel.setLayout(null);
		wListPanel.setBackground(new Color(64,64,64));
        
        JLabel filterPanel = new JLabel("Filter Panel");
        filterPanel.setBounds(105,20,120,40);
        filterPanel.setFont(font18);
        filterPanel.setForeground(lightOrange);

		modelSearchField = new JTextField();
		modelSearchField.setBounds(105,80,150,30);

		//String ar[]=new String[]{"Dhaka","Barishal","Sylhet","Rajshahi","Mymensingh","Chittagong","Khulna","Rongpur"};
		areaSearchBox = new JComboBox <> (ar);
		areaSearchBox.setBounds(140,140,120,20);

		//String per[]= new String[]{"Daily","Weekly","Monthly","Yearly"};
		periodSearchBox = new JComboBox <> (per);
		periodSearchBox.setBounds(140,180,120,20);

		JLabel ml =  new JLabel("Type Model:");
		ml.setForeground(lightOrange);
		JLabel al =  new JLabel("Choose Area:");
		al.setForeground(lightOrange);
		JLabel pl =  new JLabel("Rental Period:");
		pl.setForeground(lightOrange);
        
		ml.setBounds(10,80,80,30);
		al.setBounds(10,140,120,20);
		pl.setBounds(10,180,120,20);

		cb = new JButton("Clear"); //Clear button
		fb = new JButton("Filter"); //Filter button
		sb = new JButton("Show all"); //Show all button
		cb.setBounds(30,280,80,30); 
		fb.setBounds(165,280,80,30); 
		sb.setBounds(90,330,100,30); 
		cb.addActionListener(this);
		fb.addActionListener(this);
		sb.addActionListener(this);
		cb.setFocusable(false);
		fb.setFocusable(false);
		sb.setFocusable(false);
        
        wListPanel.add(filterPanel);
        wListPanel.add(modelSearchField);
        wListPanel.add(areaSearchBox);
        wListPanel.add(periodSearchBox);
        wListPanel.add(ml);
        wListPanel.add(al);
        wListPanel.add(pl);
        wListPanel.add(cb);
        wListPanel.add(fb);
        wListPanel.add(sb);

		return wListPanel;

	}

	JPanel westPanel2ndPartComponents()
	{
		JPanel wListPanel2 = new JPanel();
		wListPanel2.setBounds(5,420,270,230);
		wListPanel2.setLayout(null);
		wListPanel2.setBackground(new Color(64,64,64));
        
        JLabel myLabel = new JLabel("MY Panel");
        myLabel.setBounds(105,10,130,30);
        myLabel.setFont(font18);
        myLabel.setForeground(new Color(34, 139, 34));

		JTextField myFullNameField = new JTextField();
		myFullNameField.setBounds(10,70,190,30);
		myFullNameField.setEditable(false);
		myFullNameField.setText(fn);
		myFullNameField.setFont(new Font("Times New Roman",Font.PLAIN,14));
		myFullNameField.setForeground(lightOrange);
		myFullNameField.setBackground(new Color(64,64,64));

		JTextField myUserNameField = new JTextField();
		myUserNameField.setBounds(10,110,190,30);
		myUserNameField.setEditable(false);
		myUserNameField.setText(un);
		myUserNameField.setFont(new Font("Times New Roman",Font.PLAIN,14));
		myUserNameField.setForeground(lightOrange);
		myUserNameField.setBackground(new Color(64,64,64));

		JTextField myEmailField = new JTextField();
		myEmailField.setBounds(10,150,190,30);
		myEmailField.setEditable(false);
		myEmailField.setText(em);
		myEmailField.setFont(new Font("Times New Roman",Font.PLAIN,14));
		myEmailField.setForeground(lightOrange);
		myEmailField.setBackground(new Color(64,64,64));

		JTextField myPhoneNoField = new JTextField();
		myPhoneNoField.setBounds(10,190,190,30);
		myPhoneNoField.setEditable(false);
		myPhoneNoField.setText(pn);
		myPhoneNoField.setFont(new Font("Times New Roman",Font.PLAIN,14));
		myPhoneNoField.setForeground(lightOrange);
		myPhoneNoField.setBackground(new Color(64,64,64));

		wListPanel2.add(myLabel);
		wListPanel2.add(myFullNameField);
		wListPanel2.add(myUserNameField);
		wListPanel2.add(myEmailField);
		wListPanel2.add(myPhoneNoField);

		return wListPanel2;
	}

	JPanel eastPanelComponents()
	{
		JPanel eListPanel = new JPanel();
		eListPanel.setBounds(0,0,280,655);
		eListPanel.setLayout(null);
		eListPanel.setBackground(Color.WHITE);

		imageLabel = new JLabel();
		imageLabel.setBounds(30,20,200,150);

		modelField=new JTextField();
		modelField.setBounds(10,180,260,45);
		modelField.setEditable(false);
		modelField.setFocusable(false);
		modelField.setFont(font16);
		modelField.setBackground(Color.WHITE);
		modelField.setBorder(null);

		userNameField = new JTextField();
		userNameField.setBounds(10,450,260,45);//480
		userNameField.setEditable(false);
		userNameField.setFocusable(false);
        userNameField.setFont(font16);
        userNameField.setBackground(Color.WHITE);
        userNameField.setBorder(null);

		phoneNOField = new JTextField();
		phoneNOField.setBounds(10,495,260,45);//530
		phoneNOField.setEditable(false);
		phoneNOField.setFocusable(false);
        phoneNOField.setFont(font16);
        phoneNOField.setBackground(Color.WHITE);
        phoneNOField.setBorder(null);

		capacityField = new JTextField();
		capacityField.setBounds(10,315,260,45);
		capacityField.setEditable(false);
		capacityField.setFocusable(false);
        capacityField.setFont(font16);
        capacityField.setBackground(Color.WHITE);
        capacityField.setBorder(null);

		priceField = new JTextField();
		priceField.setBounds(10,360,260,45);
		priceField.setEditable(false);
		priceField.setFocusable(false);
        priceField.setFont(font16);
        priceField.setBackground(Color.WHITE);
        priceField.setBorder(null);

		deliveryField = new JTextField();
		deliveryField.setBounds(10,405,260,45);
		deliveryField.setEditable(false);
		deliveryField.setFocusable(false);
        deliveryField.setFont(font16);
        deliveryField.setBackground(Color.WHITE);
        deliveryField.setBorder(null);

	    /*deliveryField = new JTextField();
	    deliveryField.setBounds(10,225,260,45);
		deliveryField.setEditable(false);
		deliveryField.setFocusable(false);
        deliveryField.setFont(font16);
        deliveryField.setBackground(Color.WHITE);*/

		areaField = new JTextField();
		areaField.setBounds(10,270,260,45);
		areaField.setEditable(false);
		areaField.setFocusable(false);
        areaField.setFont(font16);
        areaField.setBackground(Color.WHITE);
        areaField.setBorder(null);

		/*descriptionField = new JTextField();
		descriptionField.setBounds(10,540,260,115);
		descriptionField.setEditable(false);
		descriptionField.setFocusable(false);
        descriptionField.setFont(font16);
        descriptionField.setBackground(Color.WHITE);*/

        /*bookNowButton = new JButton("Book Now");
        bookNowButton.setBounds(30,670,100,30);
        bookNowButton.addActionListener(this);
        bookNowButton.setBackground(Color.GREEN);
        bookNowButton.setVisible(false);*/
        eListPanel.add(imageLabel);
        eListPanel.add(modelField);
        eListPanel.add(userNameField);
        eListPanel.add(phoneNOField);
        eListPanel.add(capacityField);
        eListPanel.add(priceField);
        //eListPanel.add(periodField);
        eListPanel.add(deliveryField);
        eListPanel.add(areaField);
        //eListPanel.add(descriptionField);

        return eListPanel;
	}

	
	JButton returnBookButton()
	{
	          JButton bookNowButton = new JButton("Book Now");
              bookNowButton.setBounds(30,670,100,30);
              bookNowButton.addActionListener(this);
              bookNowButton.setBackground(Color.GREEN);
              bookNowButton.setVisible(false);
              bookNowButton.setFocusable(false);
              return bookNowButton;	
	}

	//for clearing EastPanel components
	void clearEastPanel()
	{
		eastPanel.removeAll();
	    eastPanel.revalidate();
	    eastPanel.repaint();	
	}



public void actionPerformed(ActionEvent e)
  {
  	for(int i = rents.length-1;i>=0;i--)
  	{
  			if(e.getSource().equals(detailsButtons[i]))
  			{
  				if(rents[i]!=null)
  				{

  				eastPanel.removeAll();
  				eastPanel.add(eastPanelComponents());
  				eastPanel.add(bookButtons[i]);
                User renteesOBJ = userList.search(rents[i].getUsername());

  				userNameField.setText("Rentees Name: "+renteesOBJ.getFullName());
  				modelField.setText("Model Name: "+rents[i].getModel());
  				capacityField.setText("Car Capacity: "+rents[i].getCapacity());
  				priceField.setText("Price per "+rents[i].getPeriod()+": "+rents[i].getPrice()+"BDT");
  				deliveryField.setText("Car can be: "+rents[i].getDelivery());
  				areaField.setText("Car is in: "+rents[i].getArea());
  				phoneNOField.setText("Contact NO. : "+renteesOBJ.getPhone());
  				//deliveryField.setText("Car can be: "+user[i]);

  				ImageIcon image = new ImageIcon(rents[i].getPicturePath());
		        Image reImage = image.getImage();
                Image newImage = reImage.getScaledInstance(imageLabel.getWidth(), imageLabel.getHeight(), Image.SCALE_SMOOTH);
                ImageIcon scaledImage = new ImageIcon(newImage);
                imageLabel.setIcon(scaledImage);

                bookButtons[i].setVisible(true);

                eastPanel.revalidate();
                eastPanel.repaint();
                 
  				}	
  			}
  	}

  	for(int i = rents.length-1;i>=0;i--)
  	{
            if(rents[i]!=null)
            {
  	          if (e.getSource().equals(bookButtons[i])) 
                {
                	if(!user.getUsername().equals(rents[i].getUsername()))
                	{
                     new ConfirmBooking(user,rents[i],userList,rentList,nList);	
                	}else{
                		showMessageDialog(null,"You can't Rent your own car");
                	}
                }
            }
     }   

  	if(e.getSource().equals(fb))
  	{
  		String temModel = modelSearchField.getText();
  		String temArea = areaSearchBox.getSelectedItem().toString();
  		String temPeriod = periodSearchBox.getSelectedItem().toString();
  		mainPanel.removeAll();
  		clearEastPanel();
  		for(int i = rents.length-1;i>=0;i--)
  		{
  				//System.out.println("working 1");
  			if(rents[i]!=null)
  			{ 				
  					//System.out.println("working 2");
  					if(temModel.isEmpty()==true && temArea.equals(rents[i].getArea()) && temPeriod.equals(rents[i].getPeriod()))
  					{
  						detailsButtons[i]=returnButton();
			            System.out.println("Adding: " + rents[i]);
			            mainPanel.add(addingList(rents[i],detailsButtons[i]));
			            bookButtons[i]=returnBookButton();
  						System.out.println("working 1!");
  					}
  					else if(temModel.equals(rents[i].getModel()) && temArea.equals(rents[i].getArea()) && temPeriod.equals(rents[i].getPeriod()))
  					{

  						detailsButtons[i]=returnButton();
			            System.out.println("Adding: " + rents[i]);
			            mainPanel.add(addingList(rents[i],detailsButtons[i]));
			            bookButtons[i]=returnBookButton();
  						System.out.println("working 2!");
  					}
  			}	
  		}
  		
  		frame.revalidate();
        frame.repaint();
  		System.out.println("clicked");

  	}
  	if(e.getSource().equals(sb))
  	{
  		mainPanel.removeAll();
  		mainPanelComponents();
  		clearEastPanel();
  		frame.revalidate();
  		frame.repaint();
  	}
  	if(e.getSource().equals(cb))
  	{
  		clearEastPanel();
  		modelSearchField.setText("");
  	}
  	if(e.getSource().equals(backButton))
  	{
  		new DashBoard(user,userList,rentList,nList);
  		frame.dispose();
  	}
  }


	public static void main(String [] error)
	{
		//new RentInventoryGUI("a","a","a","a","a");
	}
}