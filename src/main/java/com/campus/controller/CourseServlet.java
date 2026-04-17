package com.campus.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.campus.dao.CourseDAO;
import com.campus.model.Course;

@WebServlet("/course")
public class CourseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get form data
        String name = request.getParameter("courseName");
        String code = request.getParameter("courseCode");
        int credits = Integer.parseInt(request.getParameter("credits"));

        // 2. Create Course object
        Course course = new Course();
        course.setCourseName(name);
        course.setCourseCode(code);
        course.setCredits(credits);

        // 3. Call DAO
        CourseDAO dao = new CourseDAO();
        dao.addCourse(course);

        // 4. Redirect to view page
        response.sendRedirect("viewCourses.jsp");
    }
}