package business;

import model.Product;

import java.util.List;

public interface IProductService {
    List<Product> getAllProducts();
    Product getProductById(int id);
    boolean saveProduct(Product product);
    boolean editProduct(Product product);
    boolean removeProduct(int id);
    List<Product> findByBrand(String brand);
    List<Product> findByPrice(double min, double max);
    List<Product> findByStock(int maxStock);
}
