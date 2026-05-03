package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Leave;

@WebServlet("/admin/leave-history")
public class AdminLeaveHistoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        // ✅ ALL DATA
        List<Leave> list = dao.getAllLeaves();

        request.setAttribute("leaves", list);
        request.setAttribute("page", "manage-leave");

        request.getRequestDispatcher("/admin/history.jsp")
               .forward(request, response);
    }
}