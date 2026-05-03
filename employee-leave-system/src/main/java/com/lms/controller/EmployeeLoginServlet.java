package com.lms.controller;

import com.lms.dao.EmployeeDAO;
import com.lms.model.Employee;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/employeeLogin")
public class EmployeeLoginServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    response.sendRedirect("index.jsp");
	}

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String useremail = request.getParameter("useremail");
        String password = request.getParameter("password");

        EmployeeDAO dao = new EmployeeDAO();
        Employee emp = dao.login(useremail, password);

        if (emp != null) {

            if (emp.getStatus() == 0) {
                request.setAttribute("error", "In-Active Account. Contact admin.");
                request.getRequestDispatcher("index.jsp").forward(request, response);
            } else {
                HttpSession session = request.getSession();
                session.setAttribute("eid", emp.getId());
                session.setAttribute("emplogin", useremail);

                response.sendRedirect("applyLeave");
            }

        } else {
            request.setAttribute("error", "Invalid Details");
            request.getRequestDispatcher("../index.jsp").forward(request, response);
        }
    }
}