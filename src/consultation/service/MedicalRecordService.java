package consultation.service;

import consultation.model.Consultation;
import consultation.model.MedicalRecord;
import consultation.repository.MedicalRecordRepository;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordService {
    private final MedicalRecordRepository repository;

    public MedicalRecordService(MedicalRecordRepository repository) {
        this.repository = repository;
    }

    public MedicalRecord createRecord(int patientId) {
        // TODO (Member 2)
        return null;
    }

    public MedicalRecord getRecordByPatientId(int patientId) {
        // TODO (Member 2)
        return null;
    }

    public void addConsultation(int patientId, int consultationId) {
        // TODO (Member 2)
    }

    public List<Consultation> getConsultationHistory(int patientId) {
        // TODO (Member 2)
        return new ArrayList<>();
    }
}
