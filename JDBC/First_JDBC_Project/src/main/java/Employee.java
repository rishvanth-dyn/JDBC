import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Employee {
	public static void main(String[] args) throws SQLException {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver Loaded Successfully"); 
			
			String url = "jdbc:postgresql://localhost:5432/employees";
			String username = "postgres";
			String password ="Rishvanth@123";
			Connection con = DriverManager.getConnection(url,username,password);
			
			System.out.println("connection establised .......");
			
			Statement st = con.createStatement();
			System.out.println("statement is created");
			String query = "insert into emp values(1,'Adithiya',110000,'cse')";
			
			
		    st.execute(query);
			} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
