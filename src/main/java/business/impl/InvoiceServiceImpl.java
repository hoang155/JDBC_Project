package business.impl;

import dao.IInvoiceDAO;
import dao.impl.InvoiceDAOImpl;
import model.Invoice;
import model.InvoiceDetail;

import java.util.List;

public class InvoiceServiceImpl implements business.IInvoiceService {
    private IInvoiceDAO invoiceDAO = new InvoiceDAOImpl();
    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceDAO.getAll();
    }

    @Override
    public boolean createInvoice(Invoice invoice, List<InvoiceDetail> details) {
        // Nghiệp vụ: Hóa đơn phải có ít nhất 1 sản phẩm mới cho tạo
        if (details == null || details.isEmpty()) {
            return false;
        }
        return invoiceDAO.createInvoiceTransaction(invoice, details);
    }

    @Override
    public List<Invoice> searchByCustomer(String name) {
        return invoiceDAO.getByCustomerName(name);
    }

    @Override
    public List<Invoice> searchByDate(String dateStr) {
        return invoiceDAO.getByDate(dateStr);
    }

    @Override
    public double getDayRevenue(String date) {
        return invoiceDAO.getRevenueByDay(date);
    }

    @Override
    public double getMonthRevenue(String month, String year) {
        return invoiceDAO.getRevenueByMonth(month, year);
    }

    @Override
    public double getYearRevenue(String year) {
        return invoiceDAO.getRevenueByYear(year);
    }
}
