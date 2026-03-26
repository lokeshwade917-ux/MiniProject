<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>

<link rel="stylesheet"
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

</head>
<body class="container mt-5">
	<h2>Login</h2>
	<form action="/login" method ="post">
		
		<input type="text" name="username" placeholder="Username" class="form-control mb-5">

		<input type="password" name="password" placeholder="Password" class="form-control mb-5">

		<button class="btn btn-success">Login</button>
	</form>
	<a href="/register">New User? Register</a>
</body>
</html>