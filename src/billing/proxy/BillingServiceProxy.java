package billing.proxy;

import auth.model.SystemUser;
import billing.model.Invoice;
import billing.model.Payment;
import common.exception.UnauthorizedOperationException;
import java.util.List;

public class BillingServiceProxy implements BillingOperations {
    private final BillingOperations realService;
    private final SystemUser currentUser;

    public BillingServiceProxy(BillingOperations realService, SystemUser currentUser) {
        this.realService = realService;
        this.currentUser = currentUser;
    }

    private void checkPermission(String permission) {
        if (currentUser == null || !currentUser.hasPermission(permission)) {
            throw new UnauthorizedOperationException("Access denied for permission: " + permission);
        }
    }

    @Override
    public Invoice generateInvoice(int patientId, int consultationId) {
        checkPermission("BILLING_WRITE");
        return realService.generateInvoice(patientId, consultationId);
    }

    @Override
    public Payment processPayment(int invoiceId, double amount, String method) {
        checkPermission("BILLING_WRITE");
        return realService.processPayment(invoiceId, amount, method);
    }

    @Override
    public List<Payment> viewPaymentHistory(int invoiceId) {
        checkPermission("BILLING_READ");
        return realService.viewPaymentHistory(invoiceId);
    }
}
