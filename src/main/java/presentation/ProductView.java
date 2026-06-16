package presentation;

import business.IProductService;
import business.impl.ProductServiceImpl;
import model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ProductView {
    private IProductService productService = new ProductServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        while (true) {
            System.out.println("\n========== QUẢN LÝ SẢN PHẨM ==========");
            System.out.println("1. Hiển thị danh sách sản phẩm");
            System.out.println("2. Thêm sản phẩm mới");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xóa sản phẩm theo ID");
            System.out.println("5. Tìm kiếm theo Brand");
            System.out.println("6. Tìm kiếm theo khoảng giá");
            System.out.println("7. Tìm kiếm theo tồn kho");
            System.out.println("8. Quay lại menu chính");
            System.out.print("Nhập lựa chọn: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: renderList(productService.getAllProducts()); break;
                case 2:
                    Product p = new Product();
                    System.out.print("Tên sản phẩm: "); p.setName(scanner.nextLine());
                    System.out.print("Brand: "); p.setBrand(scanner.nextLine());
                    System.out.print("Giá: "); p.setPrice(BigDecimal.valueOf(scanner.nextDouble()));
                    System.out.print("Tồn: "); p.setStock(scanner.nextInt());
                    productService.saveProduct(p);
                    break;
                case 4:
                    System.out.print("ID cần xóa: "); int id = scanner.nextInt();
                    productService.removeProduct(id);
                    break;
                case 5:
                    System.out.print("Nhập Brand: "); String brand = scanner.nextLine();
                    renderList(productService.findByBrand(brand));
                    break;
                case 8: return;
                default: System.out.println("Đang hoàn thiện các chức năng khác...");
            }
        }
    }

    private void renderList(List<Product> list) {
        System.out.printf("%-5s %-25s %-15s %-15s %-10s\n", "ID", "Tên", "Hãng", "Giá", "Kho");
        for (Product p : list) {
            System.out.printf("%-5d %-25s %-15s %-15.2f %-10d\n", p.getId(), p.getName(), p.getBrand(), p.getPrice().doubleValue(), p.getStock());
        }
    }
}
