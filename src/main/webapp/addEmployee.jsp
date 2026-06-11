<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Add Employee</h1>
	
	<form action="addEmployee" method="post">
		
	<label for="name">Name : </label>
	<input type="text" name="name" placeholder="Enter Name">
	<label for="email">Email : </label>
	<input type="email" name="email" placeholder="Enter email">
	<label for="phoneNum">Phone Number : </label>
	<input type="text" name="phoneNum" placeholder="Enter phoneNum">
	<label for="salary">Salary : </label>
	<input type="number" name="salary" placeholder="Enter Salary">
	
	<input type="submit" value="Add Employee">
	
	</form>
</body>
</html>