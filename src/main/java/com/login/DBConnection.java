package com.login;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	//Data base URL
	private static final String URL="jdbc:oracle:thin:@localhost:1521:orcl";
	
	//Oracle userName
	private static final String USERNAME="scott";
	
	//Oracle password
	private static final String PASSWORD="YOUR_DB_PASSWORD";

	public static Connection getConnection() {
		Connection con=null;
		try {
			//load the class driver 
			Class.forName("oracle.jdbc.driver.OracleDriver");
			
			//Create Connection
			con=DriverManager.getConnection(URL,USERNAME,PASSWORD);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
