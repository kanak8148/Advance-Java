package in.co.rays.createstatment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestConnection {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {

		// Step 1
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Step 2
		//DriverManager Is factory of Connecction
		//COnnection Is Factory Of statment

		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		// step 3
		Statement stmt = conn.createStatement();

		// step 4

		ResultSet rs = stmt.executeQuery("Select * from user");
		
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println("Connection sussesfully");
		}
		

	}

}
