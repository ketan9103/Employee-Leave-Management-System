package com.lms.admin.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Employee;
import com.lms.model.Department;
import com.lms.util.PasswordUtil;

@WebServlet("/admin/add-employee")
public class AdminAddEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AdminDAO dao = new AdminDAO();

        List<Department> deptList = dao.getAllDepartments();
        request.setAttribute("deptList", deptList);   // 🔥 IMPORTANT

        request.getRequestDispatcher("/admin/add-employee.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AdminDAO dao = new AdminDAO();

        try {

            Employee e = new Employee();

            e.setEmpId(request.getParameter("empcode"));
            e.setFirstName(request.getParameter("firstName"));
            e.setLastName(request.getParameter("lastName"));
            e.setEmail(request.getParameter("email"));

            // 🔥 MD5 PASSWORD
            String password = PasswordUtil.md5(request.getParameter("password"));
            e.setPassword(password);

            e.setGender(request.getParameter("gender"));

            // DATE FIX
            String dobStr = request.getParameter("dob");
            if (dobStr != null && !dobStr.isEmpty()) {
                Date dob = new SimpleDateFormat("yyyy-MM-dd").parse(dobStr);
                e.setDob(dob);
            }

            e.setDepartment(request.getParameter("department"));
            e.setAddress(request.getParameter("address"));
            e.setCity(request.getParameter("city"));
            e.setCountry(request.getParameter("country"));

            e.setPhoneNumber(request.getParameter("mobileno"));
            e.setStatus(1);

            boolean success = dao.addEmployee(e);

            if (success) {
                request.setAttribute("msg", "Employee added successfully");
            } else {
                request.setAttribute("error", "Error occurred");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            request.setAttribute("error", "Exception occurred");
        }

        // 🔥 IMPORTANT: reload dropdown after POST
        List<Department> deptList = dao.getAllDepartments();
        request.setAttribute("deptList", deptList);

        request.getRequestDispatcher("/admin/add-employee.jsp")
               .forward(request, response);
    }
}