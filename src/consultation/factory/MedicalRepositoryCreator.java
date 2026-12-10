package consultation.factory;

import common.factory.RepositoryCreator;
import consultation.repository.ConsultationRepository;
import consultation.repository.FileConsultationRepository;

public class MedicalRepositoryCreator extends RepositoryCreator<ConsultationRepository> {
    @Override
    public ConsultationRepository createRepository() {
        return new FileConsultationRepository("data/consultations.txt");
    }
}
