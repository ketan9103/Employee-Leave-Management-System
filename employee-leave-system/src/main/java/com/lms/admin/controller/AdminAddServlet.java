package com.lms.admin.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Admin;

@WebServlet("/admin/add-admin")
public class AdminAddServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/admin/add-admin.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Admin a = new Admin();
        a.setFullName(fullname);
        a.setEmail(email);
        a.setUserName(username);
        a.setPassword(password);

        AdminDAO dao = new AdminDAO();

        boolean success = dao.addAdmin(a);

        if(success){
            request.setAttribute("msg", "Admin added successfully");
        } else {
            request.setAttribute("error", "Error occurred");
        }

        request.getRequestDispatcher("/admin/add-admin.jsp")
               .forward(request, response);
    }
}