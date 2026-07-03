package EntityList;

import Entity.*;
import data.*;
import GUI.*;

public class UserList
{
	private User [] users;
	private User loggedInUser;

	public UserList(){}
	public UserList(int size)
	{
		users = new User[size];
	}

	public void insert(User u)
	{
		int check = 0;
		for(int i=0;i<users.length;i++){
			if(users[i] == null){
				users[i] = u;
				check++;
				break;
			}
		}
		if(check==1)
			{
				System.out.println("User Entered Successfully");
			}else{
			System.out.println("User Entered Failed");
		}
	}

	public boolean delete(String userName){
		boolean flag = false;
		for(int i=0;i<users.length;i++){
			if(users[i] != null){
				if(users[i].getUsername().equals(userName)){
					users[i] = null;
					flag = true;
					break;
				}
			}
		}
		if(flag){
			System.out.println("Successfully deleted");
		}else{
			System.out.println("Failed to delete");
		}

		return flag;
	}

	public void updateUsersFile()
	{
		DataBase.deleteUsersFile();
		for(int i = 0; i<users.length; i++)
		{
			if(users[i]!=null)
			{
				DataBase.savingUsersToFile(users[i]);
			}
		}
	}

	public User search(String userName)
	{
		int check = 0;
		boolean flag = false;
		for(int i = 0; i<users.length;i++)
		{
			if(users[i]!=null)
			{
				
				if(users[i].getUsername().equals(userName))
				{
                    System.out.println("user "+i+" is found!");
					//users[i].showAll();
					check = i;
					flag = true;
                    break;
				}
			}
		}
		if(flag)
		{
			System.out.println("Return user!");
		}else{
			System.out.println("can't Return user!");
		}
		return users[check];

	}

	public boolean updateProfile(User u,String fullname,String email,String contact)
	{
		int check = 0;
		boolean flag = false;
		for(int i = 0;i<users.length;i++)
		{
			if(users[i]!=null)
			{
				if(users[i].equals(u))
				{
					if(fullname.isEmpty()==false && email.isEmpty()==false && contact.isEmpty()==false)
					{
						users[i].setFullName(fullname);
                        users[i].setEmail(email);
                        users[i].setPhone(contact);
                        flag = true;
					}
					else if(fullname.isEmpty()==true && email.isEmpty()==false && contact.isEmpty()==false)
					{
                        users[i].setEmail(email);
                        users[i].setPhone(contact);
                        flag = true;
					}
					else if(fullname.isEmpty()==false && email.isEmpty()==true && contact.isEmpty()==false)
					{
						users[i].setFullName(fullname);
                        users[i].setPhone(contact);
                        flag = true;
					}
					else if(fullname.isEmpty()==false && email.isEmpty()==false && contact.isEmpty()==true)
					{
						users[i].setFullName(fullname);
                        users[i].setEmail(email);
                        flag = true;
					}
					else if(fullname.isEmpty()==true && email.isEmpty()==true && contact.isEmpty()==false)
					{
                        users[i].setPhone(contact);
                        flag = true;
					}
					else if(fullname.isEmpty()==true && email.isEmpty()==false && contact.isEmpty()==true)
					{
                        users[i].setEmail(email);
                        flag = true;
					}
					else if(fullname.isEmpty()==false && email.isEmpty()==true && contact.isEmpty()==true)
					{
						users[i].setFullName(fullname);
						flag = true;
					}
					else
					{
						flag = false;
					}
				}
			}
		}
		return flag;
	}
    
    public boolean checkUserNameExists(String userName)
    {
    	boolean check = false;
		for(int i = 0;i<users.length;i++)
		{
			if(users[i]!=null)
			{
				if(users[i].getUsername().equals(userName))
				{
					check = true;
					break;
				}
			}
		}
		return check;
    }

	public boolean checkUserPassword(String userName,String password)
	{
		boolean check = false;
		for(int i = 0;i<users.length;i++)
		{
			if(users[i]!=null)
			{
				if(users[i].getUsername().equals(userName) && users[i].getPassword().equals(password))
				{
					check = true;
					loggedInUser = users[i];
					break;
				}
			}
		}
		return check;
	}

	public User returnLoggedInUser()
	{
		return loggedInUser;
	}

	public User[] returnAllUsers()
	{
		return users;
	}
}