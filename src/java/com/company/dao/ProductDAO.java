package com.company.dao;

import com.company.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public boolean isProductExists(String productId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT 1 FROM product WHERE productid=?")) {
            ps.setString(1, productId);
            return ps.executeQuery().next();
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean isSupplierExists(String supplierId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT 1 FROM supplier WHERE supplierid=?")) {
            ps.setString(1, supplierId);
            return ps.executeQuery().next();
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public boolean addProduct(Product product) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "INSERT INTO product(productid,name,supplierid,stockavailable,openingstock,lastsupplydate,unitprice) VALUES(?,?,?,?,?,?,?)")) {
            ps.setString(1, product.getProductId());
            ps.setString(2, product.getName());
            ps.setString(3, product.getSupplierId());
            ps.setInt(4, product.getStockAvailable());
            ps.setInt(5, product.getOpeningStock());
            ps.setDate(6, new java.sql.Date(product.getLastSupplyDate().getTime()));
            ps.setDouble(7, product.getUnitPrice());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public Product getProductById(String productId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM product WHERE productid=?")) {
            ps.setString(1, productId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapProduct(rs);
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean updateStock(String productId, int newStock) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE product SET stockavailable=? WHERE productid=?")) {
            ps.setInt(1, newStock);
            ps.setString(2, productId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public List<Product> getLowStockProducts() {
        return queryProducts("SELECT * FROM product WHERE stockavailable < 50 ORDER BY stockavailable ASC");
    }

    public List<Product> getAllProducts() {
        return queryProducts("SELECT * FROM product ORDER BY name ASC");
    }

    private List<Product> queryProducts(String sql) {
        List<Product> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             ResultSet rs = con.prepareStatement(sql).executeQuery()) {
            while (rs.next()) list.add(mapProduct(rs));
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    private Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setProductId(rs.getString("productid"));
        p.setName(rs.getString("name"));
        p.setSupplierId(rs.getString("supplierid"));
        p.setStockAvailable(rs.getInt("stockavailable"));
        p.setOpeningStock(rs.getInt("openingstock"));
        p.setLastSupplyDate(rs.getDate("lastsupplydate"));
        p.setUnitPrice(rs.getDouble("unitprice"));
        return p;
    }
}
