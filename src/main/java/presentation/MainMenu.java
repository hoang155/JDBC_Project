package presentation;

import dao.IAdminDAO;
import dao.impl.AdminDAOImpl;
import model.Admin;
import utils.MenuUtil;

import java.util.Scanner;

public class MainMenu {
    private Scanner scanner = new Scanner(System.in);
    private IAdminDAO adminDAO = new AdminDAOImpl();
    private boolean loggedIn = false;
    public void start() {
        while (true) {
            MenuUtil.clearScreen();
            System.out.println("\n========== HỆ THỐNG QUẢN LÝ CỬA HÀNG ==========");
            System.out.println("1. Đăng nhập Admin");
            System.out.println("2. Thoát");
            System.out.println("===============================================");
            System.out.print("Nhập lựa chọn: ");
            int choice = inputChoice();

            if (choice == 1) {
                login();
                if (loggedIn) {
                    showMenuAdmin();
                }
            } else if (choice == 2) {
                System.out.println("Tạm biệt!");
                break;
            } else {
                System.out.println("Lựa chọn sai.");
            }
        }
    }
    private void login() {
        System.out.println("\n========== ĐĂNG NHẬP QUẢN TRỊ ==========");
        System.out.print("Tài khoản: ");
        String user = scanner.nextLine();
        System.out.print("Mật khẩu : ");
        String pass = scanner.nextLine();
        Admin admin = adminDAO.login(user, pass);
        if (admin != null) {
            System.out.println("Đăng nhập thành công!");
            loggedIn = true;
        } else {
            System.out.println("Sai thông tin tài khoản!");
            loggedIn = false;
        }
    }

    private void showMenuAdmin() {
        ProductView productView = new ProductView();
        InvoiceView invoiceView = new InvoiceView();
        // Bạn khởi tạo thêm CustomerView tương tự nhé

        while (loggedIn) {
            System.out.println("\n========== MENU CHÍNH ==========");
            System.out.println("1. Quản lý sản phẩm điện thoại");
            System.out.println("2. Quản lý khách hàng");
            System.out.println("3. Quản lý hóa đơn");
            System.out.println("4. Thống kê doanh thu");
            System.out.println("5. Đăng xuất");
            System.out.println("================================");
            System.out.print("Nhập lựa chọn: ");
            int choice = inputChoice();

            switch (choice) {
                case 1:
                    productView.menu();
                    break;
                case 2:
                    System.out.println("Tính năng Quản lý Khách hàng gọi tại đây.");
                    break;
                case 3:
                    invoiceView.displayMenu();
                    break;
                case 4:
                    invoiceView.displayRevenueMenu();
                    break;
                case 5:
                    loggedIn = false;
                    System.out.println("Đã đăng xuất.");
                    break;
                default:
                    System.out.println("Lựa chọn sai.");
            }
        }
    }

    private int inputChoice() {
        try {
            int c = scanner.nextInt();
            scanner.nextLine();
            return c;
        }catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }
}
