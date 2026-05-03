package com.lms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lms.dao.EmployeeDAO;

@WebServlet("/changePassword")
public class ChangePasswordServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		HttpSession session = request.getSession();

		if (session.getAttribute("emplogin") == null) {
			response.sendRedirect("index.jsp");
			return;
		}

		request.getRequestDispatcher("/employees/change-password.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		String email = (String) session.getAttribute("emplogin");

		String currentPassword = request.getParameter("password");
		String newPassword = request.getParameter("newpassword");
		String confirmPassword = request.getParameter("confirmpassword");

		if (!newPassword.equals(confirmPassword)) {
			request.setAttribute("error", "New password and confirm password do not match!");
			doGet(request, response);
			return;
		}

		EmployeeDAO dao = new EmployeeDAO();

		boolean valid = dao.checkPassword(email, currentPassword);

		if (valid) {
			boolean updated = dao.updatePassword(email, newPassword);

			if (updated) {
				request.setAttribute("msg", "Your Password Has Been Updated.");
			} else {
				request.setAttribute("error", "Update failed.");
			}

		} else {
			request.setAttribute("error", "Sorry your current password is wrong!");
		}

		doGet(request, response);
	}
}