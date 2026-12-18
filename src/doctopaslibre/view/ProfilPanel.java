package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.controller.CompteController;
import doctopaslibre.model.Patient;
import doctopaslibre.model.Personnel;
import doctopaslibre.model.Utilisateur;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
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

    // Champs communs
    private final JTextField champEmail = Theme.creerChampTexte();
    private final JTextField champNom = Theme.creerChampTexte();
    private final JTextField champPrenom = Theme.creerChampTexte();

    // Section Patient
    private final JPanel sectionPatient = creerSection();
    private final JTextField champAdresse = Theme.creerChampTexte();
    private final JLabel noteSantePlus = new JLabel(
            "<html><i>Passez en Santé+ pour enregistrer votre IBAN, mutuelle et numéro de sécurité sociale.</i></html>"
    );

    // Section Personnel (Médecin)
    private final JPanel sectionPersonnel = creerSection();
    private final JTextField champRpps = Theme.creerChampTexte();
    private final JTextField champLieuTravail = Theme.creerChampTexte();

    // Section IBAN (Personnel ou Patient Santé+)
    private final JPanel sectionIban = creerSection();
    private final JLabel labelIbanActuel = Theme.creerLabelChamp("IBAN");
    private final JTextField champIban = Theme.creerChampTexte();

    // Section Santé+ (mutuelle, sécu, consentement)
    private final JPanel sectionSantePlus = creerSection();
    private final JTextField champMutuelle = Theme.creerChampTexte();
    private final JLabel labelSecuActuel = Theme.creerLabelChamp("Numéro de sécurité sociale");
    private final JTextField champSecu = Theme.creerChampTexte();
    private final JCheckBox checkConsentement = new JCheckBox("J'accepte le traitement de mes données de santé");

    private final JLabel labelMessage = new JLabel(" ");

    public ProfilPanel() {
        setBackground(Theme.FOND);
        setLayout(new BorderLayout());

        // Barre supérieure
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

        // Carte centrale scrollable
        JPanel centre = new JPanel(new GridBagLayout());
        centre.setBackground(Theme.FOND);
        centre.setBorder(BorderFactory.createEmptyBorder(24, 0, 24, 0));

        JPanel carte = Theme.creerCarte(540);
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));

        JLabel titre = new JLabel("Mon profil");
        titre.setFont(Theme.FONT_TITRE);
        titre.setForeground(Theme.TEXTE);
        titre.setAlignmentX(Component.LEFT_ALIGNMENT);

        champEmail.setEditable(false);
        champEmail.setBackground(Theme.SECONDAIRE_FOND);
        champRpps.setEditable(false);
        champRpps.setBackground(Theme.SECONDAIRE_FOND);

        noteSantePlus.setFont(Theme.FONT_SOUS_TITRE);
        noteSantePlus.setForeground(Theme.TEXTE_ATTENUE);
        noteSantePlus.setAlignmentX(Component.LEFT_ALIGNMENT);

        checkConsentement.setOpaque(false);
        checkConsentement.setFont(Theme.FONT_LABEL);
        checkConsentement.setForeground(Theme.TEXTE);
        checkConsentement.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Sections conditionnelles
        ajouterChamp(sectionPatient, Theme.creerLabelChamp("Adresse personnelle"), champAdresse);
        sectionPatient.add(noteSantePlus);
        sectionPatient.add(Box.createVerticalStrut(10));

        ajouterChamp(sectionPersonnel, Theme.creerLabelChamp("RPPS (non modifiable)"), champRpps);
        ajouterChamp(sectionPersonnel, Theme.creerLabelChamp("Lieu de travail"), champLieuTravail);

        ajouterChamp(sectionIban, labelIbanActuel, champIban);

        ajouterChamp(sectionSantePlus, Theme.creerLabelChamp("Mutuelle"), champMutuelle);
        ajouterChamp(sectionSantePlus, labelSecuActuel, champSecu);
        sectionSantePlus.add(checkConsentement);
        sectionSantePlus.add(Box.createVerticalStrut(10));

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
        ajouterChamp(carte, Theme.creerLabelChamp("Prénom"), champPrenom);
        carte.add(sectionPatient);
        carte.add(sectionPersonnel);
        carte.add(sectionIban);
        carte.add(sectionSantePlus);
        carte.add(Box.createVerticalStrut(6));
        carte.add(labelMessage);
        carte.add(Box.createVerticalStrut(14));
        carte.add(actions);

        centre.add(carte);

        JScrollPane scroll = new JScrollPane(centre);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private static JPanel creerSection() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        return p;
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

    private String masquer(String valeur) {
        if (valeur == null || valeur.length() < 4) {
            return "non renseigné";
        }
        return "•••• " + valeur.substring(valeur.length() - 4);
    }

    public void rafraichir() {
        if (controller == null) {
            return;
        }
        Utilisateur u = controller.getCompteController().getUtilisateurConnecte();
        if (u == null) {
            return;
        }

        champAdresse.setText("");
        champRpps.setText("");
        champLieuTravail.setText("");
        champIban.setText("");
        champMutuelle.setText("");
        champSecu.setText("");
        checkConsentement.setSelected(false);

        labelRoleBadge.setText("Connecté en tant que " + u.getType());
        champEmail.setText(u.getEmail());
        champNom.setText(u.getNom());
        champPrenom.setText(u.getPrenom());

        boolean estPatient = u instanceof Patient;
        boolean estPersonnel = u instanceof Personnel;
        boolean estSantePlus = estPatient && ((Patient) u).estSantePlus();
        boolean peutConfigurerIban = estPersonnel || estSantePlus;

        sectionPatient.setVisible(estPatient);
        sectionPersonnel.setVisible(estPersonnel);
        sectionIban.setVisible(peutConfigurerIban);
        sectionSantePlus.setVisible(estSantePlus);

        if (estPatient) {
            Patient p = (Patient) u;
            champAdresse.setText(p.getAdresse() != null ? p.getAdresse() : "");
            noteSantePlus.setVisible(!estSantePlus);
            if (estSantePlus) {
                champMutuelle.setText(p.getMutuelle() != null ? p.getMutuelle() : "");
                labelSecuActuel.setText("Numéro de sécurité sociale (actuel : " + masquer(p.getNumeroSecu()) + ")");
                checkConsentement.setSelected(p.getDateConsentementSante() != null);
            }
        }

        if (estPersonnel) {
            Personnel p = (Personnel) u;
            champRpps.setText(p.getNumeroRpps() != null ? p.getNumeroRpps() : "");
            champLieuTravail.setText(p.getAdresse() != null ? p.getAdresse() : "");
        }

        if (peutConfigurerIban) {
            String ibanActuel = estPersonnel ? ((Personnel) u).getIban() : ((Patient) u).getIban();
            labelIbanActuel.setText("IBAN (actuel : " + masquer(ibanActuel) + ")");
        }

        labelMessage.setText(" ");
        revalidate();
        repaint();
    }

    private void enregistrerProfil() {
        if (controller == null) {
            return;
        }
        CompteController cc = controller.getCompteController();
        Utilisateur u = cc.getUtilisateurConnecte();
        if (u == null) {
            return;
        }

        String nom = champNom.getText().trim();
        String prenom = champPrenom.getText().trim();
        if (!cc.champValide(nom) || !cc.champValide(prenom)) {
            afficherMessage("Nom et prénom : minimum 3 caractères requis.", true);
            return;
        }

        String adresse = champAdresse.getText().trim();
        String lieu = champLieuTravail.getText().trim();
        String iban = champIban.getText().trim();
        String mutuelle = champMutuelle.getText().trim();
        String secuSaisie = champSecu.getText().trim();
        String secuEffective = secuSaisie;
        boolean modifInfosSante = false;

        boolean estPatient = u instanceof Patient;
        boolean estPersonnel = u instanceof Personnel;
        boolean estSantePlus = estPatient && ((Patient) u).estSantePlus();
        boolean peutConfigurerIban = estPersonnel || estSantePlus;

        if (estPatient) {
            if (!adresse.isEmpty() && !cc.champValide(adresse)) {
                afficherMessage("Adresse personnelle : minimum 3 caractères requis.", true);
                return;
            }
            if (estSantePlus) {
                Patient p = (Patient) u;
                if (secuEffective.isEmpty() && p.getNumeroSecu() != null) {
                    secuEffective = p.getNumeroSecu();
                }
                modifInfosSante = !mutuelle.isEmpty() || !secuSaisie.isEmpty();
                if (modifInfosSante) {
                    if (!checkConsentement.isSelected()) {
                        afficherMessage("Acceptez le consentement pour enregistrer vos données santé.", true);
                        return;
                    }
                    if (!cc.champValide(mutuelle)) {
                        afficherMessage("Mutuelle : minimum 3 caractères requis.", true);
                        return;
                    }
                    if (!cc.numeroSecuValide(secuEffective)) {
                        afficherMessage("Numéro de sécurité sociale invalide (15 caractères).", true);
                        return;
                    }
                }
            }
        }

        if (estPersonnel && !lieu.isEmpty() && !cc.champValide(lieu)) {
            afficherMessage("Lieu de travail : minimum 3 caractères requis.", true);
            return;
        }

        if (peutConfigurerIban && !iban.isEmpty() && !cc.ibanValide(iban)) {
            afficherMessage("Format IBAN invalide (ex : FR76 3000 ...).", true);
            return;
        }

        boolean ok = cc.modifierProfilConnecte(nom, prenom);
        if (estPatient && !adresse.isEmpty()) {
            ok = ok && cc.modifierAdressePatient(adresse);
        }
        if (estSantePlus && modifInfosSante) {
            ok = ok && cc.modifierInfosSantePatient(mutuelle, secuEffective, true);
        }
        if (estPersonnel && !lieu.isEmpty()) {
            ok = ok && cc.modifierLieuTravail(lieu);
        }
        if (peutConfigurerIban && !iban.isEmpty()) {
            ok = ok && cc.modifierIbanConnecte(iban);
        }

        if (ok) {
            afficherModifConsole(u, cc);
            rafraichir();
            afficherMessage("Profil mis à jour !", false);
        } else {
            afficherMessage("Impossible de mettre à jour le profil.", true);
        }
    }

    private void afficherModifConsole(Utilisateur modifie, CompteController cc) {
        System.out.println(modifie.getType() + " modifié (id=" + modifie.getId()
                + ", nom=" + modifie.getNom()
                + ", prenom=" + modifie.getPrenom() + ").");

        if (modifie instanceof Patient p) {
            System.out.println("  Adresse : " + (p.getAdresse() != null ? p.getAdresse() : "non renseignée"));
            if (p.estSantePlus()) {
                System.out.println("  IBAN : " + masquer(p.getIban()));
                System.out.println("  Mutuelle : " + (p.getMutuelle() != null ? p.getMutuelle() : "non renseignée"));
                System.out.println("  N° sécu : " + masquer(p.getNumeroSecu()));
                System.out.println("  Consentement santé : " + (p.getDateConsentementSante() != null ? p.getDateConsentementSante() : "non donné"));
            }
        } else if (modifie instanceof Personnel p) {
            System.out.println("  Lieu de travail : " + (p.getAdresse() != null ? p.getAdresse() : "non renseigné"));
            System.out.println("  IBAN : " + masquer(p.getIban()));
        }

        System.out.println("\n--- Liste des utilisateurs ---");
        for (Utilisateur user : cc.getUtilisateurs()) {
            System.out.println("- [" + user.getId() + "] " + user.getType() + " : " + user.getNom() + " " + user.getPrenom() + " (" + user.getEmail() + ")");
        }

        System.out.println("\n--- Utilisateurs de type " + modifie.getType() + " ---");
        for (Utilisateur user : cc.listerParType(modifie.getClass())) {
            System.out.println("- [" + user.getId() + "] " + user.getType() + " : " + user.getNom() + " " + user.getPrenom() + " (" + user.getEmail() + ")");
        }
    }

    private void afficherMessage(String texte, boolean erreur) {
        labelMessage.setForeground(erreur ? Theme.ERREUR : Theme.SUCCES);
        labelMessage.setText(texte);
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }
}
