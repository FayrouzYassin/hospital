package patient.repository;

import patient.model.Patient;
import java.util.ArrayList;
import java.util.List;

public class FilePatientRepository implements PatientRepository {
    private final String filePath;

    public FilePatientRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Patient patient) {
        // TODO (Member 1): Implement file persistence
    }

    @Override
    public Patient findById(int id) {
        // TODO (Member 1): Implement lookup
        return null;
    }

    @Override
    public List<Patient> findAll() {
        // TODO (Member 1): Implement read all
        return new ArrayList<>();
    }

    @Override
    public void update(Patient patient) {
        // TODO (Member 1): Implement update
    }
}
