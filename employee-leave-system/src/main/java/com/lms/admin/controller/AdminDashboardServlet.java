package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Leave;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        
        // 🔐 Admin session check (same style as your project)
        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        request.setAttribute("leaveTypeCount", dao.getLeaveTypeCount());
        request.setAttribute("employeeCount", dao.getEmployeeCount());
        request.setAttribute("deptCount", dao.getDepartmentCount());
        request.setAttribute("pendingCount", dao.getPendingCount());
        request.setAttribute("declinedCount", dao.getDeclinedCount());
        request.setAttribute("approvedCount", dao.getApprovedCount());

        List<Leave> list = dao.getRecentLeaves();
        request.setAttribute("recentLeaves", list);

        request.getRequestDispatcher("/admin/dashboard.jsp")
               .forward(request, response);
    }
}