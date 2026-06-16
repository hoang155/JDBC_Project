package business;

import model.Invoice;
import model.InvoiceDetail;

import java.util.List;

public interface IInvoiceService {
    List<Invoice> getAllInvoices();
    boolean createInvoice(Invoice invoice, List<InvoiceDetail> details);
    List<Invoice> searchByCustomer(String name);
    List<Invoice> searchByDate(String dateStr);
    double getDayRevenue(String date);
    double getMonthRevenue(String month, String year);
    double getYearRevenue(String year);
}
