package com.lms.admin.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.lms.dao.AdminDAO;
import com.lms.model.Employee;

@WebServlet("/admin/employees")
public class AdminEmployeesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("adminlogin") == null) {
            response.sendRedirect(request.getContextPath() + "/admin/index.jsp");
            return;
        }

        AdminDAO dao = new AdminDAO();

        // handle activate / deactivate
        String id = request.getParameter("id");
        String type = request.getParameter("type");

        if (id != null && type != null) {
            int empId = Integer.parseInt(id);

            if (type.equals("activate")) {
                dao.updateEmployeeStatus(empId, 1);
            } else {
                dao.updateEmployeeStatus(empId, 0);
            }

            response.sendRedirect(request.getContextPath() + "/admin/employees");
            return;
        }

        List<Employee> list = dao.getAllEmployees();

        request.setAttribute("employees", list);
        request.setAttribute("page", "employee");

        request.getRequestDispatcher("/admin/employees.jsp")
               .forward(request, response);
    }
}