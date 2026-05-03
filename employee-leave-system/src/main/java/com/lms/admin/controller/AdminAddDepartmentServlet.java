package com.lms.admin.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Department;

@WebServlet("/admin/add-department")
public class AdminAddDepartmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        request.getRequestDispatcher("/admin/add-department.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        String name = request.getParameter("departmentname");
        String shortName = request.getParameter("departmentshortname");
        String code = request.getParameter("deptcode");

        Department d = new Department();

        d.setDepartmentName(name);
        d.setShortName(shortName);   // ✔ IMPORTANT
        d.setCode(code);             // ✔ IMPORTANT

        AdminDAO dao = new AdminDAO();

        boolean success = dao.addDepartment(d);

        if (success) {
            request.setAttribute("msg", "Department created successfully");
        } else {
            request.setAttribute("error", "Something went wrong");
        }

        request.getRequestDispatcher("/admin/add-department.jsp")
               .forward(request, response);
    }
}