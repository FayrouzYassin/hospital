package common.contract;

import admin.model.Doctor;

public interface DoctorLookup {
    Doctor findDoctorById(int id);
    boolean doctorExists(int id);
}
