package utils;

public class MenuUtil {
    public static void clearScreen() {
        try {
            // Kiểm tra nếu hệ điều hành là Windows
            if (System.getProperty("os.name").contains("Windows")) {
                // Chạy lệnh cls của Windows thông qua ProcessBuilder
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // Chạy lệnh clear của Linux/macOS hoặc dùng mã ANSI Escape Code
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Nếu xảy ra lỗi hoặc chạy trên môi trường không hỗ trợ, ta in ra các dòng trống để đẩy chữ cũ lên
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
}
