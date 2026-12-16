package doctopaslibre.view;

import doctopaslibre.controller.AppController;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;

/**
 * Fenêtre principale utilisant un CardLayout pour basculer entre les écrans.
 */
public class MainFrame extends JFrame {

    public static final String ECRAN_ACCUEIL = "ACCUEIL";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel container = new JPanel(cardLayout);
    private AppController controller;

    public MainFrame() {
        super("DoctoPasLibre");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        container.add(new AccueilPanel(), ECRAN_ACCUEIL);
        add(container);
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }

    public AppController getController() {
        return controller;
    }

    public void afficherEcran(String nomEcran) {
        cardLayout.show(container, nomEcran);
    }
    
}

