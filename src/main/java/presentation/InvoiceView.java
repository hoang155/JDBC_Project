package presentation;

import business.IInvoiceService;
import business.impl.InvoiceServiceImpl;
import model.Invoice;
import utils.MenuUtil;

import java.util.Scanner;

public class InvoiceView {
    private IInvoiceService invoiceService = new InvoiceServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        MenuUtil.clearScreen();
        System.out.println("\n========== QUẢN LÝ HÓA ĐƠN ==========");
        System.out.println("1. Hiển thị danh sách hóa đơn");
        System.out.println("2. Thêm mới hóa đơn");
        System.out.println("3. Tìm kiếm hóa đơn");
        System.out.println("4. Quay lại menu chính");
        System.out.print("Nhập lựa chọn: ");
        int choice = scanner.nextInt(); scanner.nextLine();

        if (choice == 1) {
            for (Invoice i : invoiceService.getAllInvoices()) {
                System.out.printf("Mã HĐ: %d | Khách: %s | Ngày: %s | Tổng: %.2f\n", i.getId(), i.getCustomerName(), i.getCreatedAt(), i.getTotalAmount());
            }
        }
        // các hàm khác gọi tương tự tầng invoiceService...
    }

    public void displayRevenueMenu() {
        System.out.println("\n========== THỐNG KÊ DOANH THU ==========");
        System.out.println("1. Doanh thu theo ngày");
        System.out.println("2. Doanh thu theo tháng");
        System.out.println("3. Doanh thu theo năm");
        System.out.print("Nhập lựa chọn: ");
        int choice = scanner.nextInt(); scanner.nextLine();

        if (choice == 1) {
            System.out.print("Nhập ngày (YYYY-MM-DD): "); String d = scanner.nextLine();
            System.out.println("💰 Doanh thu: " + invoiceService.getDayRevenue(d));
        } else if (choice == 2) {
            System.out.print("Nhập tháng và năm (MM-YYYY): "); String[] p = scanner.nextLine().split("-");
            System.out.println("💰 Doanh thu: " + invoiceService.getMonthRevenue(p[0], p[1]));
        } else if (choice == 3) {
            System.out.print("Nhập năm (YYYY): "); String y = scanner.nextLine();
            System.out.println("💰 Doanh thu: " + invoiceService.getYearRevenue(y));
        }
    }
}
