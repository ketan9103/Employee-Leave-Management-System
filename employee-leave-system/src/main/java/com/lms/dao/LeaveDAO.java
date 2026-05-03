package com.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.lms.model.Leave;
import com.lms.util.DBConnection;

public class LeaveDAO {

	public boolean applyLeave(Leave leave) {
		String sql = "INSERT INTO tblleaves (LeaveType, FromDate, ToDate, Description, PostingDate, Status, IsRead, empid) VALUES (?, ?, ?, ?, NOW(), 0, 0, ?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, leave.getLeaveType());
	        ps.setString(2, leave.getFromDate()); // change later if using Date
	        ps.setString(3, leave.getToDate());
	        ps.setString(4, leave.getDescription());
	        ps.setString(5, leave.getEmpId());

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}

    public List<String> getLeaveTypes() {

        List<String> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT LeaveType FROM tblleavetype";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("LeaveType"));
            }	

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<Leave> getLeavesByEmpId(int empId) {

        List<Leave> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM tblleaves WHERE empid=? ORDER BY PostingDate DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Leave l = new Leave();
                
                //l.setId(rs.getInt("id"));
                l.setLeaveType(rs.getString("LeaveType"));
                l.setFromDate(rs.getString("FromDate"));
                l.setToDate(rs.getString("ToDate"));
                l.setDescription(rs.getString("Description"));
                String postingDateStr = rs.getString("PostingDate");

                if (postingDateStr != null) {
                    postingDateStr = postingDateStr.trim(); // 🔥 remove space
                    l.setPostingDate(java.sql.Timestamp.valueOf(postingDateStr));
                }
                String adminDateStr = rs.getString("AdminRemarkDate");

                if (adminDateStr != null && !adminDateStr.trim().isEmpty()) {
                    adminDateStr = adminDateStr.trim();
                    l.setAdminRemarkDate(java.sql.Timestamp.valueOf(adminDateStr));
                }
                l.setAdminRemarkDate(rs.getTimestamp("AdminRemarkDate"));
                l.setStatus(rs.getInt("Status"));
                
                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}