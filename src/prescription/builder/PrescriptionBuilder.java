package prescription.builder;

import common.exception.ValidationException;
import prescription.model.Prescription;
import prescription.model.PrescriptionItem;
import prescription.model.PrescriptionStatus;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionBuilder {
    private int patientId;
    private int doctorId;
    private int consultationId;
    private final List<PrescriptionItem> items = new ArrayList<>();
    private String instructions;

    public PrescriptionBuilder setPatientId(int id) {
        this.patientId = id;
        return this;
    }

    public PrescriptionBuilder setDoctorId(int id) {
        this.doctorId = id;
        return this;
    }

    public PrescriptionBuilder setConsultationId(int id) {
        this.consultationId = id;
        return this;
    }

    public PrescriptionBuilder addMedication(PrescriptionItem item) {
        if (item != null) {
            this.items.add(item);
        }
        return this;
    }

    public PrescriptionBuilder setInstructions(String text) {
        this.instructions = text;
        return this;
    }

    public Prescription build() {
        if (patientId <= 0 || doctorId <= 0 || consultationId <= 0) {
            throw new ValidationException("Patient, doctor, and consultation IDs are required for a prescription.");
        }
        if (items.isEmpty()) {
            throw new ValidationException("Prescription must contain at least one medication item.");
        }
        Prescription prescription = new Prescription();
        // TODO (Member 2): Populate Prescription fields using setters/constructor
        return prescription;
    }
}
