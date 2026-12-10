package patient.factory;

import common.factory.RepositoryCreator;
import patient.repository.FilePatientRepository;
import patient.repository.PatientRepository;

public class PatientRepositoryCreator extends RepositoryCreator<PatientRepository> {
    @Override
    public PatientRepository createRepository() {
        return new FilePatientRepository("data/patients.txt");
    }
}
