package dashboard.gui;

import dashboard.service.ReportService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class ReportsPanel extends JPanel {
    private final ReportService reportService;

    public ReportsPanel(ReportService reportService) {
        this.reportService = reportService;
        setLayout(new BorderLayout());
        add(new JLabel("Hospital Reports Panel (Member 3)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 3)
    }

    public void exportReport() {
        // TODO (Member 3)
    }
}
