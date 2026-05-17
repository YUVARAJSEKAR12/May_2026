package com.app.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DB_Connection_Reuse {
	//connections details method
	public static Connection db_Connections() {
		Connection conn= null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//connection details 
			//DriverManager- C /getConnection -m  return Connection I
			conn = DriverManager
					.getConnection("jdbc:mysql://127.0.0.1:3306","root", "Saikalai@123");
			System.out.println("connected");

		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return conn;
		
	}
	//db read
	public static ResultSet read_Query(String query) {
		ResultSet rs =null;
		Connection db_Connections = db_Connections();
		try {
			Statement statement = db_Connections.createStatement();
			rs = statement.executeQuery(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return rs;

	}
	
	//to update or insert
	public static void insert_Query(String query) {
		Connection db_Connections = db_Connections();
		try {
			Statement statement = db_Connections.createStatement();
			boolean execute = statement.execute(query);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
