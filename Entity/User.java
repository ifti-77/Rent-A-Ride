package Entity;

//import EntityList.*;
//import data.*;
//import GUI.*;

import java.lang.*;
import java.io.*;
public class User extends Person
{
	private  String username;
	private  String password;
	/*private  String fullName;
	private  String email;
	private  String phone;*/

	
	public User()
	{} 

	public User(String username, String password, String fullName, String email, String phone)
	{
        super(fullName,email,phone);
		this.username = username;
		this.password = password;
        
    }


    public void setUsername(String username)
    {
    	this.username = username;
    }

    public  void setPassword(String password)
	{
		this.password = password;
	}
	

	
	public  String getUsername()
	{
		return username;
	}
	public  String getPassword()
	{
		return password;
	}
	


	void showAll()
	{
		System.out.println(username);
		System.out.println(password);
		System.out.println(super.getFullName()+"\n"+super.getEmail()+"\n"+super.getPhone());
	}
}