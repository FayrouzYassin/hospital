package dashboard.gui;

import dashboard.service.DashboardService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class DashboardPanel extends JPanel {
    private final DashboardService dashboardService;

    public DashboardPanel(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
        setLayout(new BorderLayout());
        add(new JLabel("Hospital Operations Dashboard (Member 3)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 3): Refresh KPI cards and tables
    }
}
