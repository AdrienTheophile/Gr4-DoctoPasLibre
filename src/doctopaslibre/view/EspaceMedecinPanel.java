package doctopaslibre.view;

import doctopaslibre.controller.AppController;
import doctopaslibre.controller.MedecinController;
import doctopaslibre.model.MedecinSpecialite;
import doctopaslibre.model.Medicament;
import doctopaslibre.model.Ordonnance;
import doctopaslibre.model.Patient;
import doctopaslibre.model.PolitiqueAnnulation;
import doctopaslibre.model.Specialite;
import doctopaslibre.model.enums.Orientation;
import doctopaslibre.model.enums.TypePolitique;
import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.swing.*;

public class EspaceMedecinPanel extends JPanel {

    // Couleurs du menu lateral
    private static final Color NAV = new Color(238, 243, 251);

    private static final Color NAV_ACTIF =
        new Color(224, 233, 246);

    private static final Color NAV_TEXTE =
        new Color(30, 41, 59);

    private AppController controller;

    private final JPanel contenu =
        new JPanel(new BorderLayout());

    private final Map<String, JButton> boutons =
        new LinkedHashMap<>();

    private String pageActuelle = "accueil";

    // ========================================
    // CONSTRUCTEUR
    // ========================================

    public EspaceMedecinPanel() {

        setLayout(new BorderLayout());
        setBackground(Theme.FOND);

        // Creer le menu lateral
        JPanel menu = new JPanel();

        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(NAV);

        menu.setBorder(
            BorderFactory.createEmptyBorder(24, 14, 24, 14)
        );

        menu.setPreferredSize(new Dimension(222, 500));

        JLabel titreMenu = new JLabel("Espace médecin");

        titreMenu.setForeground(Theme.TEXTE);

        titreMenu.setFont(
            new Font("SansSerif", Font.BOLD, 19)
        );

        titreMenu.setAlignmentX(Component.LEFT_ALIGNMENT);

        menu.add(titreMenu);
        menu.add(Box.createVerticalStrut(24));

        // Ajouter les fonctionnalites du medecin
        ajouterNavigation(menu, "accueil", "Vue d'ensemble");

        ajouterNavigation(
            menu, "specialites", "Mes spécialités"
        );

        ajouterNavigation(
            menu, "politique", "Politique d'annulation"
        );

        ajouterNavigation(
            menu, "justificatifs", "Diplômes et certifications"
        );

        ajouterNavigation(
            menu, "iban", "Coordonnées bancaires"
        );

        ajouterNavigation(
            menu, "ordonnances", "Mes ordonnances"
        );

        menu.add(Box.createVerticalGlue());

        // Acceder au profil existant
        JButton profil =
            boutonNavigation("Configurer mon profil");

        profil.addActionListener(e -> {

            if (controller != null) {
                controller.afficherProfil();
            }
        });

        menu.add(profil);

        contenu.setBackground(Theme.FOND);

        add(menu, BorderLayout.WEST);
        add(contenu, BorderLayout.CENTER);
    }

    public void setController(AppController controller) {
        this.controller = controller;
    }

    // Actualiser l'espace apres connexion
    public void rafraichir() {
        afficherPage("accueil", "", false);
    }

    // ========================================
    // MENU ET NAVIGATION
    // ========================================

    private JButton boutonNavigation(String texte) {

        JButton bouton = new JButton(texte);

        bouton.setFont(
            new Font("SansSerif", Font.BOLD, 13)
        );

        bouton.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        bouton.setForeground(NAV_TEXTE);
        bouton.setBackground(NAV);

        bouton.setOpaque(true);
        bouton.setFocusPainted(false);

        bouton.setBorder(
            BorderFactory.createEmptyBorder(13, 12, 13, 8)
        );

        bouton.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        bouton.setAlignmentX(Component.LEFT_ALIGNMENT);

        bouton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return bouton;
    }

    private void ajouterNavigation(
            JPanel menu,
            String id,
            String texte) {

        JButton bouton = boutonNavigation(texte);

        bouton.addActionListener(e ->
            afficherPage(id, "", false)
        );

        boutons.put(id, bouton);

        menu.add(bouton);
        menu.add(Box.createVerticalStrut(4));
    }

