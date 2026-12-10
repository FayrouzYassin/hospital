package appointment.model;

import appointment.state.AppointmentState;
import appointment.state.BookedState;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private AppointmentState currentState;

    public Appointment() {
        this.currentState = new BookedState();
    }

    public void checkIn() {
        currentState.checkIn(this);
    }

    public void startConsultation() {
        currentState.startConsultation(this);
    }

    public void complete() {
        currentState.complete(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public void markNoShow() {
        currentState.markNoShow(this);
    }

    public AppointmentStatus getStatus() {
        return currentState.getStatus();
    }

    public void setState(AppointmentState state) {
        this.currentState = state;
    }

    // TODO (Member 1): Add remaining getters and setters
}
