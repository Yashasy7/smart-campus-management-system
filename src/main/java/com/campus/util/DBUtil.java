package com.campus.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	public static Connection getConnection() {
		Connection conn = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/smart_campus",
					"root",
					"Yashas@281132"
					);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return conn;
	}
}
