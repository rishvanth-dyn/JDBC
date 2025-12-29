import java.sql.DriverManager;
import java.util.Scanner;
import java.sql.*;

public class ProcedureEx {

	public static void main(String[] args) throws Exception {
		Class.forName("org.postgresql.Driver");
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123");
		Scanner sc = new Scanner(System.in);
		
	//	System.out.println("enter the id");
		int id = sc.nextInt();
		sc.nextLine();
		
		//System.out.println("enter the name");
		String name = sc.nextLine();
		
		//System.out.println("enter the age");
		int age = sc.nextInt();
		sc.nextLine();
		
		//System.out.println("enter the email");
		String email = sc.nextLine();
		
	
		
	//	System.out.println("enter the pno");
		int pno = sc.nextInt();
		
		sc.nextLine();
		//System.out.println("enter the bgrp");
		String bloodgrp = sc.nextLine();
		
	//	System.out.println("enter the dept");
		String dept= sc.nextLine();
		
		String query = "call savestudent(?,?,?,?,?,?,?)";
		CallableStatement cs = con.prepareCall(query);
		cs.setInt(1, id);
		cs.setString(2,name);
		cs.setInt(3, age);
		cs.setString(4,email);
		cs.setInt(5,pno);
		cs.setString(6, bloodgrp);
		cs.setString(7, dept);
		cs.executeUpdate();
		System.out.println("data inserted");

		
	}

}
