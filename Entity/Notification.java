package Entity;


//import EntityList.*;
//import data.*;
//import GUI.*;

import java.lang.*;
import java.util.*;

public class Notification
{
	private String notificationFrom;
	private String notificationTo;
	private String notification;
	private String status;

	public Notification(String notificationFrom,String notificationTo,String notification,String status)
	{
		this.notificationFrom = notificationFrom;
		this.notificationTo = notificationTo;
		this.notification = notification;
		this.status = status;
	}

	public void setNotificationFrom(String notificationFrom)
	{
		this.notificationFrom = notificationFrom;
	}

	public void setNotificationTo(String notificationTo)
	{
		this.notificationTo = notificationTo;
	}

	public void setNotification(String notification)
	{
		this.notification = notification;
	}

	public void setStatus(String status)
	{
		this.status = status;
	}

	public String getNotificationFrom()
	{
       return notificationFrom;
	}
    public String getNotificationTo()
    {
       return notificationTo;
    }
    public String getNotification()
    {
       return notification;
    }
    public String getStatus()
    {
    	return status;
    }

    public void showAll()
    {
    	System.out.println(notificationFrom+"\n"+
                           notificationTo+"\n"+
                           notification+"\n"+
                            status);
    }
}