package billing.service;

import billing.model.Invoice;
import billing.repository.InvoiceRepository;
import common.contract.MedicationLookup;
import common.observer.Observer;
import common.observer.Subject;
import java.util.ArrayList;
import java.util.List;

public class BillingService implements Subject {
    private final InvoiceRepository invoiceRepository;
    private final MedicationLookup medicationLookup;
    private final PaymentService paymentService;
    private final List<Observer> observers = new ArrayList<>();

    public BillingService(InvoiceRepository invoiceRepository, MedicationLookup medicationLookup, PaymentService paymentService) {
        this.invoiceRepository = invoiceRepository;
        this.medicationLookup = medicationLookup;
        this.paymentService = paymentService;
    }

    public Invoice generateInvoice(int patientId, int consultationId) {
        // TODO (Member 3)
        return null;
    }

    public double calculateTotal(Invoice invoice) {
        // TODO (Member 3)
        return 0.0;
    }

    public double calculateRemainingBalance(Invoice invoice) {
        // TODO (Member 3)
        return 0.0;
    }

    public void applyDiscount(int invoiceId, double discount) {
        // TODO (Member 3)
    }

    public void addMedicationCharge(int patientId, int consultationId, String description, int quantity, double unitPrice) {
        // TODO (Member 3)
    }

    public Invoice findInvoiceById(int id) {
        return invoiceRepository.findById(id);
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}
