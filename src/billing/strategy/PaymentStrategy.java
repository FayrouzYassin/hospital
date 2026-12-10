package billing.strategy;

import billing.model.Invoice;

public interface PaymentStrategy {
    PaymentResult processPayment(Invoice invoice, double amount, String paymentDetails);
}
