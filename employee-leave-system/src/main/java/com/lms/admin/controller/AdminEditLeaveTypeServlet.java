package com.lms.admin.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.LeaveType;

@WebServlet("/admin/edit-leavetype")
public class AdminEditLeaveTypeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        String idParam = request.getParameter("lid");

        if (idParam == null) {
            response.sendRedirect(request.getContextPath() + "/admin/leave-section");
            return;
        }

        int id = Integer.parseInt(idParam);

        AdminDAO dao = new AdminDAO();
        LeaveType l = dao.getLeaveTypeById(id);

        request.setAttribute("leave", l);

        request.getRequestDispatcher("/admin/edit-leavetype.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("lid"));
        String type = request.getParameter("leavetype");
        String desc = request.getParameter("description");

        LeaveType l = new LeaveType();
        l.setId(id);
        l.setLeaveType(type);
        l.setDescription(desc);

        AdminDAO dao = new AdminDAO();

        boolean success = dao.updateLeaveType(l);

        if (success) {
            request.setAttribute("msg", "Leave type updated successfully");
        } else {
            request.setAttribute("error", "Update failed");
        }

        request.setAttribute("leave", l);

        request.getRequestDispatcher("/admin/edit-leavetype.jsp")
               .forward(request, response);
    }
}