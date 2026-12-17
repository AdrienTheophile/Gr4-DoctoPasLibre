package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.controller.CompteController;
import doctopaslibre.model.Utilisateur;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.util.List;

public class ConnexionPanel extends JPanel {

    private AppController controller;

    private final JTextField champEmail = Theme.creerChampTexte();
    private final JPasswordField champMdp = Theme.creerChampMotDePasse();
    private final JLabel labelErreur = new JLabel(" ");

    public ConnexionPanel() {
        setBackground(Theme.FOND);
        setLayout(new GridBagLayout());

        JPanel carte = Theme.creerCarte(480);
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));

        JLabel titre = new JLabel("Connexion");
        titre.setFont(Theme.FONT_TITRE);
        titre.setForeground(Theme.TEXTE);
        titre.setAlignmentX(Component.LEFT_ALIGNMENT);

        labelErreur.setFont(Theme.FONT_SOUS_TITRE);
        labelErreur.setForeground(Theme.ERREUR);
        labelErreur.setAlignmentX(Component.LEFT_ALIGNMENT);

        carte.add(titre);
        carte.add(Box.createVerticalStrut(20));
        ajouterChamp(carte, Theme.creerLabelChamp("Email"), champEmail);
        ajouterChamp(carte, Theme.creerLabelChamp("Mot de passe"), champMdp);
        carte.add(Box.createVerticalStrut(6));
        carte.add(labelErreur);
        carte.add(Box.createVerticalStrut(16));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        actions.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnRetour = Theme.creerBoutonSecondaire("Retour");
        btnRetour.addActionListener(e -> {
            reinitialiser();
            if (controller != null) {
                controller.afficherAccueil();
            }
        });

        JButton btnConnexion = Theme.creerBoutonPrimaire("Se connecter");
        btnConnexion.addActionListener(e -> seConnecter());

        actions.add(btnRetour);
        actions.add(btnConnexion);
        carte.add(actions);

        add(carte);
    }

    private void ajouterChamp(JPanel parent, JLabel label, JComponent champ) {
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        champ.setAlignmentX(Component.LEFT_ALIGNMENT);
        champ.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        parent.add(label);
        parent.add(Box.createVerticalStrut(4));
        parent.add(champ);
        parent.add(Box.createVerticalStrut(12));
    }

    private void seConnecter() {
        if (controller == null) {
            return;
        }
        CompteController cc = controller.getCompteController();
        String email = champEmail.getText().trim();
        String mdp = new String(champMdp.getPassword());

        List<Utilisateur> comptes = cc.trouverComptesParEmail(email);
        if (comptes.isEmpty()) {
            labelErreur.setText("Aucun compte trouvé avec cet email.");
            return;
        }

        Utilisateur cible;
        if (comptes.size() == 1) {
            cible = comptes.get(0);
        } else {
            String[] roles = comptes.stream().map(Utilisateur::getType).toArray(String[]::new);
            int choix = JOptionPane.showOptionDialog(
                    this,
                    "Plusieurs comptes sont associés à cet email. Choisissez votre espace :",
                    "Choix du compte",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    roles,
                    roles[0]
            );
            if (choix < 0) {
                return;
            }
            cible = comptes.get(choix);
        }

        if (cc.connecter(cible, mdp)) {
            reinitialiser();
            controller.afficherEspaceConnecte();
        } else {
            labelErreur.setText("Mot de passe incorrect.");
        }
    }

    public void reinitialiser() {
        champEmail.setText("");
        champMdp.setText("");
        labelErreur.setText(" ");
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}
