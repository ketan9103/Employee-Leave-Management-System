package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Admin;

@WebServlet("/admin/manage-admin")
public class AdminManageServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        // 🔥 DELETE LOGIC
        String delId = request.getParameter("del");
        if (delId != null) {
            dao.deleteAdmin(Integer.parseInt(delId));
            request.setAttribute("msg", "Admin deleted successfully");
        }

        List<Admin> list = dao.getAllAdmins();

        request.setAttribute("admins", list);

        request.getRequestDispatcher("/admin/manage-admin.jsp")
               .forward(request, response);
    }
}