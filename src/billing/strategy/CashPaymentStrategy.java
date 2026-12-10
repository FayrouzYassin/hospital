package billing.strategy;

import billing.model.Invoice;

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentResult processPayment(Invoice invoice, double amount, String paymentDetails) {
        // TODO (Member 3): Validate and process cash payment
        return new PaymentResult(true, "CASH-REF", "Cash payment recorded");
    }
}
