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

@WebServlet("/admin/update-employee")
public class AdminUpdateEmployeeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("empid");

        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/admin/employees");
            return;
        }

        int id = Integer.parseInt(idParam);

        AdminDAO dao = new AdminDAO();

        Employee emp = dao.getEmployeeById(id);
        List<Department> deptList = dao.getAllDepartments();

        request.setAttribute("emp", emp);
        request.setAttribute("deptList", deptList);

        request.getRequestDispatcher("/admin/update-employee.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        AdminDAO dao = new AdminDAO();

        try {

            int id = Integer.parseInt(request.getParameter("empid"));

            Employee e = new Employee();

            e.setId(id);
            e.setFirstName(request.getParameter("firstName"));
            e.setLastName(request.getParameter("lastName"));
            e.setGender(request.getParameter("gender"));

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

            boolean success = dao.updateEmployee(e);

            if (success) {
                request.setAttribute("msg", "Employee updated successfully");
            } else {
                request.setAttribute("error", "Update failed");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            request.setAttribute("error", "Exception occurred");
        }

        // reload data
        int id = Integer.parseInt(request.getParameter("empid"));
        request.setAttribute("emp", dao.getEmployeeById(id));
        request.setAttribute("deptList", dao.getAllDepartments());

        request.getRequestDispatcher("/admin/update-employee.jsp")
               .forward(request, response);
    }
}