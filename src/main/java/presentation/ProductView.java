package presentation;

import business.IProductService;
import business.impl.ProductServiceImpl;
import model.Product;
import utils.MenuUtil;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Scanner;

public class ProductView {
    private IProductService productService = new ProductServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    // Hàm tiện ích định dạng tiền VND
    private String formatVND(BigDecimal amount) {
        if (amount == null) return "0 đ";
        DecimalFormat formatter = new DecimalFormat("#,###");
        java.text.DecimalFormatSymbols symbols = formatter.getDecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        formatter.setDecimalFormatSymbols(symbols);
        return formatter.format(amount) + " đ";
    }

    public void menu() {
        while (true) {
            MenuUtil.clearScreen();
            System.out.println("\n================= QUẢN LÝ SẢN PHẨM =================");
            System.out.println("1. Hiển thị danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo hãng (Brand)");
            System.out.println("6. Tìm kiếm sản phẩm theo khoảng giá (Min - Max)");
            System.out.println("7. Cảnh báo sản phẩm sắp hết hàng trong kho (Stock)");
            System.out.println("0. Quay lại menu chính");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: showAllProducts(); break;
                case 2: addProduct(); break;
                case 3: updateProduct(); break;
                case 4: deleteProduct(); break;
                case 5: searchByBrand(); break;
                case 6: searchByPriceRange(); break;
                case 7: checkLowStock(); break;
                case 0: return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private void showAllProducts() {
        List<Product> list = productService.getAllProducts();
        displayList(list);
    }

    private void addProduct() {
        System.out.println("\n--- THÊM MỚI SẢN PHẨM ---");
        System.out.print("Nhập tên điện thoại: ");
        String name = scanner.nextLine();
        System.out.print("Nhập tên hãng (Brand): ");
        String brand = scanner.nextLine();
        System.out.print("Nhập giá bán: ");
        BigDecimal price = new BigDecimal(scanner.nextLine());
        System.out.print("Nhập số lượng trong kho: ");
        int stock = Integer.parseInt(scanner.nextLine());

        Product p = new Product(0, name, brand, price, stock);
        if (productService.saveProduct(p)) {
            System.out.println("Thêm mới sản phẩm thành công!");
        } else {
            System.out.println("Thêm mới thất bại! (Vui lòng kiểm tra lại dữ liệu)");
        }
    }

    private void updateProduct() {
        System.out.println("\n--- CẬP NHẬT SẢN PHẨM ---");
        System.out.print("Nhập ID sản phẩm cần sửa: ");
        int id = Integer.parseInt(scanner.nextLine());
        Product p = productService.getProductById(id);
        if (p == null) {
            System.out.println("Không tìm thấy sản phẩm có ID này!");
            return;
        }

        System.out.print("Nhập tên mới (" + p.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) p.setName(name);

        System.out.print("Nhập hãng mới (" + p.getBrand() + "): ");
        String brand = scanner.nextLine();
        if (!brand.trim().isEmpty()) p.setBrand(brand);

        System.out.print("Nhập giá mới (" + formatVND(p.getPrice()) + "): ");
        String priceStr = scanner.nextLine();
        if (!priceStr.trim().isEmpty()) p.setPrice(new BigDecimal(priceStr));

        System.out.print("Nhập số kho mới (" + p.getStock() + "): ");
        String stockStr = scanner.nextLine();
        if (!stockStr.trim().isEmpty()) p.setStock(Integer.parseInt(stockStr));

        if (productService.editProduct(p)) {
            System.out.println("Cập nhật thông tin thành công!");
        } else {
            System.out.println("Cập nhật thất bại!");
        }
    }

    private void deleteProduct() {
        System.out.println("\n--- XÓA SẢN PHẨM ---");
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (productService.removeProduct(id)) {
            System.out.println("Xóa sản phẩm thành công!");
        } else {
            System.out.println("Xóa thất bại! Có thể sản phẩm đang nằm trong hóa đơn nào đó.");
        }
    }

    private void searchByBrand() {
        System.out.print("Nhập tên hãng muốn tìm kiếm: ");
        String brand = scanner.nextLine();
        List<Product> list = productService.findByBrand(brand);
        displayList(list);
    }

    // ================= FUNCTION 6: TÌM THEO KHOẢNG GIÁ =================
    private void searchByPriceRange() {
        System.out.println("\n--- TÌM KIẾM THEO KHOẢNG GIÁ ---");
        System.out.print("Nhập giá thấp nhất (Min): ");
        double min = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhập giá cao nhất (Max): ");
        double max = Double.parseDouble(scanner.nextLine());

        List<Product> list = productService.findByPrice(min, max);
        System.out.println("\n🔍 Kết quả tìm kiếm từ " + formatVND(BigDecimal.valueOf(min)) + " đến " + formatVND(BigDecimal.valueOf(max)) + ":");
        displayList(list);
    }

    // ================= FUNCTION 7: TÌM THEO SỐ LƯỢNG KHO (CẢNH BÁO SẮP HẾT HÀNG) =================
    private void checkLowStock() {
        System.out.println("\n--- CẢNH BÁO SẢN PHẨM SẮP HẾT HÀNG ---");
        System.out.print("Nhập mức giới hạn tồn kho cần kiểm tra (Ví dụ: 5): ");
        int maxStock = Integer.parseInt(scanner.nextLine());

        List<Product> list = productService.findByStock(maxStock);
        System.out.println("\n⚠️ Các sản phẩm có số lượng trong kho ít hơn hoặc bằng " + maxStock + " chiếc:");
        displayList(list);
    }

    // Hàm in danh sách chung
    private void displayList(List<Product> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("Không có sản phẩm nào khớp với điều kiện.");
            return;
        }
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-6s | %-25s | %-15s | %-15s | %-10s\n", "ID", "Tên điện thoại", "Hãng", "Giá bán", "Tồn kho");
        System.out.println("--------------------------------------------------------------------------------");
        for (Product p : list) {
            System.out.printf("%-6d | %-25s | %-15s | %-15s | %-10d\n",
                    p.getId(), p.getName(), p.getBrand(), formatVND(p.getPrice()), p.getStock());
        }
        System.out.println("--------------------------------------------------------------------------------");
    }
}
