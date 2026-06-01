package com.dbtask;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DbConnection {

	private static Connection con;
	public static Connection createConnection()
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");//for name method is used to create object of class (Factory method)
			
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/dats","root","root");
			
							// jdbc:mysql: --> is subprotocol
							// //localhost  --> name or IP address of the machine where database has been installed
							// 3306 --> PortNo of the MySql
							//smsdb -->
		}
		catch(ClassNotFoundException|SQLException cse)
		{
			cse.printStackTrace();
		}
		
		return con;
	}
//	public static void main(String[] args) {
//		Connection con=createConnection();
//		System.out.println(con);
//  }
}