package com.company.servlet;

import com.company.dao.ProductDAO;
import com.company.model.Product;
import com.company.model.User;
import com.company.util.UIHelper;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AddProductServlet extends HttpServlet {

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
        out.println(UIHelper.pageStart("Add Product"));
        out.println(UIHelper.navbar(user.getFullname(), user.getRole()));
        out.println("<div class='container'><div class='card' style='max-width:500px;margin:40px auto;'>");
        out.println("<h2>&#128230; Add Product</h2>");

        String msg = request.getParameter("msg");
        if ("ok".equals(msg)) out.println("<p class='msg-success'>&#10003; Product added successfully!</p>");
        else if ("dup".equals(msg)) out.println("<p class='msg-error'>&#10007; Product ID already exists.</p>");
        else if ("nosup".equals(msg)) out.println("<p class='msg-error'>&#10007; Supplier ID not found.</p>");
        else if ("err".equals(msg)) out.println("<p class='msg-error'>&#10007; Server error. Check inputs.</p>");

        out.println("<form method='post'>");
        out.println("<label>Product ID</label><input type='text' name='productId' required>");
        out.println("<label>Name</label><input type='text' name='name' required>");
        out.println("<label>Supplier ID</label><input type='text' name='supplierId' required>");
        out.println("<label>Stock Available</label><input type='number' name='stock' min='0' required>");
        out.println("<label>Unit Price (&#8377;)</label><input type='number' step='0.01' name='price' min='0' required>");
        out.println("<label>Last Supply Date</label><input type='date' name='date' required>");
        out.println("<button type='submit' class='btn btn-primary' style='width:100%;'>Add Product</button>");
        out.println("</form>");
        out.println("<br><a href='DashboardServlet' class='btn btn-info' style='width:100%;text-align:center;'>&#8592; Dashboard</a>");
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

        String productId = request.getParameter("productId");
        String name = request.getParameter("name");
        String supplierId = request.getParameter("supplierId");
        int stock = Integer.parseInt(request.getParameter("stock"));
        double price = Double.parseDouble(request.getParameter("price"));
        String dateStr = request.getParameter("date");

        try {
            Date lastSupplyDate = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
            ProductDAO dao = new ProductDAO();

            if (dao.isProductExists(productId)) {
                response.sendRedirect("AddProductServlet?msg=dup"); return;
            }
            if (!dao.isSupplierExists(supplierId)) {
                response.sendRedirect("AddProductServlet?msg=nosup"); return;
            }

            Product product = new Product();
            product.setProductId(productId);
            product.setName(name);
            product.setSupplierId(supplierId);
            product.setStockAvailable(stock);
            product.setOpeningStock(stock);
            product.setUnitPrice(price);
            product.setLastSupplyDate(lastSupplyDate);

            boolean added = dao.addProduct(product);
            response.sendRedirect("AddProductServlet?msg=" + (added ? "ok" : "err"));
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("AddProductServlet?msg=err");
        }
    }
}
