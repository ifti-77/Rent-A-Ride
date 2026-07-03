package EntityList;

import Entity.*;
import data.*;
import GUI.*;

import java.lang.*;
import java.util.*;

public class NotificationList
{
	private Notification notifications[];

	public NotificationList(int storage)
	{
        notifications = new Notification[storage];
	}

    public void insert(Notification n)
    {
    	boolean flag = true;

    	for(int i = 0; i<notifications.length; i++)
    	{
    		if(notifications[i]==null)
    		{
    			notifications[i]=n;
    			flag=true;
    			break;
    		}
    	}

    	if(flag)
    	{
    		System.out.println("Notification inserted!");
    	}else{
    		System.out.println("failed to insert");
    	}

    }

    public boolean delete(String message , String from , String to )
    {
    	boolean flag = false;

    	for(int i = 0; i<notifications.length; i++)
    	{
    		if(notifications[i]!=null)
    		{
    			if(notifications[i].getNotificationFrom().equals(from) && notifications[i].getNotificationTo().equals(to)
    			                                                       && notifications[i].getNotification().equals(message))
    			  {
    			  	notifications[i] = null;
    			  	flag = true;
    			  	break;
    			  }                       			                                                      
    		}
        }

        return flag;
    }

    public boolean updateStatus( String message , String from , String to ,String status,String changeTo)
    {
    	boolean flag = false;

    	for(int i = 0; i<notifications.length; i++)
    	{
    		if(notifications[i]!=null)
    		{
    			if(notifications[i].getNotificationFrom().equals(from) && notifications[i].getNotificationTo().equals(to)
    			   && notifications[i].getNotification().equals(message) && notifications[i].getStatus().equals(status))
    			  {
    			  	notifications[i].setStatus(changeTo);
    			  	flag = true;
    			  	break;
    			  }                       			                                                      
    		}
        }

        return flag;
    }

    public void upgradeNotificationFile()
    {
    	DataBase.deleteNotificationsFile();
    	for(int i = 0;i<notifications.length;i++)
    	{
    		if(notifications[i]!=null)
    		{
              DataBase.savingNotificationsToFile(notifications[i]);
    		}
    	}
    }

    public Notification[] returnAllNotification()
    {
        return notifications;
    }
}