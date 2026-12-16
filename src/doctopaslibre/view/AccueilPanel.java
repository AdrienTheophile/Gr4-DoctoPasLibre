package doctopaslibre.view;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

public class AccueilPanel extends JPanel {

    public AccueilPanel() {
        setLayout(new BorderLayout());
        JLabel label = new JLabel("Bienvenue sur DoctoPasLibre !", SwingConstants.CENTER);
        add(label, BorderLayout.CENTER);
    }
    
}
