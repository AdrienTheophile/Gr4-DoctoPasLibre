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
    public static final String ECRAN_INSCRIPTION = "INSCRIPTION";
    public static final String ECRAN_CONNEXION = "CONNEXION";
    public static final String ECRAN_ESPACE_CONNECTE = "ESPACE_CONNECTE";
    public static final String ECRAN_PROFIL = "PROFIL";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel container = new JPanel(cardLayout);

    private final AccueilPanel accueilPanel = new AccueilPanel();
    private final InscriptionPanel inscriptionPanel = new InscriptionPanel();
    private final ConnexionPanel connexionPanel = new ConnexionPanel();
    private final EspaceConnectePanel espaceConnectePanel = new EspaceConnectePanel();
    private final ProfilPanel profilPanel = new ProfilPanel();

    public MainFrame() {
        super("DoctoPasLibre");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 860);
        setMinimumSize(new java.awt.Dimension(780, 680));
        setLocationRelativeTo(null);

        container.add(accueilPanel, ECRAN_ACCUEIL);
        container.add(inscriptionPanel, ECRAN_INSCRIPTION);
        container.add(connexionPanel, ECRAN_CONNEXION);
        container.add(espaceConnectePanel, ECRAN_ESPACE_CONNECTE);
        container.add(profilPanel, ECRAN_PROFIL);
        add(container);
    }

    public void setController(AppController controller) {
        accueilPanel.setController(controller);
        inscriptionPanel.setController(controller);
        connexionPanel.setController(controller);
        espaceConnectePanel.setController(controller);
        profilPanel.setController(controller);
    }

    public void afficherEcran(String nomEcran) {
        cardLayout.show(container, nomEcran);
    }

    public void rafraichirEspaceConnecte() {
        espaceConnectePanel.rafraichir();
    }

    public void rafraichirProfil() {
        profilPanel.rafraichir();
    }
}
