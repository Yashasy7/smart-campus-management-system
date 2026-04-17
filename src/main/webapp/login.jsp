<!DOCTYPE html>
<html>
<head>
    <title>Login</title>

    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body class="bg-light">
<h2 class="text-center mb-4">Smart Campus Management System</h2>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-4">

            <div class="card shadow">
                <div class="card-body">

                    <h3 class="text-center mb-4">Login</h3>

                    <!-- Login Form -->
                    <form action="login" method="post">

                        <div class="mb-3">
                            <label>Email</label>
                            <input type="text" name="email" class="form-control" required>
                        </div>

                        <div class="mb-3">
                            <label>Password</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>

                        <button type="submit" class="btn btn-primary w-100">Login</button>
                    </form>

                    <!-- Error Message -->
                    <%
                        if(request.getParameter("error") != null){
                    %>
                        <div class="alert alert-danger mt-3 text-center">
                            Invalid User
                        </div>
                    <%
                        }
                    %>

                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>