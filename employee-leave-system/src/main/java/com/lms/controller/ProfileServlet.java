package com.lms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lms.dao.EmployeeDAO;
import com.lms.model.Employee;

@WebServlet("/myProfile")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("emplogin") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        EmployeeDAO dao = new EmployeeDAO();

        // ✅ FIX 1: SAFE CAST (avoid NullPointer + ClassCast)
        Object eidObj = session.getAttribute("eid");
        if (eidObj != null) {
            Integer eid = (Integer) eidObj;   // correct type
            Employee loggedUser = dao.getEmployeeById(eid);
            request.setAttribute("loggedUser", loggedUser);
        }

        // ✅ existing logic
        String email = (String) session.getAttribute("emplogin");

        Employee emp = dao.getEmployeeByEmail(email);
        List<String> departments = dao.getDepartments();

        request.setAttribute("employee", emp);
        request.setAttribute("departments", departments);

        request.getRequestDispatcher("/employees/my-profile.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("emplogin");

        Employee emp = new Employee();

        emp.setEmail(email);
        emp.setFirstName(request.getParameter("firstName"));
        emp.setLastName(request.getParameter("lastName"));
        emp.setGender(request.getParameter("gender"));

        // ✅ DOB FIX (already correct)
        String dobStr = request.getParameter("dob");
        if (dobStr != null && !dobStr.isEmpty()) {
            emp.setDob(java.sql.Date.valueOf(dobStr));
        }

        emp.setDepartment(request.getParameter("department"));
        emp.setAddress(request.getParameter("address"));
        emp.setCity(request.getParameter("city"));
        emp.setCountry(request.getParameter("country"));
        emp.setPhoneNumber(request.getParameter("mobileno"));

        EmployeeDAO dao = new EmployeeDAO();
        boolean status = dao.updateEmployee(emp);

        if (status) {
            request.setAttribute("msg", "Profile updated successfully");
        } else {
            request.setAttribute("error", "Update failed");
        }

        doGet(request, response);
    }
}