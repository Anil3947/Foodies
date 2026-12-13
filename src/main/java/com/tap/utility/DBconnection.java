//package com.tap.utility;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//
//public class DBconnection {
//	
//	private static final String URL="jdbc:mysql://localhost:3306/zomato";
//	private static final String NAME="root";
//	private static final String PASSWORD="Anil@2003";
//	static Connection con;
//	
//	public static Connection getConnection(){
//		
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			
//			con=DriverManager.getConnection(URL,NAME,PASSWORD);
//			
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return con;
//		
//	}
//
//	
//}

package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

	private static final String URL =
			"jdbc:mysql://localhost:3306/zomato";

	private static final String NAME = "foodstore_app";

	// Set this environment variable in your system.
	private static final String PASSWORD =
			System.getenv("FOODSTORE_DB_PASSWORD");


	public static Connection getConnection() throws SQLException {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			throw new SQLException("MySQL JDBC Driver not found.", e);
		}

		if (PASSWORD == null || PASSWORD.isEmpty()) {
			throw new SQLException(
					"FOODSTORE_DB_PASSWORD environment variable is not set."
					);
		}

		return DriverManager.getConnection(URL, NAME, PASSWORD);
	}

}
