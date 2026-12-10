package billing.model;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private int invoiceId;
    private int patientId;
    private int consultationId;
    private List<InvoiceItem> items = new ArrayList<>();
    private double subtotal;
    private double discount;
    private double total;
    private double paidAmount;
    private double remainingBalance;
    private InvoiceStatus status = InvoiceStatus.UNPAID;

    // TODO (Member 3): Add constructors, getters, and setters
}
