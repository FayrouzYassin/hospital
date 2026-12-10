package patient.adapter;

import common.contract.PatientLookup;
import patient.model.Patient;
import patient.service.PatientService;

public class PatientLookupAdapter implements PatientLookup {
    private final PatientService patientService;

    public PatientLookupAdapter(PatientService patientService) {
        this.patientService = patientService;
    }

    @Override
    public Patient findPatientById(int id) {
        return patientService.findPatientById(id);
    }

    @Override
    public boolean patientExists(int id) {
        return patientService.findPatientById(id) != null;
    }
}
