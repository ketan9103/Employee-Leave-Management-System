package com.lms.admin.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Department;

@WebServlet("/admin/edit-department")
public class AdminEditDepartmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        int id = Integer.parseInt(request.getParameter("deptid"));

        AdminDAO dao = new AdminDAO();
        Department d = dao.getDepartmentById(id);

        request.setAttribute("dept", d);

        request.getRequestDispatcher("/admin/edit-department.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("deptid"));
        String name = request.getParameter("departmentname");
        String shortName = request.getParameter("departmentshortname");
        String code = request.getParameter("deptcode");

        Department d = new Department();

        d.setId(id);
        d.setDepartmentName(name);
        d.setShortName(shortName);
        d.setCode(code);

        AdminDAO dao = new AdminDAO();

        boolean success = dao.updateDepartment(d);

        if (success) {
            request.setAttribute("msg", "Department updated successfully");
        } else {
            request.setAttribute("error", "Update failed");
        }

        request.setAttribute("dept", d);

        request.getRequestDispatcher("/admin/edit-department.jsp")
               .forward(request, response);
    }
}