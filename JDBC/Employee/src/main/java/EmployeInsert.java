import java.sql.* ;


public class EmployeInsert {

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
			st.execute("insert into emp values (3,'Rithesh',300000)");
			System.out.println("query Passed");
			con.close();
			System.out.println("Connection Closed");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
	}

}
