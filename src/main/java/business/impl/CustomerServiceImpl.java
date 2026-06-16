package business.impl;

import dao.ICustomerDAO;
import dao.impl.CustomerDAOImpl;
import model.Customer;

import java.util.List;

public class CustomerServiceImpl implements business.ICustomerService {
    private ICustomerDAO customerDAO = new CustomerDAOImpl();
    @Override
    public List<Customer> getAllCustomers() {
        return customerDAO.getAll();
    }

    @Override
    public boolean saveCustomer(Customer customer) {
        // Validate: Tên khách hàng không được để trống
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            return false;
        }
        return customerDAO.add(customer);
    }

    @Override
    public boolean editCustomer(Customer customer) {
        if (customer.getName() == null || customer.getName().trim().isEmpty()) {
            return false;
        }
        return customerDAO.update(customer);
    }

    @Override
    public boolean removeCustomer(int id) {
        return customerDAO.delete(id);
    }
}
