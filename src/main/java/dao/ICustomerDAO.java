package dao;

import model.Customer;

import java.util.List;

public interface ICustomerDAO {
    List<Customer> getAll();
    boolean add(Customer customer);
    boolean update(Customer customer);
    boolean delete(int id);
}
