package appointment.repository;

import appointment.model.Appointment;
import java.util.ArrayList;
import java.util.List;

public class FileAppointmentRepository implements AppointmentRepository {
    private final String filePath;

    public FileAppointmentRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Appointment appointment) {
        // TODO (Member 1)
    }

    @Override
    public Appointment findById(int id) {
        // TODO (Member 1)
        return null;
    }

    @Override
    public List<Appointment> findAll() {
        // TODO (Member 1)
        return new ArrayList<>();
    }

    @Override
    public void update(Appointment appointment) {
        // TODO (Member 1)
    }
}
