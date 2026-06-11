package com.util;

public class Constants {
	public static final String URL="jdbc:mysql://localhost:3306/webapps";
	public static final String DB_USER_NAME="root";
	public static final String DB_PASSWORD="root";

	public final static String INSERT_ADMIN="Insert into admins(username,password) values(?,?)";
	public final static String SELECT_ADMIN="Select * from admins where username =? and password =?";
	public final static String SELECT_EMPLOYEES="Select * from employees";
	public final static String INSERT_EMPLOYEE="Insert into employees(name,email,phoneNum,salary) values(?,?,?,?)";
	public final static String DELETE_EMPLOYEE="Update employees set isActive = ?  where empId= ?";
	public final static String SELECT_EMPLOYEE_BYID="Select * from employees where empId=?";
	public final static String UPDATE_EMPLOYEE="update employees set name=? , email=? , salary=? , phoneNum=? where empId=?";
}
