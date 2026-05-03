package com.lms.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.lms.model.Admin;
import com.lms.model.Department;
import com.lms.model.Employee;
import com.lms.model.Leave;
import com.lms.model.LeaveType;
import com.lms.util.DBConnection;

public class AdminDAO {

    public int getEmployeeCount() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM tblemployees");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public int getDepartmentCount() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM tbldepartments");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public int getLeaveTypeCount() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM tblleavetype");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public int getPendingCount() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM tblleaves WHERE Status=0");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public int getApprovedCount() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM tblleaves WHERE Status=1");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public int getDeclinedCount() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM tblleaves WHERE Status=2");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public List<Leave> getRecentLeaves() {

        List<Leave> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT l.id, e.EmpId, e.FirstName, e.LastName, " +
                         "l.LeaveType, l.PostingDate, l.Status " +
                         "FROM tblleaves l " +
                         "JOIN tblemployees e ON l.empid = e.id " +
                         "ORDER BY l.id DESC LIMIT 7";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Leave l = new Leave();

                l.setId(rs.getInt("id"));
                l.setEmpId(rs.getString("EmpId"));
                l.setFirstName(rs.getString("FirstName"));
                l.setLastName(rs.getString("LastName"));
                l.setLeaveType(rs.getString("LeaveType"));
                l.setPostingDate(rs.getTimestamp("PostingDate"));
                l.setStatus(rs.getInt("Status"));

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public boolean login(String username, String password) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT UserName, Password FROM admin WHERE UserName=? AND Password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, md5(password));

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    private String md5(String input) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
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
    
    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT EmpId, FirstName, LastName, Department, Status, RegDate, id FROM tblemployees";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee e = new Employee();

                e.setId(rs.getInt("id"));
                e.setEmpId(rs.getString("EmpId"));
                e.setFirstName(rs.getString("FirstName"));
                e.setLastName(rs.getString("LastName"));
                e.setDepartment(rs.getString("Department"));
                e.setStatus(rs.getInt("Status"));
                e.setRegDate(rs.getTimestamp("RegDate"));

                list.add(e);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void updateEmployeeStatus(int id, int status) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE tblemployees SET Status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Department> getAllDepartments() {

        List<Department> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM tbldepartments";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Department d = new Department();

                d.setId(rs.getInt("id"));
                d.setDepartmentName(rs.getString("DepartmentName"));
                d.setShortName(rs.getString("DepartmentShortName"));
                d.setCode(rs.getString("DepartmentCode"));
                d.setCreationDate(rs.getTimestamp("CreationDate"));

                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void deleteDepartment(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM tbldepartments WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<LeaveType> getAllLeaveTypes() {

        List<LeaveType> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM tblleavetype";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LeaveType lt = new LeaveType();

                lt.setId(rs.getInt("id"));
                lt.setLeaveType(rs.getString("LeaveType"));
                lt.setDescription(rs.getString("Description"));
                lt.setCreationDate(rs.getTimestamp("CreationDate"));

                list.add(lt);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void deleteLeaveType(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM tblleavetype WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Leave> getLeavesByStatus(int status) {

        List<Leave> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT l.id as lid, e.EmpId, e.FirstName, e.LastName, " +
                         "e.id as empid, l.LeaveType, l.PostingDate, l.Status " +
                         "FROM tblleaves l " +
                         "JOIN tblemployees e ON l.empid = e.id " +
                         "WHERE l.Status=? ORDER BY l.id DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, status);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Leave l = new Leave();

                l.setId(rs.getInt("lid"));
                l.setEmpId(rs.getString("EmpId"));
                l.setFirstName(rs.getString("FirstName"));
                l.setLastName(rs.getString("LastName"));
                l.setLeaveType(rs.getString("LeaveType"));
                l.setPostingDate(rs.getTimestamp("PostingDate"));
                l.setStatus(rs.getInt("Status"));

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public int getUnreadCount() {

        int count = 0;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT COUNT(*) FROM tblleaves WHERE IsRead=0";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    
    public List<Leave> getUnreadNotifications() {

        List<Leave> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT l.id, e.FirstName, e.LastName, e.EmpId, l.PostingDate " +
                         "FROM tblleaves l " +
                         "JOIN tblemployees e ON l.empid = e.id " +
                         "WHERE l.IsRead=0 ORDER BY l.id DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Leave l = new Leave();

                l.setId(rs.getInt("id"));
                l.setFirstName(rs.getString("FirstName"));
                l.setLastName(rs.getString("LastName"));
                l.setEmpId(rs.getString("EmpId"));
                l.setPostingDate(rs.getTimestamp("PostingDate"));

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void markAsRead(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE tblleaves SET IsRead=1 WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public Leave getLeaveDetails(int id) {

        Leave l = new Leave();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT e.FirstName,e.LastName,e.EmpId,e.Gender,e.Phonenumber,e.EmailId," +
                         "l.* FROM tblleaves l JOIN tblemployees e ON l.empid=e.id WHERE l.id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                l.setId(rs.getInt("id"));
                l.setEmpId(rs.getString("EmpId"));
                l.setFirstName(rs.getString("FirstName"));
                l.setLastName(rs.getString("LastName"));
                l.setLeaveType(rs.getString("LeaveType"));
                l.setFromDate(rs.getString("FromDate"));
                l.setToDate(rs.getString("ToDate"));
                l.setPostingDate(rs.getTimestamp("PostingDate"));
                l.setStatus(rs.getInt("Status"));

                l.setDescription(rs.getString("Description"));
                l.setAdminRemark(rs.getString("AdminRemark"));
                l.setAdminRemarkDate(rs.getTimestamp("AdminRemarkDate"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return l;
    }
    
    public void updateLeaveStatus(int id, String remark, int status) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE tblleaves SET AdminRemark=?, Status=?, AdminRemarkDate=NOW() WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, remark);
            ps.setInt(2, status);
            ps.setInt(3, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Leave> getAllLeaves() {

        List<Leave> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT l.id as lid, e.EmpId, e.FirstName, e.LastName, " +
                         "l.LeaveType, l.PostingDate, l.Status " +
                         "FROM tblleaves l " +
                         "JOIN tblemployees e ON l.empid = e.id " +
                         "ORDER BY l.id DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Leave l = new Leave();

                l.setId(rs.getInt("lid"));
                l.setEmpId(rs.getString("EmpId"));
                l.setFirstName(rs.getString("FirstName"));
                l.setLastName(rs.getString("LastName"));
                l.setLeaveType(rs.getString("LeaveType"));
                l.setPostingDate(rs.getTimestamp("PostingDate"));
                l.setStatus(rs.getInt("Status"));

                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public List<Admin> getAllAdmins() {

        List<Admin> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM admin";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Admin a = new Admin();

                a.setId(rs.getInt("id"));
                a.setFullName(rs.getString("fullname"));
                a.setUserName(rs.getString("UserName"));
                a.setEmail(rs.getString("email"));
                a.setCreatedDate(rs.getTimestamp("updationDate"));

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public void deleteAdmin(int id) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM admin WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean addAdmin(Admin a) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO admin(fullname,email,Password,UserName) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, a.getFullName());
            ps.setString(2, a.getEmail());
            ps.setString(3, a.getPassword());
            ps.setString(4, a.getUserName());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public boolean addDepartment(Department d) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO tbldepartments(DepartmentName,DepartmentCode,DepartmentShortName) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getDepartmentName());
            ps.setString(2, d.getCode());        // ✔ YOUR FIELD
            ps.setString(3, d.getShortName());   // ✔ YOUR FIELD

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public Department getDepartmentById(int id) {

        Department d = new Department();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM tbldepartments WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                d.setId(rs.getInt("id"));
                d.setDepartmentName(rs.getString("DepartmentName"));
                d.setShortName(rs.getString("DepartmentShortName"));
                d.setCode(rs.getString("DepartmentCode"));
                d.setCreationDate(rs.getTimestamp("CreationDate"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return d;
    }
    
    public boolean updateDepartment(Department d) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE tbldepartments SET DepartmentName=?, DepartmentCode=?, DepartmentShortName=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getDepartmentName());
            ps.setString(2, d.getCode());
            ps.setString(3, d.getShortName());
            ps.setInt(4, d.getId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public boolean addLeaveType(LeaveType l) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO tblleavetype(LeaveType, Description) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, l.getLeaveType());   // ✔ correct
            ps.setString(2, l.getDescription()); // ✔ correct

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public LeaveType getLeaveTypeById(int id) {

        LeaveType l = new LeaveType();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM tblleavetype WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                l.setId(rs.getInt("id"));
                l.setLeaveType(rs.getString("LeaveType"));
                l.setDescription(rs.getString("Description"));
                l.setCreationDate(rs.getTimestamp("CreationDate"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return l;
    }
    
    public boolean updateLeaveType(LeaveType l) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE tblleavetype SET LeaveType=?, Description=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, l.getLeaveType());
            ps.setString(2, l.getDescription());
            ps.setInt(3, l.getId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    public boolean addEmployee(Employee e) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO tblemployees(EmpId,FirstName,LastName,EmailId,Password,Gender,Dob,Department,Address,City,Country,Phonenumber,Status) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getEmpId());
            ps.setString(2, e.getFirstName());
            ps.setString(3, e.getLastName());
            ps.setString(4, e.getEmail());
            ps.setString(5, e.getPassword());
            ps.setString(6, e.getGender());

            // 🔥 DATE FIX
            if (e.getDob() != null) {
                ps.setDate(7, new java.sql.Date(e.getDob().getTime()));
            } else {
                ps.setDate(7, null);
            }

            ps.setString(8, e.getDepartment());
            ps.setString(9, e.getAddress());
            ps.setString(10, e.getCity());
            ps.setString(11, e.getCountry());

            // ✔ CORRECT FIELD
            ps.setString(12, e.getPhoneNumber());

            ps.setInt(13, e.getStatus());

            status = ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return status;
    }
    
    public Employee getEmployeeById(int id) {

        Employee e = new Employee();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM tblemployees WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                e.setId(rs.getInt("id"));
                e.setEmpId(rs.getString("EmpId"));
                e.setFirstName(rs.getString("FirstName"));
                e.setLastName(rs.getString("LastName"));
                e.setEmail(rs.getString("EmailId"));
                e.setGender(rs.getString("Gender"));
                e.setDob(rs.getDate("Dob"));
                e.setDepartment(rs.getString("Department"));
                e.setAddress(rs.getString("Address"));
                e.setCity(rs.getString("City"));
                e.setCountry(rs.getString("Country"));
                e.setPhoneNumber(rs.getString("Phonenumber"));
            }

        } catch (Exception e1) {
            e1.printStackTrace();
        }

        return e;
    }
    
    public boolean updateEmployee(Employee e) {

        boolean status = false;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE tblemployees SET FirstName=?, LastName=?, Gender=?, Dob=?, Department=?, Address=?, City=?, Country=?, Phonenumber=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getFirstName());
            ps.setString(2, e.getLastName());
            ps.setString(3, e.getGender());

            if (e.getDob() != null) {
                ps.setDate(4, new java.sql.Date(e.getDob().getTime()));
            } else {
                ps.setDate(4, null);
            }

            ps.setString(5, e.getDepartment());
            ps.setString(6, e.getAddress());
            ps.setString(7, e.getCity());
            ps.setString(8, e.getCountry());
            ps.setString(9, e.getPhoneNumber());

            ps.setInt(10, e.getId());

            status = ps.executeUpdate() > 0;

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return status;
    }
}