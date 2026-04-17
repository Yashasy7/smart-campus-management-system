<%@ page import="java.util.*, com.campus.dao.CourseDAO, com.campus.model.Course" %>

<%
    CourseDAO dao = new CourseDAO();
    List<Course> list = dao.getAllCourses();
%>

<!DOCTYPE html>
<html>
<head>
    <title>View Courses</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<h2 class="text-center mb-4">Smart Campus Management System</h2>

<div class="container mt-5">

    <div class="d-flex justify-content-between mb-3">
        <h3>Course List</h3>
        <a href="addCourse.jsp" class="btn btn-primary">Add Course</a>
    </div>

    <div class="card shadow">
        <div class="card-body">

            <table class="table table-bordered table-striped">

                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Course Name</th>
                        <th>Course Code</th>
                        <th>Credits</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>
                <%
                    for(Course c : list){
                %>
                    <tr>
                        <td><%= c.getId() %></td>
                        <td><%= c.getCourseName() %></td>
                        <td><%= c.getCourseCode() %></td>
                        <td><%= c.getCredits() %></td>
                        <td>
    						<a href="editCourse.jsp?id=<%= c.getId() %>" class="btn btn-warning btn-sm">Edit</a>
    						<a href="deleteCourse?id=<%= c.getId() %>" class="btn btn-danger btn-sm">Delete</a>
						</td>
                    </tr>
                <%
                    }
                %>
                </tbody>

            </table>

        </div>
    </div>

</div>

</body>
</html>