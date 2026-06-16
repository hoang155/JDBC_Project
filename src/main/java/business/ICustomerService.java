package business;

import model.Customer;

import java.util.List;

public interface ICustomerService {
    List<Customer> getAllCustomers();
    boolean saveCustomer(Customer customer);
    boolean editCustomer(Customer customer);
    boolean removeCustomer(int id);
}
