package com.app.db;

import java.sql.ResultSet;
import java.sql.SQLException;

public class EXE {
	
	public static void main(String[] args) {
		ResultSet rs = DB_Connection_Reuse.read_Query(Constant.city);
		try {
			while(rs.next()) {
				System.out.println(rs.getString("Name"));
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
