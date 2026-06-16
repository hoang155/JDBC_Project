package dao.impl;

import dao.IAdminDAO;
import utils.DBUtil;

public class AdminDAOImpl implements IAdminDAO {
    @Override
    public model.Admin login(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        try (java.sql.Connection conn = DBUtil.getConnection();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            try (java.sql.ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    model.Admin admin = new model.Admin();
                    admin.setId(rs.getInt("id"));
                    admin.setUsername(rs.getString("username"));
                    admin.setPassword(rs.getString("password"));
                    return admin;
                }
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
