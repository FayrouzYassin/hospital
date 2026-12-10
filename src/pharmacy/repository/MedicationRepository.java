package pharmacy.repository;

import pharmacy.model.Medication;
import java.util.List;

public interface MedicationRepository {
    void save(Medication medication);
    Medication findById(int id);
    List<Medication> findAll();
    void update(Medication medication);
}
