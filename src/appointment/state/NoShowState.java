package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;
import common.exception.InvalidAppointmentStateException;

public class NoShowState implements AppointmentState {
    @Override
    public void checkIn(Appointment appointment) {
        throw new InvalidAppointmentStateException("No-show appointment cannot be checked in.");
    }

    @Override
    public void startConsultation(Appointment appointment) {
        throw new InvalidAppointmentStateException("No-show appointment cannot be started.");
    }

    @Override
    public void complete(Appointment appointment) {
        throw new InvalidAppointmentStateException("No-show appointment cannot be completed.");
    }

    @Override
    public void cancel(Appointment appointment) {
        throw new InvalidAppointmentStateException("No-show appointment cannot be cancelled.");
    }

    @Override
    public void markNoShow(Appointment appointment) {
        throw new InvalidAppointmentStateException("Appointment is already marked as no-show.");
    }

    @Override
    public AppointmentStatus getStatus() {
        return AppointmentStatus.NO_SHOW;
    }
}
