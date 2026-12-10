package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;
import common.exception.InvalidAppointmentStateException;

public class CompletedState implements AppointmentState {
    @Override
    public void checkIn(Appointment appointment) {
        throw new InvalidAppointmentStateException("Appointment is already completed.");
    }

    @Override
    public void startConsultation(Appointment appointment) {
        throw new InvalidAppointmentStateException("Appointment is already completed.");
    }

    @Override
    public void complete(Appointment appointment) {
        throw new InvalidAppointmentStateException("Appointment is already completed.");
    }

    @Override
    public void cancel(Appointment appointment) {
        throw new InvalidAppointmentStateException("Completed appointment cannot be cancelled.");
    }

    @Override
    public void markNoShow(Appointment appointment) {
        throw new InvalidAppointmentStateException("Completed appointment cannot be marked no-show.");
    }

    @Override
    public AppointmentStatus getStatus() {
        return AppointmentStatus.COMPLETED;
    }
}
