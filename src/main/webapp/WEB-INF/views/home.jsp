<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<html>
<head>
<title>Student Management System</title>

<style>
body {
	font-family: Arial;
	background-color: #f4f6f9;
	text-align: center;
}

h1 {
	color: #2c3e50;
}

.container {
	margin-top: 50px;
}

.card {
	display: inline-block;
	background: white;
	padding: 30px;
	margin: 15px;
	border-radius: 10px;
	box-shadow: 0px 0px 10px #ccc;
	width: 250px;
}

.card a {
	text-decoration: none;
	font-size: 18px;
	color: white;
	background-color: #3498db;
	padding: 10px 20px;
	border-radius: 5px;
	display: inline-block;
	margin-top: 15px;
}

.card a:hover {
	background-color: #2980b9;
}
</style>
</head>

<body>

	<h1>🎓 Student Registration Management System</h1>

	<div class="container">

		<!-- Add Student -->
		<div class="card">
			<h3>Add Student</h3>
			<p>Register a new student</p>
			<a href="register">Add</a>
		</div>

		<!-- View All Students -->
		<div class="card">
			<h3>View All Students</h3>
			<p>Display all student records</p>
			<a href="list">View</a>
		</div>

		<!-- Search by ID -->
		<div class="card">
			<h3>Search Student</h3>
			<p>Find student by ID</p>
			<a href="search">Search</a>
		</div>

		<!-- Update Student -->
		<div class="card">
			<h3>Update Student</h3>
			<p>Modify student details</p>
			<a href="update">Update</a>
		</div>

		<div class="card">
			<h3>Delete Student</h3>
			<p>Remove student by ID</p>
			<a href="deletePage">Delete</a>
		</div>

	</div>

</body>
</html>