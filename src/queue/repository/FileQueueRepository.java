package queue.repository;

import queue.model.QueueEntry;
import java.util.ArrayList;
import java.util.List;

public class FileQueueRepository implements QueueRepository {
    private final String filePath;

    public FileQueueRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(QueueEntry entry) {
        // TODO (Member 1)
    }

    @Override
    public QueueEntry findById(int id) {
        // TODO (Member 1)
        return null;
    }

    @Override
    public List<QueueEntry> findAll() {
        // TODO (Member 1)
        return new ArrayList<>();
    }

    @Override
    public void update(QueueEntry entry) {
        // TODO (Member 1)
    }
}
