
package doctopaslibre.controller;

import doctopaslibre.model.Cardiologie;
import doctopaslibre.model.Chirurgie;
import doctopaslibre.model.Dermatologie;
import doctopaslibre.model.Medecin;
import doctopaslibre.model.MedecinSpecialite;
import doctopaslibre.model.Medicament;
import doctopaslibre.model.Ordonnance;
import doctopaslibre.model.Patient;
import doctopaslibre.model.PolitiqueAnnulation;
import doctopaslibre.model.Specialite;
import doctopaslibre.model.enums.Orientation;
import doctopaslibre.model.enums.StatutVerification;
import doctopaslibre.model.enums.TypePolitique;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MedecinController {

    private Medecin medecin;
    private Scanner scanner;
    private List<Patient> patients;

    // Constructeur du controller
    public MedecinController(Medecin medecin,
                             Scanner scanner,
                             List<Patient> patients) {

        this.medecin = medecin;
        this.scanner = scanner;
        this.patients = new ArrayList<>(patients);
    }


    // ========================================
    // US.M1 - GESTION DES SPECIALITES
    // ========================================

    // Rechercher une specialite par son code
    public MedecinSpecialite rechercherSpecialite(String code) {

        for (MedecinSpecialite ms : medecin.getSpecialites()) {

            if (ms.getSpecialite().getCode().equalsIgnoreCase(code)) {
                return ms;
            }
        }

        return null;
    }

    // Ajouter une specialite au medecin
    public void ajouterSpecialite(Specialite specialite) {

        if (rechercherSpecialite(specialite.getCode()) != null) {

            System.out.println("Specialite deja existante");

        } else {

            MedecinSpecialite nouvelle = new MedecinSpecialite(
                specialite,
                medecin.getTarifConsultation(),
                medecin.getDureeConsultationMin()
            );

            medecin.ajouterSpecialite(nouvelle);

            System.out.println("Specialite ajoutee");
        }
    }

    // Supprimer une specialite
    public void supprimerSpecialite(String code) {

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms != null) {

            medecin.supprimerSpecialite(ms);
            System.out.println("Specialite supprimee");

        } else {

            System.out.println("Specialite introuvable");
        }
    }

    // Afficher les specialites du medecin
    public void afficherSpecialites() {

        if (medecin.getSpecialites().isEmpty()) {

            System.out.println("Aucune specialite");

        } else {

            for (MedecinSpecialite ms : medecin.getSpecialites()) {

                System.out.println("--------------------");

                System.out.println("Code : "
                    + ms.getSpecialite().getCode());

                System.out.println("Specialite : "
                    + ms.getSpecialite().getLibelle());

                System.out.println("Tarif : " + ms.getTarif());

                System.out.println("Duree : "
                    + ms.getDureeConsultationMin());

                System.out.println("Actif : " + ms.isActif());

                System.out.println("Orientations : "
                    + ms.getOrientations());
            }
        }
    }

    // Choisir une specialite dans la console
    public Specialite choisirSpecialite() {

        while (true) {

            System.out.println("1. Cardiologie");
            System.out.println("2. Dermatologie");
            System.out.println("3. Chirurgie");
            System.out.println("0. Retour");

            System.out.print("Votre choix : ");
            String choix = scanner.nextLine().trim();

            if (choix.equals("1")) {
                return new Cardiologie();

            } else if (choix.equals("2")) {
                return new Dermatologie();

            } else if (choix.equals("3")) {
                return new Chirurgie();

            } else if (choix.equals("0")) {
                return null;

            } else {
                System.out.println("Choix invalide");
            }
        }
    }

    // Ajouter une orientation compatible
    public void ajouterOrientation(String code,
                                   Orientation orientation) {

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null) {

            System.out.println("Specialite introuvable");

        } else if (orientation == null ||
                   !ms.getSpecialite().orientationsPossibles()
                   .contains(orientation)) {

            System.out.println("Orientation incompatible");

        } else if (ms.getOrientations().contains(orientation)) {

            System.out.println("Orientation deja existante");

        } else {

            ms.ajouterOrientation(orientation);
            System.out.println("Orientation ajoutee");
        }
    }

    // Supprimer une orientation
    public void supprimerOrientation(String code,
                                     Orientation orientation) {

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null) {

            System.out.println("Specialite introuvable");

        } else if (!ms.getOrientations().contains(orientation)) {

            System.out.println("Orientation introuvable");

        } else {

            ms.supprimerOrientation(orientation);
            System.out.println("Orientation supprimee");
        }
    }

    // Saisir une orientation
    public void choisirOrientation(boolean ajouter) {

        afficherSpecialites();

        System.out.print("Code de la specialite : ");
        String code = scanner.nextLine().trim();

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null) {

            System.out.println("Specialite introuvable");

        } else {

            if (ajouter) {

                System.out.println("Orientations possibles : "
                    + ms.getSpecialite().orientationsPossibles());

            } else {

                System.out.println("Orientations enregistrees : "
                    + ms.getOrientations());
            }

            System.out.print("Nom de l'orientation : ");
            String nom = scanner.nextLine().trim().toUpperCase();

            try {

                Orientation orientation = Orientation.valueOf(nom);

                if (ajouter) {
                    ajouterOrientation(code, orientation);
                } else {
                    supprimerOrientation(code, orientation);
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Orientation inconnue");
            }
        }
    }

    // Menu de gestion des specialites
    public void menuSpecialites() {

        String choix;

        do {

            System.out.println("\n--- MES SPECIALITES ---");
            System.out.println("1. Ajouter une specialite");
            System.out.println("2. Supprimer une specialite");
            System.out.println("3. Afficher les specialites");
            System.out.println("4. Ajouter une orientation");
            System.out.println("5. Supprimer une orientation");
            System.out.println("0. Retour");

            System.out.print("Votre choix : ");
            choix = scanner.nextLine().trim();

            if (choix.equals("1")) {

                Specialite specialite = choisirSpecialite();

                if (specialite != null) {
                    ajouterSpecialite(specialite);
                }

            } else if (choix.equals("2")) {

                afficherSpecialites();

                System.out.print("Code de la specialite : ");
                supprimerSpecialite(scanner.nextLine().trim());

            } else if (choix.equals("3")) {

                afficherSpecialites();

            } else if (choix.equals("4")) {

                choisirOrientation(true);

            } else if (choix.equals("5")) {

                choisirOrientation(false);

            } else if (!choix.equals("0")) {

                System.out.println("Choix invalide");
            }

        } while (!choix.equals("0"));
    }


    // ========================================
    // US.M4 - DIPLOMES ET CERTIFICATIONS
    // ========================================

    // Enregistrer un justificatif fictif
    public void fournirJustificatif() {

        System.out.println("\n--- FOURNIR UN JUSTIFICATIF ---");

        System.out.print("Nom du document fictif : ");
        String document = scanner.nextLine().trim();

        if (document.isEmpty()) {

            System.out.println("Nom du document invalide");

        } else if (medecin.getJustificatifs().contains(document)) {

            System.out.println("Document deja fourni");

        } else {

            medecin.fournirJustificatif(document);

            // Le document doit etre verifie par un moderateur
            medecin.setStatut(StatutVerification.EN_ATTENTE);

            System.out.println("Justificatif enregistre");
            System.out.println("En attente de verification");
        }
    }

    // Afficher les justificatifs et le statut
    public void afficherJustificatifs() {

        System.out.println("Statut : " + medecin.getStatut());

        if (medecin.getJustificatifs().isEmpty()) {

            System.out.println("Aucun justificatif en attente");

        } else {

            for (String document : medecin.getJustificatifs()) {
                System.out.println("- " + document);
            }
        }
    }

    // Menu des diplomes et certifications
    public void menuJustificatifs() {

        String choix;

        do {

            System.out.println("\n--- MES JUSTIFICATIFS ---");
            System.out.println("1. Fournir un document");
            System.out.println("2. Afficher mes justificatifs");
            System.out.println("0. Retour");

            System.out.print("Votre choix : ");
            choix = scanner.nextLine().trim();

            if (choix.equals("1")) {

                fournirJustificatif();

            } else if (choix.equals("2")) {

                afficherJustificatifs();

            } else if (!choix.equals("0")) {

                System.out.println("Choix invalide");
            }

        } while (!choix.equals("0"));
    }


    // ========================================
    // US.M5 - COORDONNEES BANCAIRES
    // ========================================

    // Saisir et verifier le format de l'IBAN
    public void renseignerCoordonneesBancaires() {

        System.out.println("\n--- COORDONNEES BANCAIRES ---");

        System.out.print("Saisir un IBAN fictif : ");

        String iban = scanner.nextLine()
            .replace(" ", "")
            .toUpperCase();

        // Verifier le format d'un IBAN francais
        if (iban.matches("FR[0-9]{12}[A-Z0-9]{11}[0-9]{2}")) {

            medecin.setIban(iban);

            System.out.println("Coordonnees bancaires enregistrees");

        } else {

            System.out.println("Format IBAN invalide");
        }
    }


    // ========================================
    // METHODES UTILITAIRES
    // ========================================

    // Lire un nombre entier positif ou nul
    public int lireEntier() {

        while (true) {

            String saisie = scanner.nextLine().trim();

            try {

                int nombre = Integer.parseInt(saisie);

                if (nombre >= 0) {
                    return nombre;
                }

                System.out.print("Saisir un nombre positif ou nul : ");

            } catch (NumberFormatException e) {

                System.out.print("Saisir un nombre entier : ");
            }
        }
    }

    // Lire une reponse oui ou non
    public boolean lireOuiNon() {

        while (true) {

            String choix = scanner.nextLine().trim();

            if (choix.equalsIgnoreCase("oui")) {

                return true;

            } else if (choix.equalsIgnoreCase("non")) {

                return false;

            } else {

                System.out.print("Repondre par oui ou non : ");
            }
        }
    }


    // ========================================
    // US.M7 - ORDONNANCE NUMERIQUE
    // ========================================

    // Afficher les patients accessibles au medecin
    public void afficherPatients() {

        for (int i = 0; i < patients.size(); i++) {

            Patient patient = patients.get(i);

            System.out.println((i + 1) + ". "
                + patient.getNom() + " "
                + patient.getPrenom());
        }
    }

    // Selectionner le patient de l'ordonnance
    public Patient choisirPatient() {

        if (patients.isEmpty()) {

            System.out.println("Aucun patient disponible");
            return null;
        }

        afficherPatients();

        System.out.println("0. Retour");
        System.out.print("Choisir un patient : ");

        int choix = lireEntier();

        if (choix > 0 && choix <= patients.size()) {

            return patients.get(choix - 1);

        } else if (choix == 0) {

            return null;

        } else {

            System.out.println("Patient introuvable");
            return null;
        }
    }

    // Rediger une ordonnance pour un patient
    public void redigerOrdonnance() {

        System.out.println("\n--- NOUVELLE ORDONNANCE ---");

        Patient patient = choisirPatient();

        if (patient == null) {
            return;
        }

        // Recuperer les informations du parcours de soins
        System.out.print("Parcours ordonne (oui/non) : ");
        boolean parcoursOrdonne = lireOuiNon();

        System.out.print("Soins infirmiers requis (oui/non) : ");
        boolean soinsInfirmiers = lireOuiNon();

        System.out.print("Nombre de seances de kine : ");
        int seancesKine = lireEntier();

        // Creer l'ordonnance associee au patient et au medecin
        Ordonnance ordonnance = new Ordonnance(
            medecin,
            patient,
            LocalDate.now(),
            parcoursOrdonne,
            soinsInfirmiers,
            seancesKine
        );

        // Ajouter les medicaments
        System.out.print("Nombre de medicaments fictifs : ");
        int nombreMedicaments = lireEntier();

        int i = 0;

        while (i < nombreMedicaments) {

            System.out.print("Nom du medicament " + (i + 1) + " : ");
            String nom = scanner.nextLine().trim();

            if (nom.isEmpty()) {

                System.out.println("Nom invalide");

            } else {

                Medicament medicament = new Medicament(nom);

                ordonnance.ajouterMedicament(medicament);
                i++;
            }
        }

        // Ajouter les specialites recommandees
        System.out.print("Ajouter une specialite recommandee (oui/non) : ");

        boolean continuer = lireOuiNon();

        while (continuer) {

            Specialite specialite = choisirSpecialite();

            if (specialite != null) {

                boolean existe = false;

                for (Specialite s : ordonnance.getSpecialites()) {

                    if (s.getCode().equals(specialite.getCode())) {
                        existe = true;
                    }
                }

                if (existe) {

                    System.out.println("Specialite deja recommandee");

                } else {

                    ordonnance.ajouterSpecialite(specialite);
                    System.out.println("Specialite recommandee ajoutee");
                }

                System.out.print("Ajouter une autre specialite (oui/non) : ");
                continuer = lireOuiNon();

            } else {

                continuer = false;
            }
        }

        // Verifier que l'ordonnance contient au moins un soin
        if (ordonnance.getMedicaments().isEmpty()
            && ordonnance.getSpecialites().isEmpty()
            && !soinsInfirmiers
            && seancesKine == 0) {

            System.out.println("Ordonnance vide : non enregistree");

        } else {

            // Enregistrer l'ordonnance dans le model
            medecin.ajouterOrdonnance(ordonnance);

            System.out.println("Ordonnance enregistree");
        }
    }

    // Afficher les ordonnances redigees par le medecin
    public void afficherOrdonnances() {

        if (medecin.getOrdonnances().isEmpty()) {

            System.out.println("Aucune ordonnance");

        } else {

            for (Ordonnance ordonnance : medecin.getOrdonnances()) {

                System.out.println("\n--------------------");

                System.out.println("Date : " + ordonnance.getDate());

                System.out.println("Medecin : "
                    + ordonnance.getMedecin().getNom());

                System.out.println("Patient : "
                    + ordonnance.getPatient().getNom());

                System.out.println("Medicaments :");

                for (Medicament m : ordonnance.getMedicaments()) {
                    System.out.println("- " + m.getNom());
                }

                System.out.println("Specialites recommandees :");

                for (Specialite s : ordonnance.getSpecialites()) {
                    System.out.println("- " + s.getLibelle());
                }

                System.out.println("Parcours ordonne : "
                    + ordonnance.isParcoursOrdonne());

                System.out.println("Soins infirmiers : "
                    + ordonnance.isSoinsInfirmiersRequis());

                System.out.println("Seances de kine : "
                    + ordonnance.getSeancesKine());
            }
        }
    }

    // Afficher la politique d'annulation actuelle
    public void afficherPolitiqueAnnulation() {
        PolitiqueAnnulation politique = medecin.getPolitiqueAnnulation();

        if (politique == null) {
            System.out.println("Aucune politique definie");
        } else {
            System.out.println("Type : " + politique.getType());

            if (politique.getType() == TypePolitique.DELAI) {
                System.out.println("Delai : "
                    + politique.getDelaiHeures() + " heures");
            }
        }
    }

    // Definir ou modifier la politique d'annulation
    public void modifierPolitiqueAnnulation() {

        System.out.println("1. Delai");
        System.out.println("2. Blocage manuel");
        System.out.println("0. Retour");
        System.out.print("Votre choix : ");

        String choix = scanner.nextLine().trim();

        if (choix.equals("1")) {
            System.out.print("Delai en heures : ");

            try {
                int delai = Integer.parseInt(scanner.nextLine().trim());

                if (delai >= 0) {
                    PolitiqueAnnulation politique =
                        new PolitiqueAnnulation(TypePolitique.DELAI, delai);

                    medecin.setPolitiqueAnnulation(politique);
                    System.out.println("Politique enregistree");
                } else {
                    System.out.println("Delai invalide");
                }
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier");
            }

        } else if (choix.equals("2")) {

            PolitiqueAnnulation politique =
                new PolitiqueAnnulation(TypePolitique.BLOCAGE, 0);

            medecin.setPolitiqueAnnulation(politique);
            System.out.println("Politique enregistree");

        } else if (!choix.equals("0")) {
            System.out.println("Choix invalide");
        }
    }

    // Menu de gestion de la politique d'annulation
    public void menuPolitiqueAnnulation() {

        String choix = "";

        while (!choix.equals("0")) {

            System.out.println("\n--- Politique d'annulation ---");
            System.out.println("1. Consulter ma politique");
            System.out.println("2. Modifier ma politique");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextLine().trim();

            if (choix.equals("1")) {
                afficherPolitiqueAnnulation();

            } else if (choix.equals("2")) {
                modifierPolitiqueAnnulation();

            } else if (!choix.equals("0")) {
                System.out.println("Choix invalide");
            }
        }
    }


    // ========================================
    // MENU PRINCIPAL DU MEDECIN
    // ========================================

    public void menuMedecin() {

        String choix;

        System.out.println("Bienvenue Dr " + medecin.getNom());

        do {

            System.out.println("\n===== ESPACE MEDECIN =====");

            System.out.println("1. Gerer mes specialites");
            System.out.println("2. Fournir mes diplomes et certifications");
            System.out.println("3. Renseigner mes coordonnees bancaires");
            System.out.println("4. Rediger une ordonnance numerique");
            System.out.println("5. Consulter mes ordonnances redigees");
            System.out.println("6. Gerer ma politique d'annulation");
            System.out.println("0. Quitter");

            System.out.print("Votre choix : ");
            choix = scanner.nextLine().trim();

            if (choix.equals("1")) {

                menuSpecialites();

            } else if (choix.equals("2")) {

                menuJustificatifs();

            } else if (choix.equals("3")) {

                renseignerCoordonneesBancaires();

            } else if (choix.equals("4")) {

                redigerOrdonnance();

            } else if (choix.equals("5")) {

                afficherOrdonnances();

            } else if (choix.equals("6")) {
                
                menuPolitiqueAnnulation();

            } else if (choix.equals("0")) {

                System.out.println("Au revoir Dr " + medecin.getNom());

            } else {

                System.out.println("Choix invalide");
            }

        } while (!choix.equals("0"));
    }
}
