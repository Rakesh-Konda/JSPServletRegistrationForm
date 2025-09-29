

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter printWriter=response.getWriter();
		//printWriter.println("Able to login");
		
		String nameString=request.getParameter("name");
		String paString=request.getParameter("password");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/Rock", "root", "root");

			String queString="select * from Person where name = ?  and password = ?";
	        
	        PreparedStatement preparedStatement=conn.prepareStatement(queString);
	        
	        preparedStatement.setString(1, nameString);
	        preparedStatement.setString(2, paString);
	      
	        ResultSet resultSet= preparedStatement.executeQuery();
	        
	        if (resultSet.next()) {
	        	printWriter.println("You logged in successfully");
	        	RequestDispatcher requestDispatcher=request.getRequestDispatcher("showAllUsers.jsp");
	        	requestDispatcher.forward(request, response);
	        }else {
	        	printWriter.println("Your credentials are wrong");
	        	RequestDispatcher requestDispatcher=request.getRequestDispatcher("errorMsg.jsp");
	        	requestDispatcher.forward(request, response);
	        	
	        }
	        
	        preparedStatement.close();
	        conn.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		
		
		
		
		
	}

}
