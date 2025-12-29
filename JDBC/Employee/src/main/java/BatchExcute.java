
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;


public class BatchExcute {
public static void main(String[] args) throws Exception {
	Class.forName("org.postgresql.Driver");
	Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/employees?user=postgres&password=Rishvanth@123");
	String query = "insert into library values(103,'utham','utham@gmail.com',382637922)" ;
	Statement st = con.createStatement();
	st.addBatch(query);
	
	String query1 = "insert into library values(104,'gutham','gutham@gmail.com',95647922)" ;
	st.addBatch(query1);
	st.executeBatch();
	System.out.println("data inserted");

}
}
