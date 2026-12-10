package billing.repository;

import billing.model.Invoice;
import java.util.List;

public interface InvoiceRepository {
    void save(Invoice invoice);
    Invoice findById(int id);
    List<Invoice> findAll();
    void update(Invoice invoice);
}
