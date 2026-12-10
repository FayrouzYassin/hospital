package appointment.state;

import appointment.model.Appointment;
import appointment.model.AppointmentStatus;
import common.exception.InvalidAppointmentStateException;

public class BookedState implements AppointmentState {
    @Override
    public void checkIn(Appointment appointment) {
        appointment.setState(new CheckedInState());
    }

    @Override
    public void startConsultation(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cannot start consultation before check-in.");
    }

    @Override
    public void complete(Appointment appointment) {
        throw new InvalidAppointmentStateException("Cannot complete a booked appointment directly.");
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
        return AppointmentStatus.BOOKED;
    }
}
