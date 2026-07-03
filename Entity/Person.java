package Entity;

//import EntityList.*;
//import data.*;
//import GUI.*;

import java.lang.*;
import java.io.*;

abstract class Person
{
	private  String fullName;
	private  String email;
	private  String phone;

	public Person()
	{

	}

	public Person(String fullName,String email,String phone)
	{
		this.fullName=fullName;
		this.email=email;
		this.phone=phone;
	}

	public void setFullName(String fullName)
	{
		this.fullName=fullName;
	}
	public void setEmail(String email)
	 {
	 	this.email=email;
	 }
	public void setPhone(String phone)
	 {
	 	this.phone=phone;
	 }

	 public String getFullName()
	 {
	 	return fullName;
	 }
	 public String getEmail()
	 {
	 	return email;
	 }
	 public String getPhone()
	 {
	 	return phone;
	 }

	  abstract void showAll();//


}