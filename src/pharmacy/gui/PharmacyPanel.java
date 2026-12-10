package pharmacy.gui;

import pharmacy.service.PharmacyService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class PharmacyPanel extends JPanel {
    private final PharmacyService pharmacyService;

    public PharmacyPanel(PharmacyService pharmacyService) {
        this.pharmacyService = pharmacyService;
        setLayout(new BorderLayout());
        add(new JLabel("Pharmacy & Inventory Panel (Member 2)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 2)
    }

    public void dispense() {
        // TODO (Member 2)
    }
}
