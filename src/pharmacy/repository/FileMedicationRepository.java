package pharmacy.repository;

import pharmacy.model.Medication;
import java.util.ArrayList;
import java.util.List;

public class FileMedicationRepository implements MedicationRepository {
    private final String filePath;

    public FileMedicationRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Medication medication) {
        // TODO (Member 2)
    }

    @Override
    public Medication findById(int id) {
        // TODO (Member 2)
        return null;
    }

    @Override
    public List<Medication> findAll() {
        // TODO (Member 2)
        return new ArrayList<>();
    }

    @Override
    public void update(Medication medication) {
        // TODO (Member 2)
    }
}
