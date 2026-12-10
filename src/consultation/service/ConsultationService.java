package consultation.service;

import common.contract.DoctorLookup;
import common.contract.PatientLookup;
import common.observer.Observer;
import common.observer.Subject;
import consultation.model.Consultation;
import consultation.repository.ConsultationRepository;
import java.util.ArrayList;
import java.util.List;

public class ConsultationService implements Subject {
    private final ConsultationRepository repository;
    private final PatientLookup patientLookup;
    private final DoctorLookup doctorLookup;
    private final List<Observer> observers = new ArrayList<>();

    public ConsultationService(ConsultationRepository repository, PatientLookup patientLookup, DoctorLookup doctorLookup) {
        this.repository = repository;
        this.patientLookup = patientLookup;
        this.doctorLookup = doctorLookup;
    }

    public Consultation createConsultation(Consultation consultation) {
        // TODO (Member 2): Verify patient & doctor via lookups, save, notifyObservers()
        return consultation;
    }

    public void updateConsultation(Consultation consultation) {
        // TODO (Member 2)
    }

    public void completeConsultation(int consultationId) {
        // TODO (Member 2)
    }

    public List<Consultation> getConsultationHistory(int patientId) {
        // TODO (Member 2)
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
