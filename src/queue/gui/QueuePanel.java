package queue.gui;

import queue.service.QueueService;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class QueuePanel extends JPanel {
    private final QueueService queueService;

    public QueuePanel(QueueService queueService) {
        this.queueService = queueService;
        setLayout(new BorderLayout());
        add(new JLabel("Live Patient Queue Panel (Member 1)"), BorderLayout.NORTH);
    }

    public void refresh() {
        // TODO (Member 1)
    }

    public void callNextPatient() {
        // TODO (Member 1)
    }
}
