package com.lms.model;

import java.util.Date;

public class Leave {

    private int id;
    private String empId;
    private String leaveType;
    private String fromDate;
    private String toDate;
    private String description;
    private Date postingDate;
    private String adminRemark;
    private Date adminRemarkDate;
    private int status;
    private int isRead;
    
    
    // for admin dashboard
    private String firstName;
    private String lastName;
   

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getFirstName() {
    		return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    
    // Getters & Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }

    public String getFromDate() { return fromDate; }
    public void setFromDate(String fromDate) { this.fromDate = fromDate; }

    public String getToDate() { return toDate; }
    public void setToDate(String toDate) { this.toDate = toDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getPostingDate() { return postingDate; }
    public void setPostingDate(Date postingDate) { this.postingDate = postingDate; }

    public String getAdminRemark() { return adminRemark; }
    public void setAdminRemark(String adminRemark) { this.adminRemark = adminRemark; }

    public Date getAdminRemarkDate() { return adminRemarkDate; }
    public void setAdminRemarkDate(Date adminRemarkDate) { this.adminRemarkDate = adminRemarkDate; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public int getIsRead() { return isRead; }
    public void setIsRead(int isRead) { this.isRead = isRead; }
    
    
    public String getStatusText() {
        if (status == 1) return "Approved";
        else if (status == 2) return "Rejected";
        else return "Pending";
    }
}