package com.app.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DB_TestOne {
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//connection details 
			//DriverManager- C /getConnection -m  return Connection I
			Connection connection = DriverManager
					.getConnection("jdbc:mysql://127.0.0.1:3306","root", "Saikalai@123");
			System.out.println("connected");
			// Query execute 
			//Statement -I , executeQuery()
			Statement statement = connection.createStatement();
			String query = "Select * from world.city;";
			//Resultset - I -> Data validate 
			ResultSet rs = statement.executeQuery(query);
			while(rs.next()) {
				String name = rs.getString("Name");
				System.out.println(name);
			}
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
