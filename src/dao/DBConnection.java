package dao;
import java.sql.*;
public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/delivery_app";
	private static final String USER = "root";
	private static final String PASSWORD = "root";
	
	public static Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
			
			throw new SQLException("MySQL Driver not found");
			
		}
		
		return DriverManager.getConnection(URL, USER, PASSWORD);
		
	}
}