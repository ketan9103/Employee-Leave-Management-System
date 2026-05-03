package com.lms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lms.dao.EmployeeDAO;

@WebServlet("/recoverPassword")
public class PasswordRecoveryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("password-recovery.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        EmployeeDAO dao = new EmployeeDAO();

        // STEP 1 → VERIFY USER
        if ("verify".equals(action)) {

            String email = request.getParameter("emailid");
            String empid = request.getParameter("empid");

            int dbId = dao.verifyEmployee(email, empid);

            if (dbId > 0) {
                session.setAttribute("empid", dbId);
                request.setAttribute("step", "reset");
            } else {
                request.setAttribute("error", "Sorry, Invalid Details.");
            }
        }

        // STEP 2 → CHANGE PASSWORD
        else if ("change".equals(action)) {

            String newPassword = request.getParameter("newpassword");
            String confirmPassword = request.getParameter("confirmpassword");

            if (!newPassword.equals(confirmPassword)) {
                request.setAttribute("error", "Passwords do not match!");
            } else {

                int empid = (int) session.getAttribute("empid");

                boolean updated = dao.updatePasswordById(empid, newPassword);

                if (updated) {
                    request.setAttribute("msg", "Your Password has been recovered.");
                } else {
                    request.setAttribute("error", "Something went wrong.");
                }
            }
        }

        request.getRequestDispatcher("password-recovery.jsp")
               .forward(request, response);
    }
}