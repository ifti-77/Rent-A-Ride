import Entity.*;
import EntityList.*;
import data.*;
import GUI.*;
import GUI.DashBoard;
import GUI.AddingRent;
import GUI.contribution;
public class Start
{
	public static void main(String[]start)
	{

	UserList userList = new UserList(100);

	DataBase.gettingUsers(userList);

	RentList rentList = new RentList(100);
	DataBase.gettingRents(rentList);

	NotificationList nList = new NotificationList(100);
	DataBase.gettingNotifications(nList);

	//rentList.showAll();

	Login login = new Login(userList,rentList,nList);
	
	}
}