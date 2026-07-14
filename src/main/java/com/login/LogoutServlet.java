package com.login;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Get existing session
        HttpSession session = request.getSession(false);

        // Step 2: Destroy session
        if(session != null) {
            session.invalidate();
        }

        // Step 3: Get all cookies
        Cookie[] cookies = request.getCookies();

        // Step 4: Delete cookies
        if(cookies != null) {

            for(Cookie c : cookies) {

                if(c.getName().equals("email") ||
                   c.getName().equals("password")) {

                    c.setValue("");

                    c.setMaxAge(0);

                    response.addCookie(c);
                }
            }
        }

        // Step 5: Redirect to Login Page
        response.sendRedirect("Login.jsp");
    }
}