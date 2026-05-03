package com.lms.model;

import java.util.Date;

public class Department {

    private int id;
    private String departmentName;
    private String shortName;
    private String code;
    private Date creationDate;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Date getCreationDate() { return creationDate; }
    public void setCreationDate(Date creationDate) { this.creationDate = creationDate; }
}