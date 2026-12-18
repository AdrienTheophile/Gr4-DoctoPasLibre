package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.model.Medecin;
import doctopaslibre.model.Utilisateur;

import javax.swing.*;
import java.awt.*;

public class EspaceConnectePanel extends JPanel {

    private AppController controller;

    private final JLabel labelRoleBadge = new JLabel();

    private final JLabel labelBienvenue =
        new JLabel("Bonjour !");

    private final JLabel labelSousTitre =
        new JLabel(" ");

    // Gestion des differents espaces
    private final CardLayout cartes = new CardLayout();

    private final JPanel centre = new JPanel(cartes);

    // Nouvel espace medecin
    private final EspaceMedecinPanel espaceMedecin =
        new EspaceMedecinPanel();

    public EspaceConnectePanel() {

        setBackground(Theme.FOND);

        setLayout(new BorderLayout());

        // ========================================
        // BARRE SUPERIEURE
        // ========================================

        JPanel barreHaut = new JPanel(
            new BorderLayout()
        );

        barreHaut.setBackground(Theme.CARTE);

        barreHaut.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    0, 0, 1, 0, Theme.BORDURE
                ),
                BorderFactory.createEmptyBorder(
                    14, 24, 14, 24
                )
            )
        );

        JPanel gauche = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 12, 0)
        );

        gauche.setOpaque(false);

        JLabel labelLogo = new JLabel("DoctoPasLibre");

        labelLogo.setFont(Theme.FONT_TITRE);

        labelLogo.setForeground(Theme.PRIMAIRE);

        labelRoleBadge.setFont(Theme.FONT_LABEL);

        labelRoleBadge.setForeground(
            Theme.TEXTE_ATTENUE
        );

        gauche.add(labelLogo);
        gauche.add(labelRoleBadge);

        // Bouton de deconnexion
        JButton btnDeconnexion =
            Theme.creerBoutonSecondaire(
                "Se déconnecter"
            );

        btnDeconnexion.addActionListener(e -> {

            if (controller != null) {
                controller.deconnecter();
            }
        });

        barreHaut.add(gauche, BorderLayout.WEST);

        barreHaut.add(
            btnDeconnexion,
            BorderLayout.EAST
        );

        add(barreHaut, BorderLayout.NORTH);

        // ========================================
        // ESPACE GENERAL
        // Pour les patients et moderateurs
        // ========================================

        JPanel general = new JPanel(
            new GridBagLayout()
        );

        general.setBackground(Theme.FOND);

        JPanel carte = Theme.creerCarte(520);

        carte.setLayout(
            new BoxLayout(carte, BoxLayout.Y_AXIS)
        );

        labelBienvenue.setFont(Theme.FONT_TITRE);

        labelBienvenue.setForeground(Theme.TEXTE);

        labelBienvenue.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        labelSousTitre.setFont(Theme.FONT_SOUS_TITRE);

        labelSousTitre.setForeground(
            Theme.TEXTE_ATTENUE
        );

        labelSousTitre.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        JButton btnConfig =
            Theme.creerBoutonPrimaire(
                "Configurer mon profil"
            );

        btnConfig.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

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

        general.add(carte);

        // ========================================
        // ENREGISTRER LES DEUX ESPACES
        // ========================================

        centre.add(general, "GENERAL");

        centre.add(espaceMedecin, "MEDECIN");

        add(centre, BorderLayout.CENTER);
    }

    // ========================================
    // ACTUALISER L'ESPACE APRES CONNEXION
    // ========================================

    public void rafraichir() {

        if (controller == null) {
            return;
        }

        Utilisateur u = controller
            .getCompteController()
            .getUtilisateurConnecte();

        if (u == null) {

            cartes.show(centre, "GENERAL");

            return;
        }

        // Informations de l'utilisateur connecte
        labelRoleBadge.setText(
            u.getType() + " • "
            + u.getPrenom() + " "
            + u.getNom()
        );

        labelBienvenue.setText(
            "Bonjour, "
            + u.getPrenom() + " "
            + u.getNom()
        );

        labelSousTitre.setText(
            "Espace " + u.getType()
            + " • " + u.getEmail()
        );

        // Afficher l'espace correspondant au role
        if (u instanceof Medecin) {

            espaceMedecin.rafraichir();

            cartes.show(centre, "MEDECIN");

        } else {

            cartes.show(centre, "GENERAL");
        }

        revalidate();
        repaint();
    }

    // Associer les controllers aux vues
    public void setController(AppController controller) {

        this.controller = controller;

        espaceMedecin.setController(controller);
    }
}