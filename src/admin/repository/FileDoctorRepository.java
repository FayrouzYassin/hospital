package admin.repository;

import admin.model.Doctor;
import java.util.ArrayList;
import java.util.List;

public class FileDoctorRepository implements DoctorRepository {
    private final String filePath;

    public FileDoctorRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Doctor doctor) {
        // TODO (Member 3): Persist professional doctor profile keyed by userId
    }

    @Override
    public Doctor findById(int id) {
        // TODO (Member 3)
        return null;
    }

    @Override
    public List<Doctor> findAll() {
        // TODO (Member 3)
        return new ArrayList<>();
    }

    @Override
    public void update(Doctor doctor) {
        // TODO (Member 3)
    }
}
