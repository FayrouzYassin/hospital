package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;
import common.exception.InvalidAppointmentStateException;

public class InProgressState implements AppointmentState {
    @Override
    public void checkIn(Appointment appointment) {
        throw new InvalidAppointmentStateException("Consultation already in progress.");
    }

    @Override
    public void startConsultation(Appointment appointment) {
        throw new InvalidAppointmentStateException("Consultation already in progress.");
    }

    @Override
    public void complete(Appointment appointment) {
        appointment.setState(new CompletedState());
    }

    @Override
    public void cancel(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cannot cancel an in-progress consultation.");
    }

    @Override
    public void markNoShow(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cannot mark in-progress consultation as no-show.");
    }

    @Override
    public AppointmentStatus getStatus() {
        return AppointmentStatus.IN_PROGRESS;
    }
}
