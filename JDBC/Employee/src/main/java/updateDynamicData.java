import java.sql.*;
import java.util.Scanner;

import org.postgresql.Driver;



public class updateDynamicData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Driver d = new Driver();
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the new name");
		String newName = sc.nextLine();
		System.out.println("enter the old name");
		String oldName = sc.nextLine();
		String query = "update emp set ename = ? where ename = ? "; 
		PreparedStatement pst = con.prepareStatement(query);
		pst.setString(1, newName);
		pst.setString(2, oldName);
		pst.execute();
		System.out.println("query Excuted");
		con.close();
	}
}
