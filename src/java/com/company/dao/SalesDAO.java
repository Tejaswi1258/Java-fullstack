package com.company.dao;

import com.company.model.Sale;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalesDAO {

    public boolean recordSale(Sale sale) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO sales(productid, productname, soldby, quantity, totalprice, saledate) VALUES(?,?,?,?,?,?)"
            );
            ps.setString(1, sale.getProductId());
            ps.setString(2, sale.getProductName());
            ps.setString(3, sale.getSoldBy());
            ps.setInt(4, sale.getQuantity());
            ps.setDouble(5, sale.getTotalPrice());
            ps.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public List<Sale> getAllSales() {
        List<Sale> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM sales ORDER BY saledate DESC"
            );
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Sale s = new Sale();
                s.setSaleId(rs.getInt("saleid"));
                s.setProductId(rs.getString("productid"));
                s.setProductName(rs.getString("productname"));
                s.setSoldBy(rs.getString("soldby"));
                s.setQuantity(rs.getInt("quantity"));
                s.setTotalPrice(rs.getDouble("totalprice"));
                s.setSaleDate(rs.getTimestamp("saledate"));
                list.add(s);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
}
