package com.login;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// Step 1: Read data from login.jsp
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String remember=req.getParameter("remember");
		
		try {
			//Step 2: Get Database Connection
			Connection con=DBConnection.getConnection();
			
			//Step 3 : SQL Query
			String sql="Select * from loginuser where email=? and password=?";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setString(1,email);
			ps.setString(2,password);
			
			// Step 4 :Execute Query
			ResultSet rs=ps.executeQuery();
			
			//Step5 :Check Login
			if(rs.next()) {
				
				//Create Session
				HttpSession session=req.getSession();
				session.setAttribute("email", email);
				
				//Create Cookies only if Remember Me is Checked
				if(remember!=null) {
					Cookie emailCookie=new Cookie("email",email);
					Cookie passwordCookie=new Cookie("password",password);
					
					//Cookie valid for one day
					emailCookie.setMaxAge(60*60*24);
					passwordCookie.setMaxAge(60*60*24);
					
					resp.addCookie(emailCookie);
					resp.addCookie(passwordCookie);
				}
				//Redirect to Home Page
				resp.sendRedirect("Home.jsp");
			}else {
				resp.getWriter().println("<h2>Invalid Email or Password</h2>");
			}
			rs.close();
			ps.close();
			con.close();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}  
}


