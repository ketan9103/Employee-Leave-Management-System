package com.lms.dao;

import com.lms.model.Employee;
import com.lms.util.DBConnection;

import java.security.MessageDigest;
import java.sql.*;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

	public Employee login(String email, String password) {

		Employee emp = null;

		try {
			Connection con = DBConnection.getConnection();

			String sql = "SELECT id, EmailId, Password, Status FROM tblemployees WHERE EmailId=? AND Password=?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, email);
			ps.setString(2, md5(password));

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				emp = new Employee();
				emp.setId(rs.getInt("id"));
				emp.setEmail(rs.getString("EmailId"));
				emp.setStatus(rs.getInt("Status"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return emp;
	}

	private String md5(String input) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			byte[] messageDigest = md.digest(input.getBytes());

			StringBuilder sb = new StringBuilder();
			for (byte b : messageDigest) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();

		} catch (Exception e) {
			return null;
		}
	}

	public Employee getEmployeeByEmail(String email) {
		Employee emp = null;
		try (Connection con = DBConnection.getConnection()) {

			String sql = "SELECT * FROM tblemployees WHERE EmailId=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, email);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				emp = new Employee();
				emp.setFirstName(rs.getString("FirstName"));
				emp.setLastName(rs.getString("LastName"));
				emp.setEmail(rs.getString("EmailId"));
				emp.setGender(rs.getString("Gender"));
				emp.setDob(rs.getDate("Dob"));
				emp.setDepartment(rs.getString("Department"));
				emp.setAddress(rs.getString("Address"));
				emp.setCity(rs.getString("City"));
				emp.setCountry(rs.getString("Country"));
				emp.setPhoneNumber(rs.getString("Phonenumber"));
				emp.setEmpId(rs.getString("EmpId"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return emp;
	}

	public boolean updateEmployee(Employee emp) {
		boolean status = false;

		try (Connection con = DBConnection.getConnection()) {

			String sql = "UPDATE tblemployees SET FirstName=?, LastName=?, Gender=?, Dob=?, Department=?, Address=?, City=?, Country=?, Phonenumber=? WHERE EmailId=?";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, emp.getFirstName());
			ps.setString(2, emp.getLastName());
			ps.setString(3, emp.getGender());

			java.util.Date utilDate = emp.getDob();
			java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

			ps.setDate(4, sqlDate);
			ps.setString(5, emp.getDepartment());
			ps.setString(6, emp.getAddress());
			ps.setString(7, emp.getCity());
			ps.setString(8, emp.getCountry());
			ps.setString(9, emp.getPhoneNumber());
			ps.setString(10, emp.getEmail());

			status = ps.executeUpdate() > 0;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}

	public List<String> getDepartments() {
		List<String> list = new ArrayList<>();

		try (Connection con = DBConnection.getConnection()) {
			String sql = "SELECT DepartmentName FROM tbldepartments";
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				list.add(rs.getString("DepartmentName"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

	public Employee getEmployeeById(int id) {
		Employee emp = null;

		try (Connection con = DBConnection.getConnection()) {

			String sql = "SELECT FirstName, LastName, EmpId FROM tblemployees WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				emp = new Employee();
				emp.setFirstName(rs.getString("FirstName"));
				emp.setLastName(rs.getString("LastName"));
				emp.setEmpId(rs.getString("EmpId"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return emp;
	}
	
	public boolean checkPassword(String email, String password) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT Password FROM tblemployees WHERE EmailId=? AND Password=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, email);
	        ps.setString(2, md5(password));

	        ResultSet rs = ps.executeQuery();

	        return rs.next();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public boolean updatePassword(String email, String newPassword) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE tblemployees SET Password=? WHERE EmailId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, md5(newPassword));
	        ps.setString(2, email);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	public int verifyEmployee(String email, String empid) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT id FROM tblemployees WHERE EmailId=? AND EmpId=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, email);
	        ps.setString(2, empid);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt("id");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return 0;
	}
	public boolean updatePasswordById(int id, String password) {

	    try {
	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE tblemployees SET Password=? WHERE id=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, md5(password));
	        ps.setInt(2, id);

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}
}