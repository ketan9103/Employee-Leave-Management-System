package com.lms.admin.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AdminDAO dao = new AdminDAO();

        boolean isValid = dao.login(username, password);

        if (isValid) {

            HttpSession session = request.getSession();
            session.setAttribute("adminlogin", username);

            response.sendRedirect(request.getContextPath() + "/admin/dashboard");

        } else {

            request.setAttribute("error", "Invalid Details");
            request.getRequestDispatcher("/admin/index.jsp")
                   .forward(request, response);
        }
    }
}