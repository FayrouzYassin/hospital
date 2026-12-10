package consultation.repository;

import consultation.model.Consultation;
import java.util.ArrayList;
import java.util.List;

public class FileConsultationRepository implements ConsultationRepository {
    private final String filePath;

    public FileConsultationRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Consultation consultation) {
        // TODO (Member 2): Persist to data/consultations.txt
    }

    @Override
    public Consultation findById(int id) {
        // TODO (Member 2)
        return null;
    }

    @Override
    public List<Consultation> findAll() {
        // TODO (Member 2)
        return new ArrayList<>();
    }

    @Override
    public void update(Consultation consultation) {
        // TODO (Member 2)
    }
}
