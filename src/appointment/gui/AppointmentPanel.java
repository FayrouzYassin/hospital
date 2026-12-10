package appointment.gui;

import appointment.service.AppointmentService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class AppointmentPanel extends JPanel {
    private final AppointmentService appointmentService;

    public AppointmentPanel(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
        setLayout(new BorderLayout());
        add(new JLabel("Appointment Scheduling Panel (Member 1)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 1)
    }

    public void bookAppointment() {
        // TODO (Member 1)
    }
}
