package prescription.model;

import java.util.ArrayList;
import java.util.List;

public class Prescription {
    private int prescriptionId;
    private int patientId;
    private int doctorId;
    private int consultationId;
    private List<PrescriptionItem> items = new ArrayList<>();
    private String instructions;
    private PrescriptionStatus status = PrescriptionStatus.PENDING;

    // TODO (Member 2): Add constructors, getters, and setters
}
