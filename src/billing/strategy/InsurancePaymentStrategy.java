package billing.strategy;

import billing.model.Invoice;

public class InsurancePaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentResult processPayment(Invoice invoice, double amount, String paymentDetails) {
        // TODO (Member 3): Validate insurance claim and process payment
        return new PaymentResult(true, "INS-REF", "Insurance payment recorded");
    }
}
