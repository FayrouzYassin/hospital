package consultation.repository;

import consultation.model.Consultation;
import java.util.List;

public interface ConsultationRepository {
    void save(Consultation consultation);
    Consultation findById(int id);
    List<Consultation> findAll();
    void update(Consultation consultation);
}
