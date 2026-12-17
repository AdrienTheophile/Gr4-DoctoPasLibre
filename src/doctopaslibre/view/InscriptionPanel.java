package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.controller.CompteController;
import doctopaslibre.model.Utilisateur;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;

public class InscriptionPanel extends JPanel {

    private AppController controller;

    private final JComboBox<String> comboRole = new JComboBox<>(new String[]{"Patient", "Modérateur", "Médecin"});
    private final JTextField champRpps = Theme.creerChampTexte();
    private final JLabel labelRpps = Theme.creerLabelChamp("RPPS (11 chiffres)");
    private final JTextField champNom = Theme.creerChampTexte();
    private final JTextField champPrenom = Theme.creerChampTexte();
    private final JLabel labelPrenom = Theme.creerLabelChamp("Prénom");
    private final JTextField champEmail = Theme.creerChampTexte();
    private final JPasswordField champMdp = Theme.creerChampMotDePasse();
    private final JLabel labelMessage = new JLabel(" ");

    public InscriptionPanel() {
        setBackground(Theme.FOND);
        setLayout(new GridBagLayout());

        JPanel carte = Theme.creerCarte(520);
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));

        JLabel titre = new JLabel("Créer un compte");
        titre.setFont(Theme.FONT_TITRE);
        titre.setForeground(Theme.TEXTE);
        titre.setAlignmentX(Component.LEFT_ALIGNMENT);

        comboRole.setFont(Theme.FONT_CHAMP);
        comboRole.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 44));
        comboRole.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboRole.addActionListener(e -> mettreAJourChampsParRole());

        labelMessage.setFont(Theme.FONT_SOUS_TITRE);
        labelMessage.setAlignmentX(Component.LEFT_ALIGNMENT);

        carte.add(titre);
        carte.add(Box.createVerticalStrut(18));
        ajouterChamp(carte, Theme.creerLabelChamp("Rôle"), comboRole);
        ajouterChamp(carte, labelRpps, champRpps);
        ajouterChamp(carte, Theme.creerLabelChamp("Nom"), champNom);
        ajouterChamp(carte, labelPrenom, champPrenom);
        ajouterChamp(carte, Theme.creerLabelChamp("Email"), champEmail);
        ajouterChamp(carte, Theme.creerLabelChamp("Mot de passe"), champMdp);
        carte.add(Box.createVerticalStrut(8));
        carte.add(labelMessage);
        carte.add(Box.createVerticalStrut(14));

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

        JButton btnValider = Theme.creerBoutonPrimaire("Créer le compte");
        btnValider.addActionListener(e -> creerCompte());

        actions.add(btnRetour);
        actions.add(btnValider);
        carte.add(actions);

        add(carte, new java.awt.GridBagConstraints());
        mettreAJourChampsParRole();
    }

    private void ajouterChamp(JPanel parent, JLabel label, Component champ) {
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (champ instanceof javax.swing.JComponent jc) {
            jc.setAlignmentX(Component.LEFT_ALIGNMENT);
            jc.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 44));
        }
        parent.add(label);
        parent.add(Box.createVerticalStrut(4));
        parent.add(champ);
        parent.add(Box.createVerticalStrut(10));
    }

    private void mettreAJourChampsParRole() {
        String role = (String) comboRole.getSelectedItem();
        boolean estMedecin = "Médecin".equals(role);

        labelRpps.setVisible(estMedecin);
        champRpps.setVisible(estMedecin);
        revalidate();
        repaint();
    }

    private void creerCompte() {
        if (controller == null) {
            return;
        }
        CompteController cc = controller.getCompteController();
        String role = (String) comboRole.getSelectedItem();
        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();
        String email = champEmail.getText().trim();
        String mdp = new String(champMdp.getPassword()).trim();
        String rpps = champRpps.getText().trim();

        if (!cc.champValide(nom) || !cc.champValide(prenom) || !cc.champValide(mdp)) {
            afficherMessage("Minimum 3 caractères requis par champ.", true);
            return;
        }
        if (!cc.emailValide(email)) {
            afficherMessage("L'email doit contenir '@' et au moins 3 caractères.", true);
            return;
        }
        if ("Médecin".equals(role) && !cc.rppsValide(rpps)) {
            afficherMessage("Le RPPS doit contenir exactement 11 chiffres.", true);
            return;
        }

        Utilisateur cree;
        if ("Patient".equals(role)) {
            cree = cc.creerPatient(nom, prenom, email, mdp);
        } else if ("Modérateur".equals(role)) {
            cree = cc.creerModerateur(nom, prenom, email, mdp);
        } else {
            cree = cc.creerMedecin(rpps, nom, prenom, email, mdp);
        }

        if (cree == null) {
            afficherMessage("Un compte existe déjà avec ce mail ou ce RPPS.", true);
            return;
        }

        afficherListeConsole(role, cree, cc);
        reinitialiser();
        JOptionPane.showMessageDialog(this, role + " créé avec succès !", "Compte créé", JOptionPane.INFORMATION_MESSAGE);
        controller.afficherAccueil();
    }

    private void afficherListeConsole(String role, Utilisateur cree, CompteController cc) {
        System.out.println(role + " créé (id=" + cree.getId() + ", nom=" + cree.getNom() + ").");

        System.out.println("\n--- Liste des utilisateurs ---");
        for (Utilisateur user : cc.getUtilisateurs()) {
            System.out.println("- [" + user.getId() + "] " + user.getType() + " : " + user.getNom() + " (" + user.getEmail() + ")");
        }

        System.out.println("\n--- Utilisateurs de type " + cree.getType() + " ---");
        for (Utilisateur user : cc.listerParType(cree.getClass())) {
            System.out.println("- [" + user.getId() + "] " + user.getType() + " : " + user.getNom() + " (" + user.getEmail() + ")");
        }
    }

    private void afficherMessage(String texte, boolean erreur) {
        labelMessage.setForeground(erreur ? Theme.ERREUR : Theme.SUCCES);
        labelMessage.setText(texte);
    }

    public void reinitialiser() {
        champRpps.setText("");
        champNom.setText("");
        champPrenom.setText("");
        champEmail.setText("");
        champMdp.setText("");
        labelMessage.setText(" ");
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}
