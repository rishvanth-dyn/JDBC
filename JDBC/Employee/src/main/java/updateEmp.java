import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class updateEmp {

	public static void main(String[] args) throws SQLException {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("loaded the driver");
			String url = "jdbc:postgresql://localhost:5432/employees";
			String user = "postgres" ;
			String password = "Rishvanth@123";
			Connection con = DriverManager.getConnection(url,user,password);
			
			System.out.println("connection established");
			
			Statement st = con.createStatement();
			System.out.println("statement Establised");
//		/	st.execute("update emp set ename = 'Vasanth' where   eid = 1");
			st.execute("delete from emp where eid = 3");

			System.out.println("query Passed");
			con.close();
			System.out.println("Connection Closed");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
	}
}
