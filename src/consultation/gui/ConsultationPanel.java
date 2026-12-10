package consultation.gui;

import consultation.service.ConsultationService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class ConsultationPanel extends JPanel {
    private final ConsultationService consultationService;

    public ConsultationPanel(ConsultationService consultationService) {
        this.consultationService = consultationService;
        setLayout(new BorderLayout());
        add(new JLabel("Medical Consultation Workspace (Member 2)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 2)
    }

    public void saveConsultation() {
        // TODO (Member 2)
    }
}
