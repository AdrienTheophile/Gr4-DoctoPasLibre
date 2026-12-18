package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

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

    public static final String ECRAN_SPECIALITES = "SPECIALITES";

    private final SpecialitesPanel specialitesPanel = new SpecialitesPanel();

    public MainFrame() {
        super("DoctoPasLibre");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 720);
        setMinimumSize(new java.awt.Dimension(780, 680));
        setLocationRelativeTo(null);

        container.add(accueilPanel, ECRAN_ACCUEIL);
        container.add(inscriptionPanel, ECRAN_INSCRIPTION);
        container.add(connexionPanel, ECRAN_CONNEXION);
        container.add(espaceConnectePanel, ECRAN_ESPACE_CONNECTE);
        container.add(profilPanel, ECRAN_PROFIL);
        add(container);
        container.add(specialitesPanel, ECRAN_SPECIALITES);
    }

    public void setController(AppController controller) {
        accueilPanel.setController(controller);
        inscriptionPanel.setController(controller);
        connexionPanel.setController(controller);
        espaceConnectePanel.setController(controller);
        profilPanel.setController(controller);
        specialitesPanel.setController(controller);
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
