package dao.impl;

import model.Customer;
import utils.DBUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements dao.ICustomerDAO {
    @Override
    public java.util.List<model.Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer ORDER BY id";
        try (Connection conn = DBUtil.getConnection(); Statement stmt = conn.createStatement(); java.sql.ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Customer(rs.getInt("id"), rs.getString("name"), rs.getString("phone"), rs.getString("email"), rs.getString("address")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public boolean add(model.Customer customer) {
         String sql = "INSERT INTO customer (name, phone, email, address) VALUES (?, ?, ?, ?)";
         try (Connection conn = DBUtil.getConnection(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
             pstmt.setString(1, customer.getName());
             pstmt.setString(2, customer.getPhone());
             pstmt.setString(3, customer.getEmail());
             pstmt.setString(4, customer.getAddress());
             return pstmt.executeUpdate() > 0;
         } catch (SQLException e) {
             return false;
         }
    }

    @Override
    public boolean update(model.Customer customer) {
        String sql = "UPDATE customer SET name = ?, phone = ?, email = ?, address = ? WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getPhone());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getAddress());
            pstmt.setInt(5, customer.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM customer WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
