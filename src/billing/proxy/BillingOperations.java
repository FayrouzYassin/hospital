package billing.proxy;

import billing.model.Invoice;
import billing.model.Payment;
import java.util.List;

public interface BillingOperations {
    Invoice generateInvoice(int patientId, int consultationId);
    Payment processPayment(int invoiceId, double amount, String method);
    List<Payment> viewPaymentHistory(int invoiceId);
}
