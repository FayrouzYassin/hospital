package admin.service;

import admin.model.Doctor;
import admin.repository.DoctorRepository;

public class DoctorService {
    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public void addDoctor(Doctor doctor) {
        // TODO (Member 3)
    }

    public void updateDoctor(Doctor doctor) {
        // TODO (Member 3)
    }

    public void deactivateDoctor(int doctorId) {
        // TODO (Member 3)
    }

    public String getDoctorSchedule(int doctorId) {
        // TODO (Member 3)
        return "";
    }

    public Doctor findDoctorById(int id) {
        return doctorRepository.findById(id);
    }
}
