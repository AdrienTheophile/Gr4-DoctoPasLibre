package doctopaslibre.view;

import doctopaslibre.controller.AppController;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.GridBagLayout;

public class AccueilPanel extends JPanel {

    private AppController controller;

    public AccueilPanel() {
        setBackground(Theme.FOND);
        setLayout(new GridBagLayout());

        JPanel carte = Theme.creerCarte(520);
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));

        JLabel titre = new JLabel("DoctoPasLibre");
        titre.setFont(Theme.FONT_TITRE);
        titre.setForeground(Theme.PRIMAIRE);
        titre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sousTitre = new JLabel("Prenez rendez-vous simplement avec vos praticiens");
        sousTitre.setFont(Theme.FONT_SOUS_TITRE);
        sousTitre.setForeground(Theme.TEXTE_ATTENUE);
        sousTitre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnConnexion = Theme.creerBoutonPrimaire("Se connecter");
        btnConnexion.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnConnexion.addActionListener(e -> {
            if (controller != null) {
                controller.afficherConnexion();
            }
        });

        JButton btnInscription = Theme.creerBoutonSecondaire("Créer un compte");
        btnInscription.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnInscription.addActionListener(e -> {
            if (controller != null) {
                controller.afficherInscription();
            }
        });

        carte.add(titre);
        carte.add(Box.createVerticalStrut(8));
        carte.add(sousTitre);
        carte.add(Box.createVerticalStrut(28));
        carte.add(btnConnexion);
        carte.add(Box.createVerticalStrut(12));
        carte.add(btnInscription);

        add(carte);
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}
