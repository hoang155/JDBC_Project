package utils;

import java.math.BigDecimal;
import java.text.DecimalFormat;

public class FormatUtil {
    public static String formatVND(BigDecimal amount) {
        if (amount == null) return "0 đ";

        // Cấu hình định dạng: dấu phân cách hàng nghìn là dấu chấm
        DecimalFormat formatter = new DecimalFormat("#,###");

        // Thay đổi ký hiệu mặc định (đổi dấu phẩy của hệ Mỹ thành dấu chấm của VN)
        java.text.DecimalFormatSymbols symbols = formatter.getDecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        formatter.setDecimalFormatSymbols(symbols);

        return formatter.format(amount) + " đ";
    }
}
