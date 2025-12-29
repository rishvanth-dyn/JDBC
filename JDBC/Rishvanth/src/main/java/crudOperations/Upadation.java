package crudOperations;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Upadation {
	public static void main(String[] args) throws SQLException {
		
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/employees";
			String user = "postgres";
			String password = "Rishvanth@123";
			Connection con =DriverManager.getConnection(url,user,password);
			String query = "update emp set ename = '?' where eid = ? ";
			PreparedStatement st = con.prepareStatement(query);
			
			st.executeUpdate();
			
			
		} catch (ClassNotFoundException e) {
		
			e.printStackTrace();
		}
		
	}

}
