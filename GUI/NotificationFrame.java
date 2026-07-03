package GUI;

import Entity.*;
import EntityList.*;
import data.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;
import static javax.swing.JOptionPane.*;

public class NotificationFrame implements ActionListener
{
	private NotificationList nList;
	private UserList userList;
	private RentList rentList;
	private User u;
	private Notification notifications[];

	JFrame frame ;
	JPanel westPanel , eastPanel;
	JTable offerTable , allTable;
	JScrollPane oTS;
    JScrollPane aTS;
	String rows[][];  //= new String[][]{{"row1","row1","row1"},{"row2","row2","row2"},{"row3","row3","row3"}};
	String collum[];  //= new String[]{"collum1","collum2","collum3"};
	JButton accept,decline,offer,accepted,close;
	JLabel offerLabel,acceptedLabel;

	public NotificationFrame(User u,UserList userList,RentList rentList,NotificationList nList)
	{
		this.u = u;
		this.userList = userList;
		this.rentList=rentList;
		this.nList = nList;

		westPanel = new JPanel(new BorderLayout());
		westPanel.setPreferredSize(new Dimension(500,300));
		westPanel.setBackground(new Color(0, 0, 0));

		eastPanel = new JPanel(null);
		eastPanel.setPreferredSize(new Dimension(200,300));
		eastPanel.setBackground(new Color(0, 0, 0));
		
		addingOffers();

		accept = new JButton("accept");
		accept.setBounds(80,50,90,30);
		accept.addActionListener(this);
		accept.setBackground(Color.GREEN);
		accept.setFocusable(false);

		decline = new JButton("Decline");
		decline.setBounds(80,90,90,30);
		decline.addActionListener(this);
		decline.setBackground(Color.RED);
		decline.setFocusable(false);

		offer = new JButton("Offers");
		offer.setBounds(80,130,90,30);
		offer.addActionListener(this);
		offer.setBackground(new Color(0, 153, 204));
		offer.setFocusable(false);

		accepted = new JButton("Accepted");
		accepted.setBounds(80,170,90,30);
		accepted.addActionListener(this);
		accepted.setBackground(new Color(0, 153, 204));
		accepted.setFocusable(false);

		close = new JButton("Close");
		close.setBounds(80,210,90,30);
		close.addActionListener(this);
		close.setBackground(new Color(0, 153, 204));
		close.setFocusable(false);

		offerLabel = new JLabel("Offers Table");
		offerLabel.setBounds(80,10,90,30);
        offerLabel.setVisible(true);
        offerLabel.setForeground(new Color(255, 165, 0));
        offerLabel.setFont(new Font("Arial",Font.BOLD,14));


		acceptedLabel = new JLabel("Accepted Table");
		acceptedLabel.setBounds(60,10,110,30);
		acceptedLabel.setVisible(false);
		acceptedLabel.setForeground(new Color(255, 165, 0));
		acceptedLabel.setFont(new Font("Arial",Font.BOLD,14));


		eastPanel.add(accept);
		eastPanel.add(decline);
		eastPanel.add(offer);
		eastPanel.add(accepted);
		eastPanel.add(offerLabel);
		eastPanel.add(acceptedLabel);
		eastPanel.add(close);

        frame = new JFrame("Notification Frame");
        frame.add(westPanel,BorderLayout.WEST);
        frame.add(eastPanel,BorderLayout.EAST);
		frame.setSize(700,300);
		frame.getContentPane().setBackground(new Color(0, 0, 0));
		frame.setResizable(false);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);

	}

	void addingOffers()
	{
		boolean flag = false;
		notifications = nList.returnAllNotification();
		rows = new String[notifications.length][notifications.length];

		try{
			for(int i = notifications.length-1; i>=0;i--)
		{
			if(notifications[i]!=null)
			{

		      if(u.getUsername().equals(notifications[i].getNotificationTo()))
		      {
		      	if(notifications[i].getStatus().equals("Pending"))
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
		}
	}catch(NullPointerException ex)
	{
		System.out.println(ex);
	}

		collum = new String[]{"From","NOTIFICATION","TO","Status"};
		offerTable = new JTable(rows,collum);
		offerTable.setSize(450,300);
	    oTS = new JScrollPane(offerTable);
		westPanel.add(oTS,BorderLayout.CENTER);
		TableColumnModel columnModel = offerTable.getColumnModel();
        TableColumn columnObject = columnModel.getColumn(1);
        columnObject.setPreferredWidth(300);
        offerTable.revalidate();
	    offerTable.repaint();
	}
	void addingAccepted()
	{
		boolean flag = false;
		notifications = nList.returnAllNotification();

		rows = new String[notifications.length][notifications.length];

		try{
			for(int i = notifications.length-1; i>=0;i--)
		{
			if(notifications[i]!=null)
			{

		      if(u.getUsername().equals(notifications[i].getNotificationTo()))
		      {
		      	if(notifications[i].getStatus().equals("accepted"))
		      	{	
		        rows[i][0]=notifications[i].getNotificationFrom();
                rows[i][1]=notifications[i].getNotification();
                rows[i][2]=notifications[i].getNotificationTo();
                rows[i][3]=notifications[i].getStatus();
                flag=true;	
		      	}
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
		offerTable.setSize(500,300);
	    oTS = new JScrollPane(offerTable);
		westPanel.add(oTS,BorderLayout.CENTER);
		TableColumnModel columnModel = offerTable.getColumnModel();
        TableColumn columnObject = columnModel.getColumn(1);
        columnObject.setPreferredWidth(300);
        offerTable.revalidate();
	    offerTable.repaint();
	}

	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource().equals(accept))
		{
			try{

			int srow = offerTable.getSelectedRow();
			if(srow!=-1)
			{
				Object ofrom = offerTable.getValueAt(srow, 0);
				Object omessage = offerTable.getValueAt(srow, 1);
				Object oto = offerTable.getValueAt(srow, 2);
				Object ostatus = offerTable.getValueAt(srow, 3);

				String from = (String)ofrom;
				String message = (String)omessage;
				String to = (String)oto;
				String status = (String)ostatus;

				boolean flag = nList.updateStatus(message,from,to,status,"accepted");
				if(flag)
				{
					
					nList.upgradeNotificationFile();
					User tempUser = userList.search(from);
					String s ="Now you can Contact Renter Phone: "+tempUser.getPhone()+"/ Email: "+tempUser.getEmail();
					showMessageDialog(null,s);
				}else 
				{
					showMessageDialog(null,"something went wrong!");
				}
			}
			
			}catch(Exception ex)
			{
				showMessageDialog(null,"something went wrong!");
			}
		}

		if(e.getSource().equals(decline))
		{
			try{

			int srow = offerTable.getSelectedRow();
			if(srow!=-1)
			{
				Object ofrom = offerTable.getValueAt(srow, 0);
				Object omessage = offerTable.getValueAt(srow, 1);
				Object oto = offerTable.getValueAt(srow, 2);
				Object ostatus = offerTable.getValueAt(srow, 3);

				String from = (String)ofrom;
				String message = (String)omessage;
				String to = (String)oto;
				String status = (String)ostatus;

				boolean flag = nList.updateStatus(message,from,to,status,"declined");
				if(flag)
				{
					
					nList.upgradeNotificationFile();
					
					String s = "Offer has been Declined";
					showMessageDialog(null,s);
				}else 
				{
					showMessageDialog(null,"something went wrong!");
				}
			}
			}catch(Exception ex)
			{
				showMessageDialog(null,"something went wrong!");
			}
			
		}

		if(e.getSource().equals(offer))
		{
			westPanel.removeAll();
			addingOffers();
			offerLabel.setVisible(true);
			acceptedLabel.setVisible(false);
			accept.setVisible(true);
			decline.setVisible(true);
			westPanel.revalidate();
			westPanel.repaint();
		}
		if(e.getSource().equals(accepted))
		{
			westPanel.removeAll();
			addingAccepted();
			acceptedLabel.setVisible(true);
			offerLabel.setVisible(false);
			accept.setVisible(false);
			decline.setVisible(false);
			westPanel.revalidate();
			westPanel.repaint();
		}

		if(e.getSource().equals(close))
		{
			frame.dispose();
		}

	}
	public static void main(String[]frame)
	{
		/*User u = new User("u","p","f","e","p");
		NotificationList n = new NotificationList(100);
		new NotificationFrame(u,n);*/
	}
}