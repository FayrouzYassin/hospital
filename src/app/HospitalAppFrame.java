package app;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;

public class HospitalAppFrame extends JFrame {
    private final CardLayout cardLayout;
    private final JPanel contentPanel;

    public HospitalAppFrame() {
        setTitle("Smart Hospital Management System");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        this.cardLayout = new CardLayout();
        this.contentPanel = new JPanel(cardLayout);
        add(contentPanel);
    }

    public void registerScreen(String name, JPanel panel) {
        contentPanel.add(panel, name);
    }

    public void showScreen(String name) {
        cardLayout.show(contentPanel, name);
    }
}
