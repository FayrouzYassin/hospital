package pharmacy.service;

import common.contract.BillingGateway;
import common.observer.Observer;
import common.observer.Subject;
import pharmacy.model.Medication;
import pharmacy.repository.MedicationRepository;
import java.util.ArrayList;
import java.util.List;

public class PharmacyService implements Subject {
    private final MedicationRepository repository;
    private final BillingGateway billingGateway;
    private final List<Observer> observers = new ArrayList<>();

    public PharmacyService(MedicationRepository repository, BillingGateway billingGateway) {
        this.repository = repository;
        this.billingGateway = billingGateway;
    }

    public void addMedication(Medication medication) {
        // TODO (Member 2)
    }

    public void updateStock(int medicationId, int deltaQuantity) {
        // TODO (Member 2)
    }

    public void dispenseMedication(int prescriptionId) {
        // TODO (Member 2): Check stock (throw InsufficientStockException if needed), deduct stock, notify billingGateway, notifyObservers()
    }

    public boolean checkAvailability(int medicationId, int requiredQuantity) {
        // TODO (Member 2)
        return false;
    }

    public List<Medication> getLowStockItems() {
        // TODO (Member 2)
        return new ArrayList<>();
    }

    public Medication findMedicationById(int id) {
        return repository.findById(id);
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