    // Afficher la page selectionnee
    private void afficherPage(
            String id,
            String message,
            boolean erreur) {

        if (controller == null) {
            return;
        }

        MedecinController mc =
            controller.getMedecinController();

        if (mc == null) {

            contenu.removeAll();
            contenu.revalidate();
            contenu.repaint();

            return;
        }

        pageActuelle = id;

        // Mettre en couleur le bouton actif
        boutons.forEach((cle, bouton) -> {

            boolean actif = cle.equals(pageActuelle);

            bouton.setBackground(
                actif ? NAV_ACTIF : NAV
            );

            bouton.setForeground(
                actif ? Theme.PRIMAIRE : NAV_TEXTE
            );
        });

        JPanel page;

        if ("specialites".equals(id)) {

            page = creerSpecialites(mc);

        } else if ("politique".equals(id)) {

            page = creerPolitique(mc);

        } else if ("justificatifs".equals(id)) {

            page = creerJustificatifs(mc);

        } else if ("iban".equals(id)) {

            page = creerIban(mc);

        } else if ("ordonnances".equals(id)) {

            page = creerOrdonnances(mc);

        } else {

            page = creerAccueil(mc);
        }

        // Afficher le resultat d'une action
        if (!message.isBlank()) {

            JLabel retour = new JLabel(message);

            retour.setFont(Theme.FONT_LABEL);

            retour.setForeground(
                erreur ? Theme.ERREUR : Theme.SUCCES
            );

            retour.setBorder(
                BorderFactory.createEmptyBorder(12, 0, 0, 0)
            );

            retour.setAlignmentX(Component.LEFT_ALIGNMENT);

            page.add(
                retour,
                Math.min(3, page.getComponentCount())
            );
        }

        JPanel fond = new FondScrollable();

        fond.setBackground(Theme.FOND);

        fond.setBorder(
            BorderFactory.createEmptyBorder(24, 28, 24, 28)
        );

        fond.add(page, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(fond);

        scroll.setBorder(null);

        scroll.getViewport().setBackground(Theme.FOND);

        scroll.getVerticalScrollBar().setUnitIncrement(18);

        scroll.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        contenu.removeAll();

        contenu.add(scroll, BorderLayout.CENTER);

        contenu.revalidate();
        contenu.repaint();
    }

    // Adapter la page a la largeur de la fenetre
    private static class FondScrollable
            extends JPanel implements Scrollable {

        FondScrollable() {
            super(new BorderLayout());
        }

        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        public int getScrollableUnitIncrement(
                Rectangle r,
                int orientation,
                int direction) {

            return 18;
        }

        public int getScrollableBlockIncrement(
                Rectangle r,
                int orientation,
                int direction) {

            return Math.max(18, r.height - 18);
        }

        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    // ========================================
    // COMPOSANTS GRAPHIQUES REUTILISABLES
    // ========================================

    // Creer une page
    private JPanel page(String titre, String sousTitre) {

        JPanel panneau = new JPanel();

        panneau.setLayout(
            new BoxLayout(panneau, BoxLayout.Y_AXIS)
        );

        panneau.setBackground(Theme.FOND);

        JLabel h = new JLabel(titre);

        h.setFont(Theme.FONT_TITRE);
        h.setForeground(Theme.TEXTE);

        ajouter(panneau, h);
        ajouter(panneau, note(sousTitre));

        panneau.add(Box.createVerticalStrut(20));

        return panneau;
    }

    // Creer une carte blanche
    private JPanel carte(String titre) {

        JPanel panneau = new JPanel();

        panneau.setLayout(
            new BoxLayout(panneau, BoxLayout.Y_AXIS)
        );

        panneau.setBackground(Theme.CARTE);

        panneau.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDURE),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
            )
        );

        panneau.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label = new JLabel(titre);

