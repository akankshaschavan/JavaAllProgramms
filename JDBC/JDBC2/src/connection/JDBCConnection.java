package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {
	
	public static Connection getConnection() throws ClassNotFoundException,SQLException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://root:RdZEizfJEAVxVRmYOHfYIbukOLzDqObi@crossover.proxy.rlwy.net:28227/railway");
		return con;
	}

}
