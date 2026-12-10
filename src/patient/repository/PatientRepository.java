package patient.repository;

import patient.model.Patient;
import java.util.List;

public interface PatientRepository {
    void save(Patient patient);
    Patient findById(int id);
    List<Patient> findAll();
    void update(Patient patient);
}
