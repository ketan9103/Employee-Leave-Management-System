package com.lms.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lms.dao.LeaveDAO;
import com.lms.model.Leave;

@WebServlet("/leaveHistory")
public class LeaveHistoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        if (session.getAttribute("emplogin") == null) {
        		response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }

        int eid = (int) session.getAttribute("eid");

        LeaveDAO dao = new LeaveDAO();
        List<Leave> leaves = dao.getLeavesByEmpId(eid);

        request.setAttribute("leaves", leaves);

        request.getRequestDispatcher("/employees/leave-history.jsp")
               .forward(request, response);
    }
}