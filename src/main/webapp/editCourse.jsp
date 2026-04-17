<%@ page import="com.campus.dao.CourseDAO, com.campus.model.Course" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    CourseDAO dao = new CourseDAO();
    Course c = dao.getCourseById(id);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Course</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<h2 class="text-center mb-4">Smart Campus Management System</h2>

<div class="container mt-5">
    <div class="col-md-6 offset-md-3">

        <div class="card shadow">
            <div class="card-body">

                <h3>Edit Course</h3>

                <form action="updateCourse" method="post">

                    <input type="hidden" name="id" value="<%= c.getId() %>">

                    <div class="mb-3">
                        <label>Course Name</label>
                        <input type="text" name="courseName" value="<%= c.getCourseName() %>" class="form-control">
                    </div>

                    <div class="mb-3">
                        <label>Course Code</label>
                        <input type="text" name="courseCode" value="<%= c.getCourseCode() %>" class="form-control">
                    </div>

                    <div class="mb-3">
                        <label>Credits</label>
                        <input type="number" name="credits" value="<%= c.getCredits() %>" class="form-control">
                    </div>

                    <button type="submit" class="btn btn-success">Update</button>

                </form>

            </div>
        </div>

    </div>
</div>

</body>
</html>