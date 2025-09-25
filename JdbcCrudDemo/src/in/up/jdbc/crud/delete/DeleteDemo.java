package in.up.jdbc.crud.delete;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteDemo {
	// Variable defined static as there was compile time error with "static" keyword
	static String email1 = "priya@gmail.com";

	public static void main(String[] args) throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root");
		System.out.println("Load and Register Driver Success and connection created");
		
		PreparedStatement ps = con.prepareStatement("delete from register where email=?");
		//ps.setString(1,city1);
		ps.setString(1,email1);  // Positional Variable 1 for the prepared Statement
		
		System.out.println("Prepared Statement Success");
		
		int i = ps.executeUpdate();
		
		if(i>0)
		{
			System.out.println("Success Delete");
		}
		else
		{
		    System.out.println("Failure Delete");
			
		}
		con.close();
	}
}