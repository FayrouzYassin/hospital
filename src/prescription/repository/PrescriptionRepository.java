package prescription.repository;

import prescription.model.Prescription;
import java.util.List;

public interface PrescriptionRepository {
    void save(Prescription prescription);
    Prescription findById(int id);
    List<Prescription> findAll();
    void update(Prescription prescription);
}
