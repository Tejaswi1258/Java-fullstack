package com.company.servlet;

import com.company.dao.ProductDAO;
import com.company.model.Product;
import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.List;

public class LowStockServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.html"); return;
        }
        User user = (User) session.getAttribute("user");

        List<Product> lowStock = new ProductDAO().getLowStockProducts();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println(UIHelper.pageStart("Low Stock Alert"));
        out.println(UIHelper.navbar(user.getFullname(), user.getRole()));
        out.println("<div class='container'><div class='card'>");
        out.println("<h2>&#9888; Low Stock Alert <span style='font-size:.9rem;color:var(--muted);'>(stock &lt; 50)</span></h2>");

        if (lowStock.isEmpty()) {
            out.println("<p style='color:var(--success);font-weight:600;'>&#10003; All products have sufficient stock.</p>");
        } else {
            out.println("<table><tr><th>Product ID</th><th>Name</th><th>Stock</th><th>Status</th></tr>");
            for (Product p : lowStock) {
                String level = p.getStockAvailable() == 0 ? "Out of Stock" : "Low Stock";
                out.println("<tr><td>" + p.getProductId() + "</td><td>" + p.getName() +
                    "</td><td>" + p.getStockAvailable() +
                    "</td><td><span class='badge badge-warn'>" + level + "</span></td></tr>");
            }
            out.println("</table>");
        }

        out.println("<br><a href='DashboardServlet' class='btn btn-info'>&#8592; Dashboard</a>");
        out.println("</div></div>");
        out.println(UIHelper.pageEnd());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
