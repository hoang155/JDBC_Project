package presentation;

import business.ICustomerService;
import business.impl.CustomerServiceImpl;
import model.Customer;
import utils.MenuUtil;

import java.util.List;
import java.util.Scanner;

public class CustomerView   {
    private ICustomerService customerService = new CustomerServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void menu(Scanner scanner) {
        this.scanner = scanner;
        while (true) {
            MenuUtil.clearScreen();
            System.out.println("\n================= QUẢN LÝ KHÁCH HÀNG =================");
            System.out.println("1. Hiển thị danh sách khách hàng");
            System.out.println("2. Thêm mới thông tin khách hàng");
            System.out.println("3. Sửa thông tin khách hàng");
            System.out.println("4. Xóa khách hàng");
            System.out.println("0. Quay lại menu chính");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: showAllCustomers(); break;
                case 2: addCustomer(); break;
                case 3: updateCustomer(); break;
                case 4: deleteCustomer(); break;
                case 0: return;
                default: System.out.println("❌ Lựa chọn không hợp lệ!");
            }
        }
    }

    private void showAllCustomers() {
        List<Customer> list = customerService.getAllCustomers();
        if (list == null || list.isEmpty()) {
            System.out.println("Danh sách khách hàng trống.");
            return;
        }
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("%-6s | %-25s | %-15s | %-20s\n", "ID", "Tên khách hàng", "Số điện thoại", "Email");
        System.out.println("-------------------------------------------------------------------------");
        for (Customer c : list) {
            System.out.printf("%-6d | %-25s | %-15s | %-20s\n",
                    c.getId(), c.getName(), c.getPhone(), c.getEmail());
        }
        System.out.println("-------------------------------------------------------------------------");
    }

    private void addCustomer() {
        System.out.println("\n--- THÊM MỚI KHÁCH HÀNG ---");
        System.out.print("Nhập tên khách hàng: ");
        String name = scanner.nextLine();
        System.out.print("Nhập số điện thoại: ");
        String phone = scanner.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String address = scanner.nextLine();
        System.out.print("Nhập email: ");
        String email = scanner.nextLine();

        Customer c = new Customer(0, name, phone, address, email);
        if (customerService.saveCustomer(c)) {
            System.out.println("Thêm mới khách hàng thành công!");
        } else {
            System.out.println("Thêm mới thất bại! Tên không được để trống.");
        }
    }

    private void updateCustomer() {
        System.out.println("\n--- CẬP NHẬT THÔNG TIN KHÁCH HÀNG ---");
        System.out.print("Nhập ID khách hàng cần sửa: ");
        int id = Integer.parseInt(scanner.nextLine());

        // Đoạn này trong dự án thực tế nên lấy đối tượng cũ ra check,
        // ở đây ta lấy toàn bộ danh sách để tìm đối tượng khớp ID
        List<Customer> list = customerService.getAllCustomers();
        Customer target = null;
        for(Customer c : list) {
            if(c.getId() == id) {
                target = c;
                break;
            }
        }

        if (target == null) {
            System.out.println("Không tìm thấy khách hàng có ID: " + id);
            return;
        }

        System.out.print("Nhập tên mới (" + target.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) target.setName(name);

        System.out.print("Nhập số điện thoại mới (" + target.getPhone() + "): ");
        String phone = scanner.nextLine();
        if (!phone.trim().isEmpty()) target.setPhone(phone);

        System.out.print("Nhập email mới (" + target.getEmail() + "): ");
        String email = scanner.nextLine();
        if (!email.trim().isEmpty()) target.setEmail(email);

        if (customerService.editCustomer(target)) {
            System.out.println("Cập nhật thông tin khách hàng thành công!");
        } else {
            System.out.println("Cập nhật thất bại!");
        }
    }

    private void deleteCustomer() {
        System.out.println("\n--- XÓA KHÁCH HÀNG ---");
        System.out.print("Nhập ID khách hàng cần xóa: ");
        int id = Integer.parseInt(scanner.nextLine());
        if (customerService.removeCustomer(id)) {
            System.out.println("Xóa khách hàng thành công!");
        } else {
            System.out.println("Xóa thất bại! Khách hàng này có thể đã có lịch sử mua hàng (hóa đơn).");
        }
    }
}
