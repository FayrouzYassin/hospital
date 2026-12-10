package appointment.service;

import appointment.model.Appointment;
import appointment.repository.AppointmentRepository;
import common.observer.Observer;
import common.observer.Subject;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService implements Subject {
    private final AppointmentRepository repository;
    private final List<Observer> observers = new ArrayList<>();

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }

    public Appointment bookAppointment(Appointment appointment) {
        // TODO (Member 1): Validate working hours & conflicts, save, notifyObservers()
        return appointment;
    }

    public void rescheduleAppointment(int appointmentId, LocalDate newDate, LocalTime newStart, LocalTime newEnd) {
        // TODO (Member 1)
    }

    public void cancelAppointment(int appointmentId) {
        // TODO (Member 1)
    }

    public boolean checkAvailability(int doctorId, LocalDate date, LocalTime start, LocalTime end) {
        // TODO (Member 1)
        return true;
    }

    public void persistStateChange(Appointment appointment) {
        repository.update(appointment);
        notifyObservers();
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}
