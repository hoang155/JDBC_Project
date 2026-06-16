package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
        public static final String URL = "jdbc:postgresql://localhost:5432/phone_shop_database";
        public static final String USERNAME = "postgres";
        public static final String PASSWORD = "152052003";
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            System.out.println("❌ Lỗi kết nối Database: " + e.getMessage());
            return null;
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ignored) {}
        }
    }

    // === HÀM KIỂM TRA KẾT NỐI (TEST CONNECTION) ===
    public static void main(String[] args) {
        System.out.println("🔄 Đang tiến hành kiểm tra kết nối tới PostgreSQL...");
        Connection conn = DBUtil.getConnection();

        if (conn != null) {
            System.out.println("🎉 🎉 🎉 CHÚC MỪNG! Kết nối Database thành công rực rỡ!");
            // Đóng kết nối sau khi test xong để tránh rò rỉ bộ nhớ (Connection leak)
            DBUtil.closeConnection(conn);
        } else {
            System.out.println("😭 KẾT NỐI THẤT BẠI! Vui lòng kiểm tra lại:");
            System.out.println("1. Dịch vụ PostgreSQL đã được Khởi động (Start) chưa?");
            System.out.println("2. Cổng (Port) 5123 hoặc 5432 đã đúng chưa?");
            System.out.println("3. Tên Database, User hoặc Password có bị gõ sai không?");
        }
    }
}
