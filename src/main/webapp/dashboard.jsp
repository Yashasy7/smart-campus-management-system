<%@ page import="com.campus.model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if(user == null){
        response.sendRedirect("login.jsp");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<h2 class="text-center mb-4">Smart Campus Management System</h2>

<div class="container mt-5">

    <div class="card shadow">
        <div class="card-body text-center">

            <h2>Welcome, <%= user.getName() %></h2>
            <p class="text-muted">Role: <%= user.getRole() %></p>

            <hr>

            <h4>Dashboard</h4>

            <p>You have successfully logged in.</p>
            <div class="mt-4">
    			<a href="addCourse.jsp" class="btn btn-success">Add Course</a>
    			<a href="viewCourses.jsp" class="btn btn-primary">View Courses</a>
   				<a href="login.jsp" class="btn btn-danger">Logout</a>
			</div>

        </div>
    </div>

</div>

</body>
</html>