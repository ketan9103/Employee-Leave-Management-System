package com.lms.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {

            // remove specific attributes (optional)
            session.removeAttribute("emplogin");
            session.removeAttribute("eid");

            // invalidate session (equivalent to session_destroy)
            session.invalidate();
        }

        // redirect to login page
        response.sendRedirect("index.jsp");
    }
}