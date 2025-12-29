import java.sql.*;
import java.util.ArrayList;

public class CollectionPoolTask {
	static Connection con;
	static String url = "jdbc:postgres//localhost:5432/employees?user=postgres&password=Rishvanth@123";
	static ArrayList<Connection> connectionPoolist = new ArrayList();
	static final int PoolSize = 5;
	
	static {
		try {
			Class.forName("org.postgresql.Driver");
			
			for(int i = 0;i < PoolSize;i++) {
				Connection con = createConnection();
				connectionPoolist.add(con);
			}
	
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	private static Connection createConnection() {
		Connection con = null;
		try {
			con = DriverManager.getConnection(url);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}


	private static Connection getConnectionObject() {
		if(connectionPoolist.isEmpty()) {
			return createConnection();
		}
		else {
			return connectionPoolist.remove(0);
		}
	}
	
	private static void reciveConnection() {
	if(connectionPoolist.size()<PoolSize) {
		connectionPoolist.add(con);
	}
	else {
		connectionPoolist.remove(0);
	}
	
	}
	}
	
