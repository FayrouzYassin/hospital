package consultation.repository;

import consultation.model.MedicalRecord;
import java.util.ArrayList;
import java.util.List;

public class FileMedicalRecordRepository implements MedicalRecordRepository {
    private final String filePath;

    public FileMedicalRecordRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(MedicalRecord record) {
        // TODO (Member 2)
    }

    @Override
    public MedicalRecord findById(int id) {
        // TODO (Member 2)
        return null;
    }

    @Override
    public List<MedicalRecord> findAll() {
        // TODO (Member 2)
        return new ArrayList<>();
    }

    @Override
    public void update(MedicalRecord record) {
        // TODO (Member 2)
    }
}
