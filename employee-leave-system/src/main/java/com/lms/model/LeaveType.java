package com.lms.model;

import java.util.Date;

public class LeaveType {

    private int id;
    private String leaveType;
    private String description;
    private Date creationDate;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }
}