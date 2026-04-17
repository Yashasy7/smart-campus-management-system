<!DOCTYPE html>
<html>
<head>
    <title>Add Course</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<h2 class="text-center mb-4">Smart Campus Management System</h2>

<div class="container mt-5">

    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow">
                <div class="card-body">

                    <h3 class="text-center mb-4">Add Course</h3>

                    <form action="course" method="post">

                        <div class="mb-3">
                            <label>Course Name</label>
                            <input type="text" name="courseName" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label>Course Code</label>
                            <input type="text" name="courseCode" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label>Credits</label>
                            <input type="number" name="credits" class="form-control" required>
                        </div>

                        <button type="submit" class="btn btn-success w-100">
                            Add Course
                        </button>

                    </form>

                    <div class="text-center mt-3">
                        <a href="viewCourses.jsp">View Courses</a>
                    </div>

                </div>
            </div>

        </div>
    </div>

</div>

</body>
</html>