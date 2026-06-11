package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Employee;
import com.util.Constants;
import com.util.DBConnection;

public class EmployeeDAO {
	
	public List<Employee> getAllEmployees(){
		List<Employee> empList = new ArrayList<>();
		try {
			Connection connection = DBConnection.getConnection(); 
			PreparedStatement statement = connection.prepareStatement(Constants.SELECT_EMPLOYEES);
			ResultSet resultSet = statement.executeQuery();
			
			
			while(resultSet.next()){
				int id = resultSet.getInt("empId");
				String name=resultSet.getString("name");
				String email=resultSet.getString("email");
				String phoneNum=resultSet.getString("phoneNum");
				int salary=resultSet.getInt("salary");
				boolean isActive=resultSet.getBoolean("isActive");
			
			Employee emp=new Employee(id,name,email,phoneNum,salary,isActive);
			empList.add(emp);
			
			}
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return empList;
		
	}
	
	public void saveEmployee(Employee emp){
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.INSERT_EMPLOYEE);
			statement.setString(1,emp.getName());
			statement.setString(2, emp.getEmail());
			statement.setString(3, emp.getPhoneNum());
			statement.setInt(4, emp.getSalary());
			
			statement.executeUpdate();
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	public void deleteEmployeeById(int empId){
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.DELETE_EMPLOYEE);
			statement.setBoolean(1, false);
			statement.setInt(2, empId);
			
			statement.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	
	public Employee getEmployeeById(int empId){
		Employee emp=null;
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.SELECT_EMPLOYEE_BYID);
			statement.setInt(1, empId);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()){
				int id = resultSet.getInt("empId");
				String name=resultSet.getString("name");
				String email=resultSet.getString("email");
				String phoneNum=resultSet.getString("phoneNum");
				int salary=resultSet.getInt("salary");
				boolean isActive=resultSet.getBoolean("isActive");
			
			 emp=new Employee(id,name,email,phoneNum,salary,isActive);
			
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return emp;
	}
	
	public void updateEmployee(Employee emp){
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.UPDATE_EMPLOYEE);
			
			statement.setString(1, emp.getName());
			statement.setString(2, emp.getEmail());
			statement.setString(4, emp.getPhoneNum());
			statement.setInt(3, emp.getSalary());
			statement.setInt(5, emp.getEmpId());
			
			statement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
