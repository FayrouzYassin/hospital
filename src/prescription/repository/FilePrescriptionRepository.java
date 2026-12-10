package prescription.repository;

import prescription.model.Prescription;
import java.util.ArrayList;
import java.util.List;

public class FilePrescriptionRepository implements PrescriptionRepository {
    private final String filePath;

    public FilePrescriptionRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Prescription prescription) {
        // TODO (Member 2)
    }

    @Override
    public Prescription findById(int id) {
        // TODO (Member 2)
        return null;
    }

    @Override
    public List<Prescription> findAll() {
        // TODO (Member 2)
        return new ArrayList<>();
    }

    @Override
    public void update(Prescription prescription) {
        // TODO (Member 2)
    }
}
