package com.ty.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

		public static Connection createConnection() throws SQLException {
			try {
				Class.forName("org.postgresql.Driver");
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			String url = "jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123";
			Connection connection = DriverManager.getConnection(url);
			return connection;
	}

}
