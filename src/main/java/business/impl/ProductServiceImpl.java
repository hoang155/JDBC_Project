package business.impl;

import business.IProductService;
import dao.IProductDAO;
import dao.impl.ProductDAOImpl;
import model.Product;

import java.util.List;

public class ProductServiceImpl implements IProductService {
    private IProductDAO productDAO = new ProductDAOImpl();

    @Override
    public List<Product> getAllProducts() {
        return productDAO.getAll();
    }

    @Override
    public Product getProductById(int id) {
        return productDAO.getById(id);
    }

    @Override
    public boolean saveProduct(Product product) {
        // Business Logic: Giá sản phẩm và số lượng kho không được âm
        if (product.getPrice().doubleValue() < 0 || product.getStock() < 0) {
            return false;
        }
        return productDAO.add(product);
    }

    @Override
    public boolean editProduct(Product product) {
        if (product.getPrice().doubleValue() < 0 || product.getStock() < 0) {
            return false;
        }
        return productDAO.update(product);
    }

    @Override
    public boolean removeProduct(int id) {
        return productDAO.delete(id);
    }

    @Override
    public List<Product> findByBrand(String brand) {
        return productDAO.getByBrand(brand);
    }

    @Override
    public List<Product> findByPrice(double min, double max) {
        return productDAO.getByPriceRange(min, max);
    }

    @Override
    public List<Product> findByStock(int maxStock) {
        return productDAO.getByStockLessThan(maxStock);
    }
}
