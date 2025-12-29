package com.ty.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.ty.entity.Employee;

public class EmpDao {
	
	public boolean insertData(Employee e) {
	
		try (Connection con= DBconnection.createConnection()){
			
			String query = "insert into emp values(?,?,?)";
			PreparedStatement pt = con.prepareStatement(query);
			pt.setInt(1,e.getEid());
			pt.setString(2,e.getEname());
			pt.setDouble(3,e.getSalary());
			
			 return pt.executeUpdate() > 0 ;
		} catch (SQLException e2) {
			e2.printStackTrace();
		}
		return false;
		
		
	}
	public boolean deleteData() {
		try(Connection con = DBconnection.createConnection()){
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
}
