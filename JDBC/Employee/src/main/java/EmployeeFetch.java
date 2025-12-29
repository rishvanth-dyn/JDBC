import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmployeeFetch {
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
			st.execute("select ename from emp");
			
			ResultSet rs = st.getResultSet();
			rs.next();
			System.out.println(rs.getString(1));
			System.out.println("query Passed");
			con.close();
			System.out.println("Connection Closed");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
	}
}
