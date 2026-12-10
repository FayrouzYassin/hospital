package patient.service;

import common.observer.Observer;
import common.observer.Subject;
import patient.model.Patient;
import patient.repository.PatientRepository;
import java.util.ArrayList;
import java.util.List;

public class PatientService implements Subject {
    private final PatientRepository repository;
    private final List<Observer> observers = new ArrayList<>();

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient registerPatient(Patient patient) {
        // TODO (Member 1): Validate, check duplicates, save, and notifyObservers()
        return patient;
    }

    public void updatePatient(Patient patient) {
        // TODO (Member 1)
    }

    public List<Patient> searchPatient(String query) {
        // TODO (Member 1)
        return new ArrayList<>();
    }

    public Patient findPatientById(int id) {
        return repository.findById(id);
    }

    public List<Patient> getAllPatients() {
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
