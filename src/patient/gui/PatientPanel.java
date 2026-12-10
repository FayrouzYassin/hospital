package patient.gui;

import patient.service.PatientService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class PatientPanel extends JPanel {
    private final PatientService patientService;

    public PatientPanel(PatientService patientService) {
        this.patientService = patientService;
        setLayout(new BorderLayout());
        add(new JLabel("Patient Management Panel (Member 1)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 1): Reload patient table
    }
}
