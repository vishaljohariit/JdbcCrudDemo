package in.up.jdbc.crud.insert;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDemo {
	static String name1 = "Priya";			// Variable defined static as there was compile time error with "static" keyword
	static String email1 = "priya@gmail.com";

	public static void main(String[] args) throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root");
		System.out.println("Load and Register Driver Success and connection created");
		
		PreparedStatement ps = con.prepareStatement("insert into register values(?, '"+email1+"', 'priya123', 'female', 'Bareilly')");
		ps.setString(1,name1);
		
		System.out.println("Prepared Statement Success");
		
		int i = ps.executeUpdate();
		
		if(i>0)
		{
			System.out.println("Success");
		}
		else
		{
		    System.out.println("Failure");
			
		}
		con.close();
	}
}