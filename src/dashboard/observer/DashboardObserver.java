package dashboard.observer;

import common.observer.Observer;
import dashboard.gui.DashboardPanel;
import dashboard.service.DashboardService;
import javax.swing.SwingUtilities;

public class DashboardObserver implements Observer {
    private final DashboardService dashboardService;
    private final DashboardPanel dashboardPanel;

    public DashboardObserver(DashboardService dashboardService, DashboardPanel dashboardPanel) {
        this.dashboardService = dashboardService;
        this.dashboardPanel = dashboardPanel;
    }

    @Override
    public void update() {
        refreshDashboard();
    }

    public void refreshDashboard() {
        dashboardService.getDashboardData();
        SwingUtilities.invokeLater(dashboardPanel::refresh);
    }
}
