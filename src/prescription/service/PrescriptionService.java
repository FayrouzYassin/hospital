package prescription.service;

import common.contract.DoctorLookup;
import common.contract.PatientLookup;
import common.observer.Observer;
import common.observer.Subject;
import prescription.model.Prescription;
import prescription.repository.PrescriptionRepository;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionService implements Subject {
    private final PrescriptionRepository repository;
    private final PatientLookup patientLookup;
    private final DoctorLookup doctorLookup;
    private final List<Observer> observers = new ArrayList<>();

    public PrescriptionService(PrescriptionRepository repository, PatientLookup patientLookup, DoctorLookup doctorLookup) {
        this.repository = repository;
        this.patientLookup = patientLookup;
        this.doctorLookup = doctorLookup;
    }

    public Prescription createPrescription(Prescription prescription) {
        // TODO (Member 2): Validate patient/doctor via lookups, save, notifyObservers()
        return prescription;
    }

    public List<Prescription> getAllPrescriptions() {
        return repository.findAll();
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
