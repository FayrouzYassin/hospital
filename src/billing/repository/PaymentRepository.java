package billing.repository;

import billing.model.Payment;
import java.util.List;

public interface PaymentRepository {
    void save(Payment payment);
    Payment findById(int id);
    List<Payment> findAll();
    void update(Payment payment);
}
