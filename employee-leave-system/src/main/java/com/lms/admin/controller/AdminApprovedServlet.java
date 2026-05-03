package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Leave;

@WebServlet("/admin/approved")
public class AdminApprovedServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        // ✅ ONLY CHANGE: status = 1
        List<Leave> list = dao.getLeavesByStatus(1);

        request.setAttribute("leaves", list);
        request.setAttribute("page", "manage-leave");

        request.getRequestDispatcher("/admin/approved.jsp")
               .forward(request, response);
    }
}