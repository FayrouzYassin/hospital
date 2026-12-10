package billing.repository;

import billing.model.Payment;
import java.util.ArrayList;
import java.util.List;

public class FilePaymentRepository implements PaymentRepository {
    private final String filePath;

    public FilePaymentRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Payment payment) {
        // TODO (Member 3)
    }

    @Override
    public Payment findById(int id) {
        // TODO (Member 3)
        return null;
    }

    @Override
    public List<Payment> findAll() {
        // TODO (Member 3)
        return new ArrayList<>();
    }

    @Override
    public void update(Payment payment) {
        // TODO (Member 3)
    }
}
