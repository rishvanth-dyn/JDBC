import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import org.postgresql.Driver;

public class DeleteDataDynamic {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Driver d = new Driver();
		Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the Id to delete");
		int id  = sc.nextInt();
		String query = "delete from emp where eid = ? "; 
		PreparedStatement pst = con.prepareStatement(query);
		pst.setInt(1, id);
		pst.execute();
		System.out.println("query Excuted");
		con.close();
	}

}
