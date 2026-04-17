package com.campus.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.campus.dao.CourseDAO;
import com.campus.model.Course;

@WebServlet("/updateCourse")
public class UpdateCourseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("courseName");
        String code = request.getParameter("courseCode");
        int credits = Integer.parseInt(request.getParameter("credits"));

        Course course = new Course();
        course.setId(id);
        course.setCourseName(name);
        course.setCourseCode(code);
        course.setCredits(credits);

        CourseDAO dao = new CourseDAO();
        dao.updateCourse(course);

        response.sendRedirect("viewCourses.jsp");
    }
}