package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Leave;

@WebServlet("/admin/declined")
public class AdminDeclinedServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        // ✅ ONLY CHANGE: status = 2
        List<Leave> list = dao.getLeavesByStatus(2);

        request.setAttribute("leaves", list);
        request.setAttribute("page", "manage-leave");

        request.getRequestDispatcher("/admin/declined.jsp")
               .forward(request, response);
    }
}