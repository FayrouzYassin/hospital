package admin.adapter;

import admin.model.Doctor;
import admin.service.DoctorService;
import common.contract.DoctorLookup;

public class DoctorLookupAdapter implements DoctorLookup {
    private final DoctorService doctorService;

    public DoctorLookupAdapter(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @Override
    public Doctor findDoctorById(int id) {
        return doctorService.findDoctorById(id);
    }

    @Override
    public boolean doctorExists(int id) {
        return doctorService.findDoctorById(id) != null;
    }
}
