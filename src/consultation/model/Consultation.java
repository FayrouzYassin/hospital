package consultation.model;

import java.time.LocalDate;

public class Consultation {
    private int consultationId;
    private int patientId;
    private int doctorId;
    private int appointmentId;
    private String symptoms;
    private String diagnosis;
    private String notes;
    private VitalSigns vitalSigns;
    private LocalDate date;

    // TODO (Member 2): Add constructors, getters, and setters
}
