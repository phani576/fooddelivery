package dbconnections;

import java.sql.Connection;
import java.sql.DriverManager;

public class restaurant {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/hungerbirds";
	private static final String username="root";
	private static final String password="root";
	private static Connection conn=null;
	public static Connection getConnection(){
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return conn;
	}

}
