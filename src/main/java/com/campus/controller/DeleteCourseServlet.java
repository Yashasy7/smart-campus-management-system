package com.campus.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.campus.dao.CourseDAO;

@WebServlet("/deleteCourse")
public class DeleteCourseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        CourseDAO dao = new CourseDAO();
        dao.deleteCourse(id);

        response.sendRedirect("viewCourses.jsp");
    }
}