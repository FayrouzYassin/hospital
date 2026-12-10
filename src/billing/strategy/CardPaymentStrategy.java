package billing.strategy;

import billing.model.Invoice;

public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public PaymentResult processPayment(Invoice invoice, double amount, String paymentDetails) {
        // TODO (Member 3): Validate card details and process payment
        return new PaymentResult(true, "CARD-REF", "Card payment recorded");
    }
}
