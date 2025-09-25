package in.up.jdbc.crud.select;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SelectDemo {
	// Variable defined static as there was compile time error with "static" keyword
	//static String email1 = "priya@gmail.com";

	public static void main(String[] args) throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","root");
		System.out.println("Load and Register Driver Success and connection created");
		
		PreparedStatement ps = con.prepareStatement("select * from register");
		//ps.setString(1,city1);
		//ps.setString(1,email1);
		
		System.out.println("Prepared Statement Success");
		
		ResultSet rs = ps.executeQuery();
		
		while(rs.next())
		{
			String name1 = rs.getString("fname");
				System.out.println(name1);
			String email1 = rs.getString("email");
				System.out.println(email1);
			String pass1 = rs.getString("pass");
				System.out.println(pass1);
			//String gender1 = rs.getString("gender");
				System.out.println(rs.getString("gender"));
			//String city1 = rs.getString("city");
				System.out.println(rs.getString("city"));
		}
		con.close();
	}
}