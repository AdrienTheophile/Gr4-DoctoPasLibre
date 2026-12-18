package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.model.Utilisateur;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;

/**
 * Page d'accueil affichée une fois l'utilisateur connecté.
 */
public class EspaceConnectePanel extends JPanel {

    private AppController controller;

    private final JLabel labelRoleBadge = new JLabel();
    private final JLabel labelBienvenue = new JLabel("Bonjour !");
    private final JLabel labelSousTitre = new JLabel(" ");

    public EspaceConnectePanel() {
        setBackground(Theme.FOND);
        setLayout(new BorderLayout());

        JPanel barreHaut = new JPanel(new BorderLayout());
        barreHaut.setBackground(Theme.CARTE);
        barreHaut.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDURE),
                BorderFactory.createEmptyBorder(14, 24, 14, 24)
        ));

        JPanel gauche = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        gauche.setOpaque(false);
        JLabel labelLogo = new JLabel("DoctoPasLibre");
        labelLogo.setFont(Theme.FONT_TITRE);
        labelLogo.setForeground(Theme.PRIMAIRE);
        labelRoleBadge.setFont(Theme.FONT_LABEL);
        labelRoleBadge.setForeground(Theme.TEXTE_ATTENUE);
        gauche.add(labelLogo);
        gauche.add(labelRoleBadge);

        JButton btnDeconnexion = Theme.creerBoutonSecondaire("Se déconnecter");
        btnDeconnexion.addActionListener(e -> {
            if (controller != null) {
                controller.deconnecter();
            }
        });

        barreHaut.add(gauche, BorderLayout.WEST);
        barreHaut.add(btnDeconnexion, BorderLayout.EAST);
        add(barreHaut, BorderLayout.NORTH);

        JPanel centre = new JPanel(new GridBagLayout());
        centre.setOpaque(false);

        JPanel carte = Theme.creerCarte(520);
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));

        labelBienvenue.setFont(Theme.FONT_TITRE);
        labelBienvenue.setForeground(Theme.TEXTE);
        labelBienvenue.setAlignmentX(Component.CENTER_ALIGNMENT);

        labelSousTitre.setFont(Theme.FONT_SOUS_TITRE);
        labelSousTitre.setForeground(Theme.TEXTE_ATTENUE);
        labelSousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnConfig = Theme.creerBoutonPrimaire("Configurer mon profil");
        btnConfig.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnConfig.addActionListener(e -> {
            if (controller != null) {
                controller.afficherProfil();
            }
        });

        carte.add(labelBienvenue);
        carte.add(Box.createVerticalStrut(8));
        carte.add(labelSousTitre);
        carte.add(Box.createVerticalStrut(26));
        carte.add(btnConfig);

        centre.add(carte);
        add(centre, BorderLayout.CENTER);
    }

    public void rafraichir() {
        if (controller == null) {
            return;
        }
        Utilisateur u = controller.getCompteController().getUtilisateurConnecte();
        if (u == null) {
            return;
        }
        labelRoleBadge.setText("Connecté en tant que " + u.getType());
        labelBienvenue.setText("Bonjour, " + u.getPrenom() + " " + u.getNom());
        labelSousTitre.setText("Espace " + u.getType() + " • " + u.getEmail());
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}
