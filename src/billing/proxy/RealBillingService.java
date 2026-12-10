package billing.proxy;

import billing.model.Invoice;
import billing.model.Payment;
import billing.service.BillingService;
import billing.service.PaymentService;
import java.util.List;

public class RealBillingService implements BillingOperations {
    private final BillingService billingService;
    private final PaymentService paymentService;

    public RealBillingService(BillingService billingService, PaymentService paymentService) {
        this.billingService = billingService;
        this.paymentService = paymentService;
    }

    @Override
    public Invoice generateInvoice(int patientId, int consultationId) {
        return billingService.generateInvoice(patientId, consultationId);
    }

    @Override
    public Payment processPayment(int invoiceId, double amount, String method) {
        return paymentService.processPayment(invoiceId, amount, method);
    }

    @Override
    public List<Payment> viewPaymentHistory(int invoiceId) {
        return paymentService.getPaymentHistory(invoiceId);
    }
}
