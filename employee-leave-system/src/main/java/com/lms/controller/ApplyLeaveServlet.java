package com.lms.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lms.dao.LeaveDAO;
import com.lms.model.Leave;

@WebServlet("/applyLeave")
public class ApplyLeaveServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		LeaveDAO dao = new LeaveDAO();
		request.setAttribute("leaveTypes", dao.getLeaveTypes());
		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("emplogin") == null) {
			response.sendRedirect(request.getContextPath() + "/index.jsp");
			return;
		}
		request.getRequestDispatcher("/employees/leave.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);
		String empId = request.getParameter("eid");

		String fromDate = request.getParameter("fromdate");
		String toDate = request.getParameter("todate");
		String type = request.getParameter("leavetype");
		String desc = request.getParameter("description");

		if (fromDate.compareTo(toDate) > 0) {
			request.setAttribute("error", "End date must be after start date");
		} else {

			Leave leave = new Leave();
			leave.setEmpId(empId);
			leave.setFromDate(fromDate);
			leave.setToDate(toDate);
			leave.setLeaveType(type);
			leave.setDescription(desc);

			LeaveDAO dao = new LeaveDAO();

			boolean status = dao.applyLeave(leave);

			if (status) {
				request.setAttribute("msg", "Leave applied successfully");
			} else {
				request.setAttribute("error", "Something went wrong");
			}
		}

		doGet(request, response);
	}
}