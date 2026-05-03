package com.lms.admin.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.LeaveType;

@WebServlet("/admin/add-leavetype")
public class AdminAddLeaveTypeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        request.getRequestDispatcher("/admin/add-leavetype.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        String type = request.getParameter("leavetype");
        String desc = request.getParameter("description");

        if(type == null || desc == null || type.trim().isEmpty()){
            request.setAttribute("error", "All fields are required");
            request.getRequestDispatcher("/admin/add-leavetype.jsp").forward(request, response);
            return;
        }

        LeaveType l = new LeaveType();
        l.setLeaveType(type);
        l.setDescription(desc);

        AdminDAO dao = new AdminDAO();

        boolean success = dao.addLeaveType(l);

        if (success) {
            request.setAttribute("msg", "Leave type added successfully");
        } else {
            request.setAttribute("error", "Something went wrong");
        }

        request.getRequestDispatcher("/admin/add-leavetype.jsp")
               .forward(request, response);
    }
}