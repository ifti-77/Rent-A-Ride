package Entity;

//import EntityList.*;
//import data.*;
//import GUI.*;

import java.lang.*;
public class Rent
{
  private  String userName;
  private  String model,price;
  private  String capacity,period,delivery,area;
  //private  String description;
  private  String picturePath;

  public Rent(String userName,String model,String capacity,String price, String period, String delivery, String area,String picturePath)
  {
  	this.userName=userName;
		this.model=model;
		this.capacity=capacity;
		this.price=price;
		this.period=period;
		this.delivery=delivery;
		this.area=area;
		//this.description=description;
		this.picturePath=picturePath;
  }


  public void setModel(String model)
  {
     this.model = model;
  } 
  public void setCapacity(String capacity)
  {
     this.capacity = capacity;
  } 
  public void setPrice(String price)
  {
     this.price = price;
  } 
  public void setPeriod(String period)
  {
     this.period = period;
  } 
  public void setDelivery(String delivery)
  {
     this.delivery = delivery;
  } 
  public void setArea(String area)
  {
     this.area = area;
  } 
  
  public String getUsername()
  {
      return userName;
  } 

  public String getModel()
  {
      return model;
  }	
  public String getCapacity()
  {
      return capacity;
  }	
  public String getPrice()
  {
      return price;
  }	
  public String getPeriod()
  {
      return period;
  }	
  public String getDelivery()
  {
      return delivery;
  }	
  public String getArea()
  {
      return area;
  }	
  /*public String getDescription()
  {
      return description;
  }*/	
  public String getPicturePath()
  {
      return picturePath;
  }

  public void showAll()
  {
  	System.out.println(model+"\n"+
                       capacity+"\n"+
                       price+"\n"+
                       period+"\n"+
                       delivery+"\n"+
                       area+"\n"+
                       picturePath);
  }	

}