package com.campus.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get existing session (if any)
        HttpSession session = request.getSession(false);

        // 2. Invalidate session if it exists
        if (session != null) {
            session.invalidate();
        }

        // 3. Redirect to login page
        response.sendRedirect("login.jsp");
    }
}