import java.sql.*;
public class ResultSetFetching {

	public static void main(String[] args) throws Exception {
		Class.forName("org.postgresql.Driver");
		Connection con =DriverManager.getConnection("jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123");
		String query = "Select * from emp";
		PreparedStatement pt = con.prepareStatement(query);
		ResultSet rs = pt.executeQuery();
		while(rs.next()) {
			System.out.print(rs.getInt(1));
			System.out.println(" ");
			System.out.print(rs.getString(2)); 
			System.out.println(" ");
			System.out.println(rs.getInt(3));
			System.out.println("----------");
		}
		con.close();
		
	}

}
