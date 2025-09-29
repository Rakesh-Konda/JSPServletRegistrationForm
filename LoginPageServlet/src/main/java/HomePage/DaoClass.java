package HomePage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DaoClass {
	
	void goingtoDb(String name, int ageInterger, String passwordString) {
		
	
	try {
		
		
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver loaded. Connecting...");
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Rock", "root", "root");
    	System.out.println("Connected to the database!");
        
      
        
        String query = "INSERT INTO Person VALUES (?,?,?)";
        
        PreparedStatement preparedStatement=conn.prepareStatement(query);
        
       
        preparedStatement.setString(1, name);
        preparedStatement.setInt(2, ageInterger);
        preparedStatement.setString(3, passwordString);
        
        
        preparedStatement.executeUpdate();
        preparedStatement.close();
        conn.close();
		
	} catch (ClassNotFoundException | SQLException e) {
	
		e.printStackTrace();
	}
	}
}
