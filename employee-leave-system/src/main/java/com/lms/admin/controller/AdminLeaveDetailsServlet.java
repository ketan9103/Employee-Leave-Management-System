package com.lms.admin.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Leave;

@WebServlet("/admin/leave-details")
public class AdminLeaveDetailsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        int leaveId = Integer.parseInt(request.getParameter("leaveid"));

        AdminDAO dao = new AdminDAO();

        // mark as read
        dao.markAsRead(leaveId);

        Leave leave = dao.getLeaveDetails(leaveId);

        request.setAttribute("leave", leave);
        request.setAttribute("page", "manage-leave");

        request.getRequestDispatcher("/admin/leave-details.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int leaveId = Integer.parseInt(request.getParameter("leaveid"));
        String description = request.getParameter("description");
        int status = Integer.parseInt(request.getParameter("status"));

        AdminDAO dao = new AdminDAO();

        dao.updateLeaveStatus(leaveId, description, status);

        response.sendRedirect(request.getContextPath() + "/admin/leave-details?leaveid=" + leaveId);
    }
}