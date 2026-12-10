package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;
import common.exception.InvalidAppointmentStateException;

public class CheckedInState implements AppointmentState {
    @Override
    public void checkIn(Appointment appointment) {
        throw new InvalidAppointmentStateException("Patient is already checked in.");
    }

    @Override
    public void startConsultation(Appointment appointment) {
        appointment.setState(new InProgressState());
    }

    @Override
    public void complete(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cannot complete before starting consultation.");
    }

    @Override
    public void cancel(Appointment appointment) {
        appointment.setState(new CancelledState());
    }

    @Override
    public void markNoShow(Appointment appointment) {
        appointment.setState(new NoShowState());
    }

    @Override
    public AppointmentStatus getStatus() {
        return AppointmentStatus.CHECKED_IN;
    }
}
