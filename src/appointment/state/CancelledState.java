package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;
import common.exception.InvalidAppointmentStateException;

public class CancelledState implements AppointmentState {
    @Override
    public void checkIn(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cancelled appointment cannot be checked in.");
    }

    @Override
    public void startConsultation(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cancelled appointment cannot be started.");
    }

    @Override
    public void complete(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cancelled appointment cannot be completed.");
    }

    @Override
    public void cancel(Appointment appointment) {
        throw new InvalidAppointmentStateException("Appointment is already cancelled.");
    }

    @Override
    public void markNoShow(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cancelled appointment cannot be marked no-show.");
    }

    @Override
    public AppointmentStatus getStatus() {
        return AppointmentStatus.CANCELLED;
    }
}
