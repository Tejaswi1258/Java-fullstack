package com.company.servlet;

import com.company.dao.DBConnection;
import com.company.model.Product;
import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AllProductsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.html"); return;
        }
        User user = (User) session.getAttribute("user");
        if (!"MGR".equals(user.getRole())) {
            response.sendRedirect("DashboardServlet"); return;
        }

        List<Product> products = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.prepareStatement("SELECT * FROM product ORDER BY name").executeQuery();
            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getString("productid"));
                p.setName(rs.getString("name"));
                p.setSupplierId(rs.getString("supplierid"));
                p.setStockAvailable(rs.getInt("stockavailable"));
                p.setUnitPrice(rs.getDouble("unitprice"));
                products.add(p);
            }
        } catch (Exception e) { e.printStackTrace(); }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println(UIHelper.pageStart("All Products"));
        out.println(UIHelper.navbar(user.getFullname(), user.getRole()));
        out.println("<div class='container'><div class='card'>");
        out.println("<h2>&#128202; All Products</h2>");
        out.println("<table><tr><th>Product ID</th><th>Name</th><th>Supplier</th><th>Stock</th><th>Unit Price</th><th>Status</th></tr>");
        for (Product p : products) {
            String badge = p.getStockAvailable() < 50
                ? "<span class='badge badge-warn'>Low Stock</span>"
                : "<span class='badge badge-ok'>OK</span>";
            out.println("<tr><td>" + p.getProductId() + "</td><td>" + p.getName() +
                "</td><td>" + p.getSupplierId() + "</td><td>" + p.getStockAvailable() +
                "</td><td>&#8377;" + String.format("%.2f", p.getUnitPrice()) +
                "</td><td>" + badge + "</td></tr>");
        }
        out.println("</table>");
        out.println("<br><a href='DashboardServlet' class='btn btn-info'>&#8592; Dashboard</a>");
        out.println("</div></div>");
        out.println(UIHelper.pageEnd());
    }
}
