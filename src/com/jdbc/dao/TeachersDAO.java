package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.crud.entity.Teacher;
import com.jdc.crud.util.DBConnection;

public class TeachersDAO {
	
	public boolean createTeachersTable() {
		String sql = "CREATE TABLE teachers ("+
				"teacher_id INT PRIMARY KEY AUTO_INCREMENT,"+
				"teacher_Name VARCHAR(45),"
				+"teacher_Phone BIGINT,"
				+"teacher_salary DOUBLE)";
		
		try(Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.executeUpdate();
			System.out.println("Teachers table created successfully");
			return true;
		}catch(SQLException e) {
			System.out.println("Error while creating teacher table");
			e.printStackTrace();
		}
		return false;
	}
	
	public boolean createTeacher(Teacher teacher) {
		String sql = "INSERT INTO teachers ("
				+"teacher_Name, "
				+"teacher_Phone, "
				+"teacher_salary) "
				+"VALUES(?,?,?)";
		try (Connection conn = DBConnection.getConnection(); 
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, teacher.getTeacher_Name());
			stmt.setLong(2, teacher.getTeacher_Phone());
			stmt.setDouble(3, teacher.getTeacher_salary());

			int rowsAffected = stmt.executeUpdate();

			if (rowsAffected > 0) {
				System.out.println("Teacher deatils created successfully");
				return true;
			}
		} catch (SQLException e) {
			System.out.println("Error while inserting teacher details");
			e.printStackTrace();
		}
			return false;	
	}
	
	public Teacher readTeacher(int teacher_id) {
		String sql = "SELECT * FROM teachers WHERE teacher_id = ?";
		
		try(Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			
			stmt.setInt(1, teacher_id);
			
			ResultSet rs = stmt.executeQuery();
			
			if(rs.next()) {
				Teacher teacher = new Teacher(
						rs.getInt("teacher_id"),
						rs.getString("teacher_Name"),
						rs.getLong("teacher_Phone"),
						rs.getDouble("teacher_salary"));
				return teacher;
			}
			
		}catch(SQLException e) {
			System.out.println("Error while reading Teacher.");
			e.printStackTrace();
		}
		return null;
	}
	

	public List<Teacher> readAll() {
	    String sql = "SELECT * FROM teachers";
	
	    List<Teacher> teachers = new ArrayList<>();
	
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	
	        ResultSet rs = stmt.executeQuery();
	
	        while (rs.next()) {
	            Teacher teacher = new Teacher(
	                    rs.getInt("teacher_id"),
	                    rs.getString("teacher_name"),
	                    rs.getLong("teacher_phone"),
	                    rs.getDouble("teacher_salary")
	            );
	
	            teachers.add(teacher);
	        }
		
		} catch (SQLException e) {
		     System.out.println("Error while reading teachers.");
		     e.printStackTrace();
		}
	
	    return teachers;
	}
	
	public boolean updateTeacher(Teacher teacher) {
		String sql = "UPDATE teachers SET teacher_name = ? , teacher_phone = ? , teacher_salary = ? WHERE teacher_id = ?";
		
		try (Connection conn = DBConnection.getConnection();
		         PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setString(1, teacher.getTeacher_Name());
			stmt.setLong(2, teacher.getTeacher_Phone());
			stmt.setDouble(3, teacher.getTeacher_salary());
			stmt.setInt(4, teacher.getTeacher_id());
			
			int rowsAffected = stmt.executeUpdate();
			
			if(rowsAffected > 0) {
				System.out.println("Product updated successfully.");
				return true;
			}else {
				System.out.println("Product not found.");
			}
			
		} catch (SQLException e) {
		     System.out.println("Error while updating teachers.");
		     e.printStackTrace();
		}
		return false;
	}
	
	public boolean deleteTeacher(int teacher_id) {
		String sql = "DELETE FROM teachers WHERE teacher_id = ?";
		
		try (Connection conn = DBConnection.getConnection();
		         PreparedStatement stmt = conn.prepareStatement(sql)) {
			
			stmt.setInt(1, teacher_id);
			int rowsAffected = stmt.executeUpdate();
			
			if(rowsAffected > 0) {
				System.out.println("Product deleted successfully.");
				return true;
			}
			else {
				System.out.println("Product not found.");
			}
			
		}catch (SQLException e) {
		     System.out.println("Error while updating teachers.");
		     e.printStackTrace();
		}
		return false;
	}
	
	public List<Teacher> searchByName(String teacher_Name){
		
		String query = "SELECT * FROM teachers WHERE teacher_Name LIKE ?";
		
		 List<Teacher> teachers = new ArrayList<>();
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement stmt = conn.prepareStatement(query)){
			
			stmt.setString(1,teacher_Name);
			ResultSet rs = stmt.executeQuery();
			
			while(rs.next()) {
				Teacher teacher = new Teacher(
						rs.getInt("teacher_id"),
						rs.getString("teacher_Name"),
						rs.getLong("teacher_Phone"),
						rs.getDouble("teacher_Salary"));
				
				teachers.add(teacher);
			}
			
		}catch(SQLException e) {
			System.out.println("Seaching failed by name");
			e.printStackTrace();
		}
		
		return teachers;
		
	}
}

