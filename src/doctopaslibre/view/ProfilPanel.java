package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.controller.CompteController;
import doctopaslibre.model.Utilisateur;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;

public class ProfilPanel extends JPanel {

    private AppController controller;

    private final JLabel labelHeader = new JLabel("Mon espace");
    private final JLabel labelRoleBadge = new JLabel();
    private final JTextField champEmail = Theme.creerChampTexte();
    private final JTextField champNom = Theme.creerChampTexte();
    private final JTextField champPrenom = Theme.creerChampTexte();
    private final JLabel labelPrenom = Theme.creerLabelChamp("Prénom");
    private final JLabel labelMessage = new JLabel(" ");

    public ProfilPanel() {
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
        labelHeader.setFont(Theme.FONT_TITRE);
        labelHeader.setForeground(Theme.PRIMAIRE);
        labelRoleBadge.setFont(Theme.FONT_LABEL);
        labelRoleBadge.setForeground(Theme.TEXTE_ATTENUE);
        gauche.add(labelHeader);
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

        JLabel titre = new JLabel("Mon profil");
        titre.setFont(Theme.FONT_TITRE);
        titre.setForeground(Theme.TEXTE);
        titre.setAlignmentX(Component.LEFT_ALIGNMENT);

        champEmail.setEditable(false);
        champEmail.setBackground(Theme.SECONDAIRE_FOND);

        labelMessage.setFont(Theme.FONT_SOUS_TITRE);
        labelMessage.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        actions.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnRetour = Theme.creerBoutonSecondaire("Retour");
        btnRetour.addActionListener(e -> {
            if (controller != null) {
                controller.afficherEspaceConnecte();
            }
        });

        JButton btnEnregistrer = Theme.creerBoutonPrimaire("Enregistrer les modifications");
        btnEnregistrer.addActionListener(e -> enregistrerProfil());

        actions.add(btnRetour);
        actions.add(btnEnregistrer);

        carte.add(titre);
        carte.add(Box.createVerticalStrut(18));
        ajouterChamp(carte, Theme.creerLabelChamp("Email (non modifiable)"), champEmail);
        ajouterChamp(carte, Theme.creerLabelChamp("Nom"), champNom);
        ajouterChamp(carte, labelPrenom, champPrenom);
        carte.add(Box.createVerticalStrut(6));
        carte.add(labelMessage);
        carte.add(Box.createVerticalStrut(14));
        carte.add(actions);

        centre.add(carte);
        add(centre, BorderLayout.CENTER);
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

    public void rafraichir() {
        if (controller == null) {
            return;
        }
        Utilisateur u = controller.getCompteController().getUtilisateurConnecte();
        if (u == null) {
            return;
        }
        labelRoleBadge.setText("Connecté en tant que " + u.getType());
        champEmail.setText(u.getEmail());
        champNom.setText(u.getNom());
        champPrenom.setText(u.getPrenom());
        labelMessage.setText(" ");
    }

    private void enregistrerProfil() {
        if (controller == null) {
            return;
        }
        CompteController cc = controller.getCompteController();
        if (cc.getUtilisateurConnecte() == null) {
            return;
        }

        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();

        if (!cc.champValide(nom) || !cc.champValide(prenom)) {
            labelMessage.setForeground(Theme.ERREUR);
            labelMessage.setText("Minimum 3 caractères requis.");
            return;
        }

        if (cc.modifierProfilConnecte(nom, prenom)) {
            labelMessage.setForeground(Theme.SUCCES);
            labelMessage.setText("Profil mis à jour !");
        }
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}
