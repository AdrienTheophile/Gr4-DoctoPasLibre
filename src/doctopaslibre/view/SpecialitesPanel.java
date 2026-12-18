package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import java.awt.*;
import javax.swing.*;

public class SpecialitesPanel extends JPanel {

    private AppController controller;

    public SpecialitesPanel() {

        setBackground(Theme.FOND);
        setLayout(new GridBagLayout());

        JPanel carte = Theme.creerCarte(520);
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));

        JLabel titre = new JLabel("Mes spécialités");
        titre.setFont(Theme.FONT_TITRE);
        titre.setForeground(Theme.PRIMAIRE);

        JButton btnRetour = Theme.creerBoutonSecondaire("Retour");

        btnRetour.addActionListener(e -> {
            controller.afficherEspaceConnecte();
        });

        carte.add(titre);
        carte.add(Box.createVerticalStrut(20));
        carte.add(btnRetour);

        add(carte);
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}