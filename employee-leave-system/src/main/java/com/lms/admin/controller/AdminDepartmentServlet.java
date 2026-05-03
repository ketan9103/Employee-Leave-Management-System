package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Department;

@WebServlet("/admin/departments")
public class AdminDepartmentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        // DELETE
        String deleteId = request.getParameter("deleteId");

        if (deleteId != null) {
            dao.deleteDepartment(Integer.parseInt(deleteId));
            response.sendRedirect(request.getContextPath() + "/admin/departments");
            return;
        }

        List<Department> list = dao.getAllDepartments();

        request.setAttribute("departments", list);
        request.setAttribute("page", "department");

        request.getRequestDispatcher("/admin/departments.jsp")
               .forward(request, response);
    }
}