package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.LeaveType;

@WebServlet("/admin/leave-types")
public class AdminLeaveTypeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        String deleteId = request.getParameter("deleteId");

        if (deleteId != null) {
            dao.deleteLeaveType(Integer.parseInt(deleteId));
            response.sendRedirect(request.getContextPath() + "/admin/leave-types");
            return;
        }

        List<LeaveType> list = dao.getAllLeaveTypes();

        request.setAttribute("leaveTypes", list);
        request.setAttribute("page", "leave");

        request.getRequestDispatcher("/admin/leave-types.jsp")
               .forward(request, response);
    }
}