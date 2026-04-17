package com.campus.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.campus.dao.UserDAO;
import com.campus.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get form data
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 2. Call DAO
        UserDAO dao = new UserDAO();
        User user = dao.login(email, password);

        // 3. Check result
        if (user != null) {

            // 4. Create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // 5. Redirect to dashboard
            response.sendRedirect("dashboard.jsp");

        } else {
            // Invalid login
            response.sendRedirect("login.jsp?error=1");
        }
    }
}