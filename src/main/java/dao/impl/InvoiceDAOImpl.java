package dao.impl;

import dao.IInvoiceDAO;
import model.Invoice;
import model.InvoiceDetail;
import utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAOImpl implements IInvoiceDAO {
    @Override
    public java.util.List<model.Invoice> getAll() {
        List<model.Invoice> list = new ArrayList<>();
        String sql = "SELECT i.id, c.name as customer_name, i.created_at, i.total_amount FROM invoice i LEFT JOIN customer c ON i.customer_id = c.id ORDER BY i.id";
        try (Connection conn = DBUtil.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Invoice inv = new Invoice();
                inv.setId(rs.getInt("id")); inv.setCustomerName(rs.getString("customer_name"));
                inv.setCreatedAt(rs.getTimestamp("created_at")); inv.setTotalAmount(rs.getBigDecimal("total_amount"));
                list.add(inv);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public boolean createInvoiceTransaction(model.Invoice invoice, java.util.List<model.InvoiceDetail> details) {
        Connection conn = DBUtil.getConnection();
        try {
            conn.setAutoCommit(false);
            String sqlInv = "INSERT INTO invoice (customer_id, total_amount) VALUES (?, ?) RETURNING id";
            PreparedStatement pInv = conn.prepareStatement(sqlInv);
            if (invoice.getCustomerId() == null) pInv.setNull(1, Types.INTEGER);
            else pInv.setInt(1, invoice.getCustomerId());
            pInv.setBigDecimal(2, invoice.getTotalAmount());
            ResultSet rs = pInv.executeQuery(); rs.next();
            int newId = rs.getInt(1);

            String sqlDetail = "INSERT INTO invoice_details (invoice_id, product_id, quantity, unit_price) VALUES (?, ?, ?, ?)";
            String sqlStock = "UPDATE product SET stock = stock - ? WHERE id = ?";
            PreparedStatement pDetail = conn.prepareStatement(sqlDetail);
            PreparedStatement pStock = conn.prepareStatement(sqlStock);

            for (InvoiceDetail d : details) {
                pDetail.setInt(1, newId); pDetail.setInt(2, d.getProductId());
                pDetail.setInt(3, d.getQuantity()); pDetail.setBigDecimal(4, d.getUnitPrice());
                pDetail.addBatch();

                pStock.setInt(1, d.getQuantity()); pStock.setInt(2, d.getProductId());
                pStock.addBatch();
            }
            pDetail.executeBatch(); pStock.executeBatch();
            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ignored) {}
            return false;
        } finally {
            DBUtil.closeConnection(conn);
        }
    }

    @Override
    public java.util.List<model.Invoice> getByCustomerName(String name) {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT i.id, c.name, i.created_at, i.total_amount FROM invoice i JOIN customer c ON i.customer_id = c.id WHERE c.name ILIKE ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name + "%"); ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Invoice inv = new Invoice(); inv.setId(rs.getInt("id"));
                inv.setCustomerName(rs.getString("name"));
                inv.setCreatedAt(rs.getTimestamp("created_at"));
                inv.setTotalAmount(rs.getBigDecimal("total_amount"));
                list.add(inv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public java.util.List<model.Invoice> getByDate(String dateStr) {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT i.id, c.name, i.created_at, i.total_amount FROM invoice i LEFT JOIN customer c ON i.customer_id = c.id WHERE i.created_at::date = CAST(? AS DATE)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, dateStr); ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Invoice inv = new Invoice(); inv.setId(rs.getInt("id"));
                inv.setCustomerName(rs.getString("name"));
                inv.setCreatedAt(rs.getTimestamp("created_at"));
                inv.setTotalAmount(rs.getBigDecimal("total_amount"));
                list.add(inv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public double getRevenueByDay(String date) {
        String sql = "SELECT SUM(total_amount) FROM invoice WHERE created_at::date = CAST(? AS DATE)";
        return fetchSum(sql, date, true);
    }

    @Override
    public double getRevenueByMonth(String month, String year) {
        String sql = "SELECT SUM(total_amount) FROM invoice WHERE EXTRACT(MONTH FROM created_at) = CAST(? AS INTEGER) AND EXTRACT(YEAR FROM created_at) = CAST(? AS INTEGER)";
        return fetchSum(sql, null, false);
    }

    @Override
    public double getRevenueByYear(String year) {
        String sql = "SELECT SUM(total_amount) FROM invoice WHERE EXTRACT(YEAR FROM created_at) = CAST(? AS INTEGER)";
        return fetchSum(sql, null, false);
    }

    private double fetchSum(String sql, String param, boolean hasParam) {
        try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (hasParam) pstmt.setString(1, param);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
