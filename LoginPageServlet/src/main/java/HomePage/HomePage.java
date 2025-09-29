package HomePage;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet("/goServ")
public class HomePage extends HttpServlet {


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter printWriter=response.getWriter();
		//printWriter.println("Its printing");
		
		DaoClass daoClass= new DaoClass();
		
		String nameString=request.getParameter("name");
		String ageInterger= (request.getParameter("age"));
		String passwordString=request.getParameter("pswd");
    	
		if (nameString!=null && !nameString.trim().isEmpty() &&ageInterger!= null &&
			!ageInterger.trim().isEmpty()	&& passwordString!=null &&
			!passwordString.trim().isEmpty()) {
			
			daoClass.goingtoDb(nameString,Integer.parseInt(ageInterger),passwordString);
			RequestDispatcher requestDispatcher=request.getRequestDispatcher("successMsg.jsp");
			requestDispatcher.forward(request, response);
		}else {
			request.setAttribute("Truevalue",true);
			RequestDispatcher requestDispatcher=request.getRequestDispatcher("LoginHome.jsp");
			requestDispatcher.forward(request, response);
		}
		
		
		
	}
	
	@Override
	public void init() {
		System.out.println("Servelt started.......");
	}
	
}
