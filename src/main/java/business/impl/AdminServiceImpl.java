package business.impl;

import dao.IAdminDAO;
import dao.impl.AdminDAOImpl;
import model.Admin;

public class AdminServiceImpl implements business.IAdminService {
    private IAdminDAO adminDAO =  new AdminDAOImpl();

    @Override
    public Admin login(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return null;
        }
        return adminDAO.login(username, password);
    }
}
