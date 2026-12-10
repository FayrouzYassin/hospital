package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;

public interface AppointmentState {
    void checkIn(Appointment appointment);
    void startConsultation(Appointment appointment);
    void complete(Appointment appointment);
    void cancel(Appointment appointment);
    void markNoShow(Appointment appointment);
    AppointmentStatus getStatus();
}
