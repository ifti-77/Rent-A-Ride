package data;

import Entity.*;
import EntityList.*;
import GUI.*;

import java.lang.*;
import java.util.*;
import java.io.*;

 public class DataBase
{
	private int noOfUsers;
	private int noOfRents;
	//private UserList[];
	static File file = new File("data//userinfo.txt");
	static File rentFile;
	DataBase(){};

	DataBase(int noOfUsers)
	{
       
	}

	public static void gettingUsers(UserList uList)
	{
		try{
			if(file.exists())
			{
		           Scanner sc = new Scanner(file);
		           sc.useDelimiter(",");
		           while(sc.hasNext())
		           {
		           	String userName = sc.nextLine();
		           	String password = sc.nextLine();
		           	String fullName = sc.nextLine();
		           	String email = sc.nextLine();
		           	String phone = sc.nextLine();
		           	//System.out.println(userName+","+password+","+fullName+","+email+","+phone);

		           	User user = new User(userName,password,fullName,email,phone);
		           	uList.insert(user);
		           	 if(sc.nextLine().contains("====") && sc.hasNextLine())
		           	 {
		           	 	continue;
		           	 }
		           	 else{
		           	 	break;
		           	 }

		           }
		           sc.close();

			}
		}catch(Exception ex)
		{System.out.println(ex);}
	}

	public static void gettingRents(RentList rList)
	{
        rentFile = new File("data//AllRentalData.txt");
		try{
			if(rentFile.exists())
			{
		           Scanner sc = new Scanner(rentFile);
		           while(sc.hasNext())
		           {
                        String userName = sc.nextLine();
		           	    String model = sc.nextLine();
                        String capacity = sc.nextLine();
                        String price = sc.nextLine();
                        String period = sc.nextLine();
                        String delivery = sc.nextLine();
                        String area = sc.nextLine();
                        String picturePath = sc.nextLine();

                        Rent rents = new Rent( userName, model, capacity, price,  period,  delivery,  area, picturePath);
				        rList.insert(rents);
                        if (sc.nextLine().contains("====") && sc.hasNextLine())
                        {
                        	continue;
                        }else
                        {
                        	break;
                        }
		           }
		           sc.close();
		           
			}else
			{
				System.out.println("File cannot be found!");
			}

		  }catch(Exception ex)
		  {System.out.println(ex);}
	}


	public static void gettingNotifications(NotificationList nList)
	{
        File notificationFile = new File("data//AllNotificationData.txt");
		try{
			if(notificationFile.exists())
			{
		           Scanner sc = new Scanner(notificationFile);
		           while(sc.hasNext())
		           {
                        String from = sc.nextLine();
                        String to = sc.nextLine();
		           	    String message = sc.nextLine();
                        String status = sc.nextLine();

                        Notification n = new Notification( from, to, message, status);
				        nList.insert(n);
                        if (sc.nextLine().contains("====") && sc.hasNextLine())
                        {
                        	continue;
                        }else
                        {
                        	break;
                        }
		           }
		           sc.close();
		           
			}else
			{
				System.out.println("File cannot be found!");
			}

		  }catch(Exception ex)
		  {System.out.println(ex);}
	}



   public static void savingUsersToFile(User u)
   {
   	try{
   	      File userFile = new File("data//userinfo.txt");

   	      if(!userFile.exists())
   	      {
   	         userFile.createNewFile();
   	      }

          FileWriter w = new FileWriter(userFile,true);
          w.write(u.getUsername()+"\n"+u.getPassword()+"\n"+u.getFullName()+"\n"+u.getEmail()+"\n"+u.getPhone()+"\n"+"===="+"\n");
          w.close();
          System.out.println(u.getUsername()+" Saved!");

   	}catch(Exception ex)
   	{
   		System.out.println(ex);
   	}
   }
   public static void deleteUsersFile()
   {
       File userFile = new File("data//userinfo.txt");
       if(userFile.exists())
       {
       	userFile.delete();
       	System.out.println("Users File Succesfully deleted!");
       }else{
       	System.out.println("Couldn't delete!");
       }
   }

   public static void savingRentsToFile(Rent r)
   {
   	try{

   	File rentFile = new File("data//AllRentalData.txt");
   	if(!rentFile.exists())
   	{
   		rentFile.createNewFile();
   	}
   	FileWriter w = new FileWriter(rentFile,true);
   	w.write(r.getUsername() +"\n"+ r.getModel() +"\n"+ r.getCapacity() +"\n"+ r.getPrice() +"\n"+ 
   		    r.getPeriod() +"\n"+ r.getDelivery() +"\n"+ r.getArea() +"\n"+ r.getPicturePath() +"\n"+"===="+"\n");
   	w.close();
   	}catch(IOException ex)
   	{
   		System.out.println(ex);
   	}

   } 

   public static void deleteRentsFile()
   {
       File rentFile = new File("data//AllRentalData.txt");
       if(rentFile.exists())
       {
       	rentFile.delete();
       	System.out.println("Rents File Succesfully deleted!");
       }else{
       	System.out.println("Couldn't delete!");
       }
   }

   public static void savingNotificationsToFile(Notification n)
   {
   	try{

   	File notificationFile = new File("data//AllNotificationData.txt");
   	if(!notificationFile.exists())
   	{
   		notificationFile.createNewFile();
   	}
   	FileWriter w = new FileWriter(notificationFile,true);
   	w.write(n.getNotificationFrom() +"\n"+ n.getNotificationTo() +"\n"+ n.getNotification() +"\n"+ n.getStatus() +"\n"+"===="+"\n" );
   	w.close();
   	}catch(IOException ex)
   	{
   		System.out.println(ex);
   	}

   } 

   public static void deleteNotificationsFile()
   {
       File notificationFile = new File("data//AllNotificationData.txt");
       if(notificationFile.exists())
       {
       	notificationFile.delete();
       	System.out.println("Notifications File Succesfully deleted!");
       }else{
       	System.out.println("Couldn't delete!");
       }
   }
}