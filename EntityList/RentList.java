package EntityList;

import Entity.*;
import data.*;
//import GUI.*;

import java.util.*;

public class RentList
{
	private Rent[]rents;

	public RentList(int size)
	{
		rents = new Rent[size];
	}

	public void insert(Rent r)
	{
		int check = 0;
		for(int i=0;i<rents.length;i++){

			if(rents[i] == null){
				rents[i] = r;
				check++;
				break;
			}	
		}
		if(check==1)
			{
				System.out.println("Rent Entered Successfully");
			}else{
			System.out.println("Rent Entered Failed");
		}
	}

	public boolean delete(String username,String model){
		int check = 0;
		boolean flag = false;
		for(int i=0;i<rents.length;i++){
			if(rents[i] != null){
				if(rents[i].getUsername().equals(username) && rents[i].getModel().equals(model)){
					rents[i] = null;
					check++;
					flag = true;
					break;
				}
			}
		 }	
		if(check==1){
			System.out.println("Successfully deleted");
		}else{
			System.out.println("Failed to delete");
		}

		return flag;
	}

    public void accDelete(String username){
		boolean flag = false;
		for(int i=0;i<rents.length;i++){
			if(rents[i] != null){
				if(rents[i].getUsername().equals(username)){
					rents[i] = null;
					flag = true;
				}
			}
		 }	
		if(flag){
			System.out.println("Accounts All Rent Successfully deleted");
		}else{
			System.out.println("Failed to delete");
		}
	}

	public boolean updateRents(Rent r , String model , String capacity , String period, String price , String area , String delivery )
	{
		boolean flag = false;

		for(int i=0;i<rents.length;i++){
			if(rents[i] != null){
                     if(rents[i] == r)
                     {
                     	rents[i].setModel(model);
                        rents[i].setCapacity(capacity);
                        rents[i].setPrice(price);
                        rents[i].setPeriod(period);
                        rents[i].setDelivery(delivery);
                        rents[i].setArea(delivery);
                        flag = true;
                     }
			}
		}
		
        return flag;

	}

	/*Rent search(String username)
	{
		int check = 0;
		boolean flag = false;

		for(int i=0;i<rents.length;i++){



			if(rents[i] != null){
				if(rents[i].getUsername().equals(username))
				{
                    System.out.println("Rent "+i+" is found!");
					rents[i].showAll();

					check = i;
					//flag = true;
					//break;
				}
				return rents[check];
			}
		}
		if(flag)
		{
          return rents[check];
		}else
		{
			System.out.println("Couldn't return");
		}
	 }*/

	 public void updateRentsFile()
	 {
	 	DataBase.deleteRentsFile();
	 	for(int i=0; i<rents.length; i++)
	 	{
	 		if(rents[i]!=null)
	 		{
               DataBase.savingRentsToFile(rents[i]);
	 		}
	 	}
	 }

	public void showAll()
	{
		//int check = 0;
		for(int i=0;i<rents.length;i++){



			if(rents[i] != null){
                    System.out.println("Rent "+i+" is found!");
					rents[i].showAll();
			}
		}
	 }

	 /*void add(Rent r)
	 {
	 	int check = 0;
	 	for(int i = 0; i<rents.length ; i++)
	 	{
	 		if(rents[i]==null)
	 		{
	 			rents[i] = r;
	 			check++;
	 			break;
	 		}
	 	} 
	 	if(check==1)
			{
				System.out.println("Rent Entered Successfully");
				DataBase.addingRentToDataBase(r);
			}else{
			System.out.println("Rent Entered Failed");
		}
	 }*/

	public Rent[] returnAllRents()
	{
		return rents;
	}
}