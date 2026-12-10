package common.contract;

import patient.model.Patient;

public interface PatientLookup {
    Patient findPatientById(int id);
    boolean patientExists(int id);
}
