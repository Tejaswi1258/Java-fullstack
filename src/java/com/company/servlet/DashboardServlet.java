package com.company.servlet;

import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.html");
            return;
        }

        User user = (User) session.getAttribute("user");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println(UIHelper.pageStart("Dashboard"));
        out.println(UIHelper.navbar(user.getFullname(), user.getRole()));
        out.println("<div class='container'>");
        out.println("<div class='card'>");
        out.println("<h2>Welcome, " + user.getFullname() + "</h2>");
        out.println("<div class='grid'>");

        switch (user.getRole()) {
            case "DEO":
                out.println(menuBtn("&#128230;", "Add Product", "AddProductServlet"));
                break;
            case "POS":
                out.println(menuBtn("&#128179;", "Make Sale", "SalesServlet"));
                out.println(menuBtn("&#128203;", "Sales History", "SalesHistoryServlet"));
                break;
            case "MGR":
                out.println(menuBtn("&#9888;", "Low Stock Alert", "LowStockServlet"));
                out.println(menuBtn("&#128202;", "All Products", "AllProductsServlet"));
                out.println(menuBtn("&#128203;", "Sales Report", "SalesHistoryServlet"));
                break;
        }

        out.println("</div></div></div>");
        out.println(UIHelper.pageEnd());
    }

    private String menuBtn(String icon, String label, String href) {
        return "<a href='" + href + "' class='dash-btn'><span>" + icon + "</span>" + label + "</a>";
    }
}
