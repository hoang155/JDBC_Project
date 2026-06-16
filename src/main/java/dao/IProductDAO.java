package dao;

import model.Product;

import java.util.List;

public interface IProductDAO {
    List<Product> getAll();
    Product getById(int id);
    boolean add(Product product);
    boolean update(Product product);
    boolean delete(int id);
    List<Product> getByBrand(String brand);
    List<Product> getByPriceRange(double min, double max);
    List<Product> getByStockLessThan(int maxStock);
}
