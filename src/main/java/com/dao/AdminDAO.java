package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.commons.lang3.Validate;

import com.model.Admin;
import com.util.Constants;
import com.util.DBConnection;

public class AdminDAO {

	public void saveAdmin(Admin admin) {
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.INSERT_ADMIN); 
			statement.setString(1, admin.getUsername());
			statement.setString(2, admin.getPassword());
			
			statement.executeUpdate();
		
		}	
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
public boolean validateAdmin(Admin admin) {
		
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(Constants.SELECT_ADMIN); 
			statement.setString(1, admin.getUsername());
			statement.setString(2, admin.getPassword());
			
			ResultSet resultSet = statement.executeQuery();
			return resultSet.next();
		}	
		catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
}
