package consultation.repository;

import consultation.model.MedicalRecord;
import java.util.List;

public interface MedicalRecordRepository {
    void save(MedicalRecord record);
    MedicalRecord findById(int id);
    List<MedicalRecord> findAll();
    void update(MedicalRecord record);
}
