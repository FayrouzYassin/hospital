package billing.service;

import billing.model.Payment;
import billing.repository.PaymentRepository;
import billing.strategy.PaymentStrategy;
import common.observer.Observer;
import common.observer.Subject;
import java.util.ArrayList;
import java.util.List;

public class PaymentService implements Subject {
    private final PaymentRepository paymentRepository;
    private PaymentStrategy strategy;
    private final List<Observer> observers = new ArrayList<>();

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public Payment processPayment(int invoiceId, double amount, String method) {
        // TODO (Member 3): Delegate to strategy, save payment, notifyObservers()
        return null;
    }

    public List<Payment> getPaymentHistory(int invoiceId) {
        // TODO (Member 3)
        return new ArrayList<>();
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