        label.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );

        label.setForeground(Theme.TEXTE);

        ajouter(panneau, label);

        panneau.add(Box.createVerticalStrut(12));

        return panneau;
    }

    // Creer un texte secondaire
    private JLabel note(String texte) {

        JLabel label = new JLabel(texte);

        label.setFont(
            new Font("SansSerif", Font.PLAIN, 13)
        );

        label.setForeground(Theme.TEXTE_ATTENUE);

        return label;
    }

    private void ajouter(
            JPanel parent,
            JComponent composant) {

        composant.setAlignmentX(Component.LEFT_ALIGNMENT);

        parent.add(composant);
    }

    // Ajouter un champ avec son titre
    private void champ(
            JPanel parent,
            String titre,
            JComponent composant) {

        ajouter(parent, Theme.creerLabelChamp(titre));

        parent.add(Box.createVerticalStrut(5));

        composant.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 42)
        );

        ajouter(parent, composant);

        parent.add(Box.createVerticalStrut(12));
    }

    // Regrouper plusieurs boutons
    private JPanel actions(JButton... boutonsActions) {

        JPanel ligne = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 8, 4)
        );

        ligne.setOpaque(false);

        ligne.setAlignmentX(Component.LEFT_ALIGNMENT);

        for (JButton bouton : boutonsActions) {
            ligne.add(bouton);
        }

        return ligne;
    }

    private void ajouterCarte(JPanel page, JPanel carte) {

        ajouter(page, carte);

        page.add(Box.createVerticalStrut(14));
    }

    // Creer une liste deroulante
    private <T> JComboBox<String> choix(
            List<T> objets,
            Function<T, String> nom) {

        JComboBox<String> combo = new JComboBox<>(
            objets.stream().map(nom).toArray(String[]::new)
        );

        combo.setFont(Theme.FONT_CHAMP);

        return combo;
    }

    // Recuperer l'objet selectionne
    private <T> T selection(
            JComboBox<?> combo,
            List<T> objets) {

        int index = combo.getSelectedIndex();

        return index >= 0 && index < objets.size()
            ? objets.get(index) : null;
    }

    private JCheckBox caseACocher(String texte) {

        JCheckBox cb = new JCheckBox(texte);

        cb.setOpaque(false);
        cb.setForeground(Theme.TEXTE);
        cb.setFont(Theme.FONT_CHAMP);

        return cb;
    }

    private JTextArea zoneTexte(
            int lignes,
            boolean editable) {

        JTextArea zone = new JTextArea(lignes, 28);

        zone.setFont(new Font("SansSerif", Font.PLAIN, 14));

        zone.setForeground(Theme.TEXTE);

        zone.setLineWrap(true);
        zone.setWrapStyleWord(true);
        zone.setEditable(editable);

        zone.setBorder(
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        );

        return zone;
    }

    private JScrollPane zoneScroll(
            JComponent composant,
            int hauteur) {

        JScrollPane scroll = new JScrollPane(composant);

        scroll.setBorder(
            BorderFactory.createLineBorder(Theme.BORDURE)
        );

        scroll.setPreferredSize(
            new Dimension(400, hauteur)
        );

        scroll.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, hauteur)
        );

        return scroll;
    }

    // ========================================
    // TABLEAU DE BORD DU MEDECIN
    // ========================================

    private JPanel creerAccueil(MedecinController mc) {

        JPanel page = page(
            "Tableau de bord",
            "Retrouvez vos informations et accédez à vos outils."
        );

        JPanel indicateurs = new JPanel(
            new GridLayout(1, 3, 12, 0)
        );

        indicateurs.setOpaque(false);

        indicateurs.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Nombre de specialites
        indicateurs.add(indicateur(
            "Spécialités",
            String.valueOf(mc.getSpecialitesMedecin().size())
        ));

        // Nombre d'ordonnances
        indicateurs.add(indicateur(
            "Ordonnances",
            String.valueOf(mc.getOrdonnancesMedecin().size())
        ));

        // Statut de verification
        indicateurs.add(indicateur(
            "Vérification",
            statut(mc)
        ));

        ajouter(page, indicateurs);

        page.add(Box.createVerticalStrut(20));

        // Raccourcis vers les fonctionnalites
        JPanel raccourcis = new JPanel(
            new GridLayout(0, 2, 14, 14)
        );

        raccourcis.setOpaque(false);

        raccourcis.setAlignmentX(Component.LEFT_ALIGNMENT);

        raccourcis.add(raccourci(
            "Mes spécialités",
            "Ajouter des spécialités et orientations.",
            "specialites"
        ));

        raccourcis.add(raccourci(
            "Politique d'annulation",
            "Consulter et modifier votre politique.",
            "politique"
        ));

        raccourcis.add(raccourci(
            "Diplômes et certifications",
            "Fournir vos justificatifs.",
            "justificatifs"
        ));

        raccourcis.add(raccourci(
            "Coordonnées bancaires",
            "Renseigner ou modifier votre IBAN.",
            "iban"
        ));

        raccourcis.add(raccourci(
            "Mes ordonnances",
            "Créer et consulter vos ordonnances.",
            "ordonnances"
        ));

        // Profil du medecin
        JPanel profil = carte("Mon profil");

        ajouter(profil, note(
            "Modifier vos informations personnelles."
        ));

        profil.add(Box.createVerticalStrut(12));

        JButton ouvrir =
            Theme.creerBoutonSecondaire("Ouvrir mon profil");

        ouvrir.addActionListener(e ->
            controller.afficherProfil()
        );

        ajouter(profil, ouvrir);

        raccourcis.add(profil);

        ajouter(page, raccourcis);

        return page;
    }

    private JPanel indicateur(String titre, String valeur) {

        JPanel panneau = carte(titre);

        JLabel label = new JLabel(valeur);

        label.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );

        label.setForeground(Theme.PRIMAIRE);

        ajouter(panneau, label);

        return panneau;
    }

    private JPanel raccourci(
            String titre,
            String description,
            String id) {

        JPanel panneau = carte(titre);

        ajouter(panneau, note(description));

        panneau.add(Box.createVerticalStrut(14));

        JButton ouvrir =
            Theme.creerBoutonSecondaire("Ouvrir");

        ouvrir.addActionListener(e ->
            afficherPage(id, "", false)
        );

        ajouter(panneau, ouvrir);

        return panneau;
    }

    // ========================================
    // US.M1 - GESTION DES SPECIALITES
    // ========================================

    private JPanel creerSpecialites(MedecinController mc) {

        JPanel page = page(
            "Mes spécialités",
            "Définissez les spécialités pour lesquelles vous souhaitez être référencé."
        );

        JPanel nouvelle = carte("Ajouter une spécialité");

        List<Specialite> catalogue =
            mc.getCatalogueSpecialites();

        JComboBox<String> specialites =
            choix(catalogue, Specialite::getLibelle);

        champ(
            nouvelle,
            "Spécialité disponible",
            specialites
        );

        JButton btnAjouter =
            Theme.creerBoutonPrimaire("Ajouter");

        // Ajouter une specialite
        btnAjouter.addActionListener(e -> {

            boolean ok = mc.ajouterSpecialite(
                selection(specialites, catalogue)
            );

            afficherPage(
                "specialites",
                ok ? "Spécialité ajoutée."
                   : "Cette spécialité est déjà enregistrée.",
                !ok
            );
        });

        ajouter(nouvelle, btnAjouter);

        ajouterCarte(page, nouvelle);

        JPanel gestion = carte("Spécialités enregistrées");

        List<MedecinSpecialite> inscrites =
            mc.getSpecialitesMedecin();

        if (inscrites.isEmpty()) {

            ajouter(gestion, note(
                "Vous n'avez encore ajouté aucune spécialité."
            ));

        } else {

            JComboBox<String> inscritesCombo =
                choix(
                    inscrites,
                    ms -> ms.getSpecialite().getLibelle()
                );

            champ(
                gestion,
                "Sélectionner une spécialité",
                inscritesCombo
            );

            JLabel resume = note("");

            ajouter(gestion, resume);

            gestion.add(Box.createVerticalStrut(10));

            JComboBox<Orientation> orientation =
                new JComboBox<>();

            champ(
                gestion,
                "Orientation possible",
                orientation
            );

            JButton btnAjouterOrientation =
                Theme.creerBoutonPrimaire(
                    "Ajouter l'orientation"
                );

            JButton btnSupprimerOrientation =
                Theme.creerBoutonSecondaire(
                    "Retirer l'orientation"
                );

            // Afficher les orientations compatibles
            Runnable actualiser = () -> {

                MedecinSpecialite ms =
                    selection(inscritesCombo, inscrites);

                orientation.removeAllItems();

                if (ms != null) {

                    for (Orientation o :
                            ms.getSpecialite().orientationsPossibles()) {

                        orientation.addItem(o);
                    }

                    resume.setText(
                        "Orientations enregistrées : "
                        + (ms.getOrientations().isEmpty()
                            ? "aucune"
                            : ms.getOrientations())
                    );
                }

                boolean disponible =
                    orientation.getItemCount() > 0;

                btnAjouterOrientation.setEnabled(disponible);

                btnSupprimerOrientation.setEnabled(disponible);
            };

            inscritesCombo.addActionListener(
                e -> actualiser.run()
            );

            JLabel feedback = note("");

            // Ajouter une orientation
            btnAjouterOrientation.addActionListener(e -> {

                MedecinSpecialite ms =
                    selection(inscritesCombo, inscrites);

                if (ms != null) {

                    boolean ok = mc.ajouterOrientation(
                        ms.getSpecialite().getCode(),
                        (Orientation) orientation.getSelectedItem()
                    );

                    actualiser.run();

                    feedback.setForeground(
                        ok ? Theme.SUCCES : Theme.ERREUR
                    );

                    feedback.setText(
                        ok ? "Orientation ajoutée."
                           : "Orientation déjà présente ou incompatible."
                    );
                }
            });

            // Supprimer une orientation
            btnSupprimerOrientation.addActionListener(e -> {

                MedecinSpecialite ms =
                    selection(inscritesCombo, inscrites);

                if (ms != null) {

                    boolean ok = mc.supprimerOrientation(
                        ms.getSpecialite().getCode(),
                        (Orientation) orientation.getSelectedItem()
                    );

                    actualiser.run();

                    feedback.setForeground(
                        ok ? Theme.SUCCES : Theme.ERREUR
                    );

                    feedback.setText(
                        ok ? "Orientation retirée."
                           : "Cette orientation n'est pas enregistrée."
                    );
                }
            });

            ajouter(gestion, actions(
                btnAjouterOrientation,
                btnSupprimerOrientation
            ));

            ajouter(gestion, feedback);

            // Supprimer une specialite
            JButton retirer =
                Theme.creerBoutonSecondaire(
                    "Supprimer cette spécialité"
                );

            retirer.addActionListener(e -> {

                MedecinSpecialite ms =
                    selection(inscritesCombo, inscrites);

                if (ms != null
                    && JOptionPane.showConfirmDialog(
                        this,
                        "Retirer cette spécialité et ses orientations ?",
                        "Confirmation",
                        JOptionPane.YES_NO_OPTION
                    ) == JOptionPane.YES_OPTION) {

                    boolean ok = mc.supprimerSpecialite(
                        ms.getSpecialite().getCode()
                    );

                    afficherPage(
                        "specialites",
                        ok ? "Spécialité supprimée."
                           : "Spécialité introuvable.",
                        !ok
                    );
                }
            });

            ajouter(gestion, retirer);

            actualiser.run();
        }

        ajouterCarte(page, gestion);

        return page;
    }

    // ========================================
    // US.M3 - POLITIQUE D'ANNULATION
    // ========================================

    private JPanel creerPolitique(MedecinController mc) {

        JPanel page = page(
            "Politique d'annulation",
            "Configurez la politique associée à vos rendez-vous."
        );

        JPanel panneau = carte("Ma politique");

        PolitiqueAnnulation actuelle =
            mc.getPolitiqueAnnulation();

        String ancienne = actuelle == null
            ? "Non définie"
            : actuelle.getType() == TypePolitique.DELAI
                ? "Délai : "
                    + actuelle.getDelaiHeures() + " h"
                : "Blocage manuel";

        ajouter(panneau, note(
            "Politique actuelle : " + ancienne
        ));

        panneau.add(Box.createVerticalStrut(14));

        // Choix du type de politique
        JComboBox<String> type = new JComboBox<>(
            new String[]{
                "Délai",
                "Blocage manuel"
            }
        );

        JSpinner delai = new JSpinner(
            new SpinnerNumberModel(
                0, 0, Integer.MAX_VALUE, 1
            )
        );

        if (actuelle != null) {

            type.setSelectedIndex(
                actuelle.getType() == TypePolitique.BLOCAGE
                    ? 1 : 0
            );

            delai.setValue(
                Math.max(0, actuelle.getDelaiHeures())
            );
        }

        champ(panneau, "Type de politique", type);

        champ(panneau, "Délai (en heures)", delai);

        delai.setEnabled(type.getSelectedIndex() == 0);

        // Desactiver le delai si BLOCAGE
        type.addActionListener(e ->
            delai.setEnabled(type.getSelectedIndex() == 0)
        );

        ajouter(panneau, note(
            "Prototype : aucun blocage automatique ni pénalité financière."
        ));

        panneau.add(Box.createVerticalStrut(12));

        JButton enregistrer =
            Theme.creerBoutonPrimaire(
                "Enregistrer la politique"
            );

        enregistrer.addActionListener(e -> {

            TypePolitique t =
                type.getSelectedIndex() == 0
                    ? TypePolitique.DELAI
                    : TypePolitique.BLOCAGE;

            try {

                delai.commitEdit();

                boolean ok = mc.modifierPolitiqueAnnulation(
                    t,
                    ((Number) delai.getValue()).intValue()
                );

                afficherPage(
                    "politique",
                    ok ? "Politique enregistrée."
                       : "Valeur invalide.",
                    !ok
                );

            } catch (java.text.ParseException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Saisissez un nombre d'heures valide.",
                    "Délai invalide",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        ajouter(panneau, enregistrer);

        ajouterCarte(page, panneau);

        return page;
    }

    // ========================================
    // US.M4 - DIPLOMES ET CERTIFICATIONS
    // ========================================

    private String statut(MedecinController mc) {

        if (mc.getStatutVerification() == null) {

            return "Non renseigné";
        }

        return switch (mc.getStatutVerification().name()) {

            case "VALIDE", "VERIFIE" -> "Validé";

            case "REFUSE" -> "Refusé";

            default -> "En attente";
        };
    }

    private JPanel creerJustificatifs(MedecinController mc) {

        JPanel page = page(
            "Diplômes et certifications",
            "Préparez vos justificatifs pour la modération."
        );

        JPanel etat = carte("État de vérification");

        JLabel badge = new JLabel(statut(mc));

        badge.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );

        badge.setForeground(
            "Validé".equals(statut(mc))
                ? Theme.SUCCES
                : Theme.PRIMAIRE
        );

        ajouter(etat, badge);

        ajouterCarte(page, etat);

        // Fournir un justificatif
        JPanel depot = carte("Fournir un justificatif");

        ajouter(depot, note(
            "Prototype : saisissez un nom fictif, aucun fichier réel n'est téléversé."
        ));

        depot.add(Box.createVerticalStrut(12));

        JTextField nom = Theme.creerChampTexte();

        champ(depot, "Nom du document", nom);

        JButton ajouter =
            Theme.creerBoutonPrimaire("Soumettre");

        ajouter.addActionListener(e -> {

            boolean ok = mc.fournirJustificatif(
                nom.getText()
            );

            afficherPage(
                "justificatifs",
                ok
                    ? "Justificatif enregistré. En attente de vérification."
                    : "Nom vide ou justificatif déjà fourni.",
                !ok
            );
        });

        ajouter(depot, ajouter);

        ajouterCarte(page, depot);

        // Afficher les justificatifs
        JPanel liste = carte("Justificatifs en attente");

        List<String> documents =
            mc.getJustificatifsMedecin();

        if (documents.isEmpty()) {

            ajouter(liste, note(
                "Aucun justificatif en attente."
            ));

        } else {

            JList<String> items = new JList<>(
                documents.toArray(String[]::new)
            );

            items.setFont(Theme.FONT_CHAMP);

            ajouter(liste, zoneScroll(items, 110));
        }

        ajouterCarte(page, liste);

        return page;
    }

    // ========================================
    // US.M5 - COORDONNEES BANCAIRES
    // ========================================

    private JPanel creerIban(MedecinController mc) {

        JPanel page = page(
            "Coordonnées bancaires",
            "Renseignez ou modifiez vos coordonnées."
        );

        JPanel panneau = carte("Compte bancaire");

        ajouter(panneau, note(
            "IBAN actuel : " + mc.getIbanMasque()
        ));

        panneau.add(Box.createVerticalStrut(16));

        JTextField iban = Theme.creerChampTexte();

        champ(panneau, "Nouvel IBAN", iban);

        ajouter(panneau, note(
            "Démonstration : utilisez un IBAN fictif. Seul le format est vérifié."
        ));

        panneau.add(Box.createVerticalStrut(12));

        JButton enregistrer =
            Theme.creerBoutonPrimaire("Enregistrer");

        enregistrer.addActionListener(e -> {

            // Reutiliser la logique de CompteController
            boolean ok = controller.getCompteController()
                .modifierIbanConnecte(iban.getText());

            if (ok) {

                afficherPage(
                    "iban",
                    "Coordonnées enregistrées.",
                    false
                );

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Format IBAN invalide.",
                    "Vérification",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        ajouter(panneau, enregistrer);

        ajouterCarte(page, panneau);

        return page;
    }

    // ========================================
    // US.M7 - ORDONNANCE NUMERIQUE
    // ========================================

    private JPanel creerOrdonnances(MedecinController mc) {

        JPanel page = page(
            "Mes ordonnances",
            "Rédigez une ordonnance de démonstration et consultez votre historique."
        );

        JPanel formulaire = carte("Nouvelle ordonnance");

        // Choisir le patient
        List<Patient> patients =
            mc.getPatientsAccessibles();

        JComboBox<String> patient = choix(
            patients,
            p -> p.getPrenom()
                + " " + p.getNom()
                + " – compte " + p.getId()
        );

        champ(
            formulaire,
            "Patient (comptes de démonstration)",
            patient
        );

        // Informations du parcours
        JCheckBox ordonne =
            caseACocher("Parcours ordonné");

        JCheckBox infirmiers =
            caseACocher("Soins infirmiers requis");

        ajouter(formulaire, ordonne);

        ajouter(formulaire, infirmiers);

        formulaire.add(Box.createVerticalStrut(12));

        JSpinner kine = new JSpinner(
            new SpinnerNumberModel(
                0, 0, Integer.MAX_VALUE, 1
            )
        );

        champ(
            formulaire,
            "Nombre de séances de kiné",
            kine
        );

        // Medicaments fictifs
        JTextArea medicaments = zoneTexte(3, true);

        ajouter(formulaire, Theme.creerLabelChamp(
            "Médicaments fictifs (un nom par ligne)"
        ));

        ajouter(
            formulaire,
            zoneScroll(medicaments, 88)
        );

        formulaire.add(Box.createVerticalStrut(12));

        // Specialites recommandees
        List<Specialite> catalogue =
            mc.getCatalogueSpecialites();

        JComboBox<String> orientations =
            choix(catalogue, Specialite::getLibelle);

        champ(
            formulaire,
            "Spécialité à indiquer dans le parcours",
            orientations
        );

        List<Specialite> recommandees = new ArrayList<>();

        DefaultListModel<String> choixModele =
            new DefaultListModel<>();

        JList<String> choixListe =
            new JList<>(choixModele);

        choixListe.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        choixListe.setFont(Theme.FONT_CHAMP);

        JButton ajouterSpecialite =
            Theme.creerBoutonSecondaire(
                "Ajouter au parcours"
            );

        JButton retirerSpecialite =
            Theme.creerBoutonSecondaire(
                "Retirer du parcours"
            );

        // Ajouter une specialite au parcours
        ajouterSpecialite.addActionListener(e -> {

            Specialite s =
                selection(orientations, catalogue);

            if (s != null
                && recommandees.stream()
                    .noneMatch(r ->
                        r.getCode().equals(s.getCode())
                    )) {

                recommandees.add(s);

                choixModele.addElement(s.getLibelle());
            }
        });

        // Retirer une specialite du parcours
        retirerSpecialite.addActionListener(e -> {

            int index = choixListe.getSelectedIndex();

            if (index >= 0) {

                recommandees.remove(index);

                choixModele.remove(index);
            }
        });

        ajouter(formulaire, actions(
            ajouterSpecialite,
            retirerSpecialite
        ));

        ajouter(
            formulaire,
            zoneScroll(choixListe, 80)
        );

        formulaire.add(Box.createVerticalStrut(14));

        JButton enregistrer =
            Theme.creerBoutonPrimaire(
                "Enregistrer l'ordonnance"
            );

        // Le medecin doit selectionner un patient
        enregistrer.setEnabled(!patients.isEmpty());

        if (patients.isEmpty()) {

            ajouter(formulaire, note(
                "Créez un compte patient de démonstration pour continuer."
            ));
        }

        // Transmettre les informations au controller
        enregistrer.addActionListener(e -> {

            try {

                kine.commitEdit();

                List<String> noms = medicaments.getText()
                    .lines()
                    .map(String::trim)
                    .filter(n -> !n.isBlank())
                    .toList();

                boolean ok = mc.redigerOrdonnance(
                    selection(patient, patients),
                    ordonne.isSelected(),
                    infirmiers.isSelected(),
                    ((Number) kine.getValue()).intValue(),
                    noms,
                    recommandees
                );

                if (ok) {

                    afficherPage(
                        "ordonnances",
                        "Ordonnance enregistrée.",
                        false
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Sélectionnez un patient et renseignez au moins un soin ou un médicament.",
                        "Ordonnance incomplète",
                        JOptionPane.WARNING_MESSAGE
                    );
                }

            } catch (java.text.ParseException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Nombre de séances invalide.",
                    "Vérification",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });

        ajouter(formulaire, enregistrer);

        ajouterCarte(page, formulaire);

        // ========================================
        // HISTORIQUE DES ORDONNANCES
        // ========================================

        JPanel historique =
            carte("Ordonnances enregistrées");

        JTextArea contenuHistorique =
            zoneTexte(6, false);

        List<Ordonnance> ordonnances =
            mc.getOrdonnancesMedecin();

        StringBuilder texte = new StringBuilder();

        for (Ordonnance o : ordonnances) {

            // Date et patient
            texte.append(o.getDate())
                 .append(" | ")
                 .append(o.getPatient().getPrenom())
                 .append(" ")
                 .append(o.getPatient().getNom())
                 .append("\n");

            // Medicaments
            List<String> noms = new ArrayList<>();

            for (Medicament m : o.getMedicaments()) {
                noms.add(m.getNom());
            }

            texte.append("Médicaments : ")
                 .append(
                    noms.isEmpty()
                        ? "aucun"
                        : String.join(", ", noms)
                 )
                 .append("\n");

            // Specialites du parcours
            List<String> libelles = new ArrayList<>();

            for (Specialite s : o.getSpecialites()) {

                libelles.add(s.getLibelle());
            }

            texte.append("Parcours : ")
                 .append(
                    libelles.isEmpty()
                        ? "aucun"
                        : String.join(" → ", libelles)
                 )
                 .append(
                    o.isParcoursOrdonne()
                        ? " (ordonné)"
                        : " (non ordonné)"
                 )
                 .append("\n");

            // Soins infirmiers et seances de kine
            texte.append("Soins infirmiers : ")
                 .append(
                    o.isSoinsInfirmiersRequis()
                        ? "oui"
                        : "non"
                 )
                 .append(" | Kiné : ")
                 .append(o.getSeancesKine())
                 .append(" séance(s)\n\n");
        }

        contenuHistorique.setText(
            texte.length() == 0
                ? "Aucune ordonnance."
                : texte.toString()
        );

        contenuHistorique.setCaretPosition(0);

        ajouter(
            historique,
            zoneScroll(contenuHistorique, 160)
        );

        ajouterCarte(page, historique);

        return page;
    }
}
