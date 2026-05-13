package com.company.servlet;

import com.company.dao.SalesDAO;
import com.company.model.Sale;
import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;

public class SalesHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.html"); return;
        }
        User user = (User) session.getAttribute("user");

        List<Sale> sales = new SalesDAO().getAllSales();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println(UIHelper.pageStart("Sales History"));
        out.println(UIHelper.navbar(user.getFullname(), user.getRole()));
        out.println("<div class='container'><div class='card'>");
        out.println("<h2>&#128203; Sales History</h2>");

        if (sales.isEmpty()) {
            out.println("<p style='color:var(--muted)'>No sales recorded yet.</p>");
        } else {
            out.println("<table><tr><th>#</th><th>Product</th><th>Qty</th><th>Total</th><th>Sold By</th><th>Date</th></tr>");
            for (Sale s : sales) {
                out.println("<tr><td>" + s.getSaleId() + "</td><td>" + s.getProductName() +
                    "</td><td>" + s.getQuantity() + "</td><td>&#8377;" +
                    String.format("%.2f", s.getTotalPrice()) + "</td><td>" + s.getSoldBy() +
                    "</td><td>" + s.getSaleDate() + "</td></tr>");
            }
            out.println("</table>");
        }

        out.println("<br><a href='DashboardServlet' class='btn btn-info'>&#8592; Dashboard</a>");
        out.println("</div></div>");
        out.println(UIHelper.pageEnd());
    }
}
