package com.company.servlet;

import com.company.dao.ProductDAO;
import com.company.dao.SalesDAO;
import com.company.model.Product;
import com.company.model.Sale;
import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;

public class SalesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.html"); return;
        }
        User user = (User) session.getAttribute("user");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println(UIHelper.pageStart("Make Sale"));
        out.println(UIHelper.navbar(user.getFullname(), user.getRole()));
        out.println("<div class='container'><div class='card' style='max-width:500px;margin:40px auto;'>");
        out.println("<h2>&#128179; Make Sale</h2>");

        String msg = request.getParameter("msg");
        if ("notfound".equals(msg)) out.println("<p class='msg-error'>&#10007; Product not found.</p>");
        else if ("nostock".equals(msg)) out.println("<p class='msg-error'>&#10007; Insufficient stock.</p>");
        else if ("err".equals(msg)) out.println("<p class='msg-error'>&#10007; Server error.</p>");

        // Show sale result if present
        String pid = request.getParameter("pid");
        String pname = request.getParameter("pname");
        String qty = request.getParameter("qty");
        String total = request.getParameter("total");
        String remaining = request.getParameter("remaining");
        if ("ok".equals(msg) && pid != null) {
            out.println("<div style='background:#052e16;border-radius:8px;padding:16px;margin-bottom:16px;'>");
            out.println("<p class='msg-success'>&#10003; Sale Successful!</p>");
            out.println("<p>Product: <strong>" + pname + "</strong></p>");
            out.println("<p>Quantity Sold: <strong>" + qty + "</strong></p>");
            out.println("<p>Total: <strong>&#8377;" + total + "</strong></p>");
            out.println("<p>Remaining Stock: <strong>" + remaining + "</strong></p>");
            out.println("</div>");
        }

        out.println("<form method='post'>");
        out.println("<label>Product ID</label><input type='text' name='productId' required>");
        out.println("<label>Quantity</label><input type='number' name='quantity' min='1' required>");
        out.println("<button type='submit' class='btn btn-primary' style='width:100%;'>Sell</button>");
        out.println("</form>");
        out.println("<br><a href='SalesHistoryServlet' class='btn btn-info' style='width:100%;text-align:center;margin-bottom:8px;'>&#128203; Sales History</a>");
        out.println("<a href='DashboardServlet' class='btn btn-info' style='width:100%;text-align:center;'>&#8592; Dashboard</a>");
        out.println("</div></div>");
        out.println(UIHelper.pageEnd());
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.html"); return;
        }
        User user = (User) session.getAttribute("user");

        String productId = request.getParameter("productId");
        int quantity;
        try {
            quantity = Integer.parseInt(request.getParameter("quantity"));
        } catch (NumberFormatException e) {
            response.sendRedirect("SalesServlet?msg=err"); return;
        }

        ProductDAO dao = new ProductDAO();
        Product product = dao.getProductById(productId);

        if (product == null) {
            response.sendRedirect("SalesServlet?msg=notfound"); return;
        }
        if (quantity > product.getStockAvailable()) {
            response.sendRedirect("SalesServlet?msg=nostock"); return;
        }

        int newStock = product.getStockAvailable() - quantity;
        dao.updateStock(productId, newStock);
        double totalPrice = product.getUnitPrice() * quantity;

        Sale sale = new Sale();
        sale.setProductId(productId);
        sale.setProductName(product.getName());
        sale.setSoldBy(user.getFullname());
        sale.setQuantity(quantity);
        sale.setTotalPrice(totalPrice);
        new SalesDAO().recordSale(sale);

        response.sendRedirect("SalesServlet?msg=ok&pid=" + productId +
            "&pname=" + java.net.URLEncoder.encode(product.getName(), "UTF-8") +
            "&qty=" + quantity +
            "&total=" + String.format("%.2f", totalPrice) +
            "&remaining=" + newStock);
    }
}
