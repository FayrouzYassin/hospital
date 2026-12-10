package billing.repository;

import billing.model.Invoice;
import java.util.ArrayList;
import java.util.List;

public class FileInvoiceRepository implements InvoiceRepository {
    private final String filePath;

    public FileInvoiceRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Invoice invoice) {
        // TODO (Member 3)
    }

    @Override
    public Invoice findById(int id) {
        // TODO (Member 3)
        return null;
    }

    @Override
    public List<Invoice> findAll() {
        // TODO (Member 3)
        return new ArrayList<>();
    }

    @Override
    public void update(Invoice invoice) {
        // TODO (Member 3)
    }
}
