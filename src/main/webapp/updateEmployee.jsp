<%@ page language="java" import="com.model.*" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%  Employee emp =(Employee) request.getAttribute("emp"); %>
	<h1>Update Employee</h1>
	
	<form action="update" method="post">
	
	
	<input type="hidden" name="empId" placeholder="Enter EmployeeId" value="<%= emp.getEmpId() %>">	<br><br>
		
	<label for="name">Name : </label>
	<input type="text" name="name" placeholder="Enter Name" value="<%= emp.getName()%>"><br><br>
	
	<label for="email">Email : </label>
	<input type="email" name="email" placeholder="Enter Email" value="<%= emp.getEmail()%>"><br><br>
	
	<label for="phoneNum">Phone Number : </label>
	<input type="text" name="phoneNum" placeholder="Enter PhoneNum" value="<%= emp.getPhoneNum()%>"><br><br>
	
	<label for="salary">Salary : </label>
	<input type="number" name="salary" placeholder="Enter Salary" value="<%= emp.getSalary()%>"><br><br>
	
	<label for="isActive">Is Active : </label>
	<input type="text" name="isActive" placeholder="Enter isActive" value="<%= emp.isActive()%>"><br><br>
	
	<input type="submit" value="Update Employee">
	
	
	</form>
	
	
</body>
</html>