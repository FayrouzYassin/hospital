package queue.repository;

import queue.model.QueueEntry;
import java.util.List;

public interface QueueRepository {
    void save(QueueEntry entry);
    QueueEntry findById(int id);
    List<QueueEntry> findAll();
    void update(QueueEntry entry);
}
