package queue.service;

import common.observer.Observer;
import common.observer.Subject;
import queue.model.QueueEntry;
import queue.repository.QueueRepository;
import java.util.ArrayList;
import java.util.List;

public class QueueService implements Subject {
    private final QueueRepository repository;
    private final List<Observer> observers = new ArrayList<>();

    public QueueService(QueueRepository repository) {
        this.repository = repository;
    }

    public QueueEntry checkInPatient(int patientId, int doctorId, String priority) {
        // TODO (Member 1)
        return null;
    }

    public QueueEntry callNextPatient(int doctorId) {
        // TODO (Member 1)
        return null;
    }

    public void updateQueue(QueueEntry entry) {
        // TODO (Member 1)
    }

    public List<QueueEntry> getWaitingPatients() {
        // TODO (Member 1)
        return new ArrayList<>();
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
