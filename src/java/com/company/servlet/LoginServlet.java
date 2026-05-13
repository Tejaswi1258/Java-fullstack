package com.company.servlet;

import com.company.dao.UserDAO;
import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userid = request.getParameter("userid");
        String password = request.getParameter("password");

        User user = new UserDAO().validateUser(userid, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("DashboardServlet");
        } else {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println(UIHelper.pageStart("Login"));
            out.println("<div style='display:flex;justify-content:center;align-items:center;min-height:100vh;'>");
            out.println("<div class='card' style='width:360px;'>");
            out.println("<h2 style='text-align:center;'>&#128230; InventoryApp</h2>");
            out.println("<p class='msg-error' style='text-align:center;'>Invalid credentials. Please try again.</p>");
            out.println("<a href='index.html' class='btn btn-primary' style='width:100%;text-align:center;'>Back to Login</a>");
            out.println("</div></div>");
            out.println(UIHelper.pageEnd());
        }
    }
}
