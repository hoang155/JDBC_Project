package dao;

import model.Invoice;
import model.InvoiceDetail;

import java.util.List;

public interface IInvoiceDAO {
    List<Invoice> getAll();
    boolean createInvoiceTransaction(Invoice invoice, List<InvoiceDetail> details);
    List<Invoice> getByCustomerName(String name);
    List<Invoice> getByDate(String dateStr);
    double getRevenueByDay(String date);
    double getRevenueByMonth(String month, String year);
    double getRevenueByYear(String year);
}
