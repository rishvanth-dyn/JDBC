import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.*;

import org.postgresql.Driver;

public class AlterConnectionMeth {

	public static void main(String[] args) throws SQLException {
		Driver d = new Driver();
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the id");
		int id = sc.nextInt();
		System.out.println("enter the name");
		sc.nextLine();
		String name = sc.nextLine();
		System.out.println("enter the sal");
		int sal = sc.nextInt();
		
		String query = "insert into emp values(?,?,?)"; 
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1, id);
		pst.setString(2,name);
		pst.setInt(3, sal);
		
		pst.execute();
		con.close();
	}

}
 