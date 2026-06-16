package dao.impl;

import model.Product;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements dao.IProductDAO {
     @Override
    public java.util.List<model.Product> getAll() {
         List<Product> list = new ArrayList<>();
         String sql = "SELECT * FROM product ORDER BY id";
         try (Connection conn = DBUtil.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
             while (rs.next()) {
                 list.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getBigDecimal("price"), rs.getInt("stock")));
             }
         } catch (SQLException e) { e.printStackTrace(); }
         return list;
    }

    @Override
    public model.Product getById(int id) {
        String sql = "SELECT * FROM product WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return new Product(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getBigDecimal("price"), rs.getInt("stock"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public boolean add(model.Product product) {
        String sql = "INSERT INTO product (name, brand, price, stock) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getBrand());
            pstmt.setBigDecimal(3, product.getPrice());
            pstmt.setInt(4, product.getStock());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean update(model.Product product) {
        String sql = "UPDATE product SET name = ?, brand = ?, price = ?, stock = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getBrand());
            pstmt.setBigDecimal(3, product.getPrice());
            pstmt.setInt(4, product.getStock());
            pstmt.setInt(5, product.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM product WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public java.util.List<model.Product> getByBrand(String brand) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE brand ILIKE ? ORDER BY id";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + brand + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getBigDecimal("price"), rs.getInt("stock")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public java.util.List<model.Product> getByPriceRange(double min, double max) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE price BETWEEN ? AND ? ORDER BY id";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setBigDecimal(1, new java.math.BigDecimal(min));
            pstmt.setBigDecimal(2, new java.math.BigDecimal(max));
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getBigDecimal("price"), rs.getInt("stock")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public java.util.List<model.Product> getByStockLessThan(int maxStock) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM product WHERE stock < ? ORDER BY id";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, maxStock);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new Product(rs.getInt("id"), rs.getString("name"), rs.getString("brand"), rs.getBigDecimal("price"), rs.getInt("stock")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
