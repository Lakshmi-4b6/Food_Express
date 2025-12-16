package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	public static String url="jdbc:mysql://localhost:3306/fooddeliveryapp";
	public static String username="root";
	public static String password="1234";
	public static Connection connection;
  public static Connection getConnection(){
	  try {
		  Class.forName("com.mysql.cj.jdbc.Driver");
		 connection=DriverManager.getConnection(url,username,password);
	  }
	  catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	  return connection;
  }
}
