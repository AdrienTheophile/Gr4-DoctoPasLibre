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

    private final Medecin medecin;
    private final Scanner scanner;
    private final List<Patient> patients;

    // Constructeur pour la console
    public MedecinController(
            Medecin medecin,
            Scanner scanner,
            List<Patient> patients) {

        this.medecin = medecin;
        this.scanner = scanner;
        this.patients = new ArrayList<>(patients);
    }

    // Constructeur pour l'interface graphique
    public MedecinController(
            Medecin medecin,
            List<Patient> patients) {

        this(medecin, null, patients);
    }

    // ========================================
    // METHODES POUR L'INTERFACE GRAPHIQUE
    // ========================================

    public List<MedecinSpecialite> getSpecialitesMedecin() {
        return new ArrayList<>(medecin.getSpecialites());
    }

    public List<Specialite> getCatalogueSpecialites() {

        return List.of(
            new Cardiologie(),
            new Dermatologie(),
            new Chirurgie()
        );
    }

    public List<Patient> getPatientsAccessibles() {
        return new ArrayList<>(patients);
    }

    public List<Ordonnance> getOrdonnancesMedecin() {
        return new ArrayList<>(medecin.getOrdonnances());
    }

    public List<String> getJustificatifsMedecin() {
        return new ArrayList<>(medecin.getJustificatifs());
    }

    public StatutVerification getStatutVerification() {
        return medecin.getStatut();
    }

    public PolitiqueAnnulation getPolitiqueAnnulation() {
        return medecin.getPolitiqueAnnulation();
    }

    // ========================================
    // US.M1 - GESTION DES SPECIALITES
    // ========================================

    // Rechercher une specialite par son code
    public MedecinSpecialite rechercherSpecialite(String code) {

        for (MedecinSpecialite ms : medecin.getSpecialites()) {

            if (ms.getSpecialite().getCode()
                    .equalsIgnoreCase(code)) {

                return ms;
            }
        }

        return null;
    }

    // Ajouter une specialite sans doublon
    public boolean ajouterSpecialite(Specialite specialite) {

        if (specialite == null
            || rechercherSpecialite(specialite.getCode()) != null) {

            System.out.println("Specialite deja existante");
            return false;
        }

        MedecinSpecialite nouvelle = new MedecinSpecialite(
            specialite,
            medecin.getTarifConsultation(),
            medecin.getDureeConsultationMin()
        );

        medecin.ajouterSpecialite(nouvelle);

        System.out.println("Specialite ajoutee");

        return true;
    }

    // Supprimer une specialite
    public boolean supprimerSpecialite(String code) {

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null) {

            System.out.println("Specialite introuvable");
            return false;
        }

        medecin.supprimerSpecialite(ms);

        System.out.println("Specialite supprimee");

        return true;
    }

    // Ajouter une orientation compatible
    public boolean ajouterOrientation(
            String code,
            Orientation orientation) {

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null || orientation == null) {

            System.out.println("Specialite ou orientation invalide");
            return false;
        }

        if (!ms.getSpecialite().orientationsPossibles()
                .contains(orientation)) {

            System.out.println("Orientation incompatible");
            return false;
        }

        if (ms.getOrientations().contains(orientation)) {

            System.out.println("Orientation deja existante");
            return false;
        }

        ms.ajouterOrientation(orientation);

        System.out.println("Orientation ajoutee");

        return true;
    }

    // Supprimer une orientation
    public boolean supprimerOrientation(
            String code,
            Orientation orientation) {

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null
            || !ms.getOrientations().contains(orientation)) {

            System.out.println("Orientation introuvable");
            return false;
        }

        ms.supprimerOrientation(orientation);

        System.out.println("Orientation supprimee");

        return true;
    }

    // ========================================
    // US.M3 - POLITIQUE D'ANNULATION
    // ========================================

    // Definir ou modifier la politique du medecin
    public boolean modifierPolitiqueAnnulation(
            TypePolitique type,
            int delai) {

        if (type == null || delai < 0) {
            return false;
        }

        // Le delai est uniquement utilise pour DELAI
        int heures = type == TypePolitique.DELAI
            ? delai : 0;

        PolitiqueAnnulation politique =
            new PolitiqueAnnulation(type, heures);

        medecin.setPolitiqueAnnulation(politique);

        return true;
    }

    // ========================================
    // US.M4 - DIPLOMES ET CERTIFICATIONS
    // ========================================

    // Fournir une reference de justificatif
    public boolean fournirJustificatif(String document) {

        if (document == null || document.isBlank()) {
            return false;
        }

        document = document.trim();

        if (medecin.getJustificatifs().contains(document)) {
            return false;
        }

        medecin.fournirJustificatif(document);

        // Le dossier doit etre examine par le moderateur
        medecin.setStatut(
            StatutVerification.EN_ATTENTE
        );

        return true;
    }

    // ========================================
    // US.M5 - COORDONNEES BANCAIRES
    // ========================================

    // Afficher uniquement les derniers chiffres de l'IBAN
    public String getIbanMasque() {

        String iban = medecin.getIban();

        if (iban == null || iban.isBlank()) {
            return "Non renseigné";
        }

        return "•••• " + iban.substring(
            Math.max(0, iban.length() - 4)
        );
    }

    // Methode utilisee par le menu console
    // L'interface Swing utilise CompteController
    public void renseignerCoordonneesBancaires() {

        System.out.println(
            "\n--- COORDONNEES BANCAIRES ---"
        );

        System.out.print("Saisir un IBAN fictif : ");

        String iban = scanner.nextLine()
            .replaceAll("\\s+", "")
            .toUpperCase();

        // Verification du format IBAN francais
        if (iban.matches("FR[0-9]{12}[A-Z0-9]{11}[0-9]{2}")) {

            medecin.setIban(iban);

            System.out.println(
                "Coordonnees bancaires enregistrees"
            );

        } else {

            System.out.println("Format IBAN invalide");
        }
    }

    // ========================================
    // US.M7 - ORDONNANCE NUMERIQUE
    // ========================================

    // Creer une ordonnance a partir des choix du medecin
    public boolean redigerOrdonnance(
            Patient patient,
            boolean parcoursOrdonne,
            boolean soinsInfirmiers,
            int seancesKine,
            List<String> medicaments,
            List<Specialite> specialites) {

        // Verifier les informations
        if (patient == null
            || !patients.contains(patient)
            || seancesKine < 0
            || medicaments == null
            || specialites == null) {

            return false;
        }

        // Creer l'ordonnance associee au medecin et au patient
        Ordonnance ordonnance = new Ordonnance(
            medecin,
            patient,
            LocalDate.now(),
            parcoursOrdonne,
            soinsInfirmiers,
            seancesKine
        );

        // Ajouter les medicaments fictifs
        for (String nom : medicaments) {

            if (nom != null && !nom.isBlank()) {

                Medicament medicament =
                    new Medicament(nom.trim());

                ordonnance.ajouterMedicament(medicament);
            }
        }

        // Ajouter les specialites choisies par le medecin
        for (Specialite specialite : specialites) {

            if (specialite != null) {

                boolean existe = false;

                for (Specialite s : ordonnance.getSpecialites()) {

                    if (s.getCode().equals(specialite.getCode())) {

                        existe = true;
                    }
                }

                if (!existe) {
                    ordonnance.ajouterSpecialite(specialite);
                }
            }
        }

        // Ne pas enregistrer une ordonnance vide
        if (ordonnance.getMedicaments().isEmpty()
            && ordonnance.getSpecialites().isEmpty()
            && !soinsInfirmiers
            && seancesKine == 0) {

            return false;
        }

        // Associer l'ordonnance au medecin
        medecin.ajouterOrdonnance(ordonnance);

        return true;
    }

    // ========================================
    // METHODES UTILITAIRES POUR LA CONSOLE
    // ========================================

    // Lire un entier positif ou nul
    public int lireEntier() {

        while (true) {

            String saisie = scanner.nextLine().trim();

            try {

                int nombre = Integer.parseInt(saisie);

                if (nombre >= 0) {
                    return nombre;
                }

                System.out.print(
                    "Saisir un nombre positif ou nul : "
                );

            } catch (NumberFormatException e) {

                System.out.print(
                    "Saisir un nombre entier : "
                );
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
    // CONSOLE - GESTION DES SPECIALITES
    // ========================================

    public void afficherSpecialites() {

        if (medecin.getSpecialites().isEmpty()) {

            System.out.println("Aucune specialite");

        } else {

            for (MedecinSpecialite ms : medecin.getSpecialites()) {

                System.out.println("--------------------");

                System.out.println(
                    "Code : " + ms.getSpecialite().getCode()
                );

                System.out.println(
                    "Specialite : "
                    + ms.getSpecialite().getLibelle()
                );

                System.out.println(
                    "Tarif : " + ms.getTarif()
                );

                System.out.println(
                    "Duree : " + ms.getDureeConsultationMin()
                );

                System.out.println(
                    "Actif : " + ms.isActif()
                );

                System.out.println(
                    "Orientations : " + ms.getOrientations()
                );
            }
        }
    }

    // Choisir une specialite
    public Specialite choisirSpecialite() {

        List<Specialite> catalogue =
            getCatalogueSpecialites();

        while (true) {

            for (int i = 0; i < catalogue.size(); i++) {

                System.out.println(
                    (i + 1) + ". "
                    + catalogue.get(i).getLibelle()
                );
            }

            System.out.println("0. Retour");

            System.out.print("Votre choix : ");

            int choix = lireEntier();

            if (choix == 0) {

                return null;

            } else if (choix > 0
                       && choix <= catalogue.size()) {

                return catalogue.get(choix - 1);

            } else {

                System.out.println("Choix invalide");
            }
        }
    }

    // Choisir une orientation
    public void choisirOrientation(boolean ajouter) {

        afficherSpecialites();

        System.out.print("Code de la specialite : ");

        String code = scanner.nextLine().trim();

        MedecinSpecialite ms = rechercherSpecialite(code);

        if (ms == null) {

            System.out.println("Specialite introuvable");

        } else {

            if (ajouter) {

                System.out.println(
                    "Orientations possibles : "
                    + ms.getSpecialite().orientationsPossibles()
                );

            } else {

                System.out.println(
                    "Orientations enregistrees : "
                    + ms.getOrientations()
                );
            }

            System.out.print("Nom de l'orientation : ");

            String nom = scanner.nextLine()
                .trim()
                .toUpperCase();

            try {

                Orientation orientation =
                    Orientation.valueOf(nom);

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

    // Menu des specialites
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

                supprimerSpecialite(
                    scanner.nextLine().trim()
                );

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
    // CONSOLE - POLITIQUE D'ANNULATION
    // ========================================

    public void afficherPolitiqueAnnulation() {

        PolitiqueAnnulation politique =
            medecin.getPolitiqueAnnulation();

        if (politique == null) {

            System.out.println("Aucune politique definie");

        } else {

            System.out.println(
                "Type : " + politique.getType()
            );

            if (politique.getType() == TypePolitique.DELAI) {

                System.out.println(
                    "Delai : "
                    + politique.getDelaiHeures()
                    + " heures"
                );
            }
        }
    }

    public void modifierPolitiqueAnnulation() {

        System.out.println("1. Delai");
        System.out.println("2. Blocage manuel");
        System.out.println("0. Retour");

        System.out.print("Votre choix : ");

        String choix = scanner.nextLine().trim();

        if (choix.equals("1")) {

            System.out.print("Delai en heures : ");

            int delai = lireEntier();

            modifierPolitiqueAnnulation(
                TypePolitique.DELAI,
                delai
            );

            System.out.println("Politique enregistree");

        } else if (choix.equals("2")) {

            modifierPolitiqueAnnulation(
                TypePolitique.BLOCAGE,
                0
            );

            System.out.println("Politique enregistree");

        } else if (!choix.equals("0")) {

            System.out.println("Choix invalide");
        }
    }

    public void menuPolitiqueAnnulation() {

        String choix;

        do {

            System.out.println(
                "\n--- POLITIQUE D'ANNULATION ---"
            );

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

        } while (!choix.equals("0"));
    }

    // ========================================
    // CONSOLE - JUSTIFICATIFS
    // ========================================

    public void fournirJustificatif() {

        System.out.print("Nom du document fictif : ");

        String document = scanner.nextLine().trim();

        if (fournirJustificatif(document)) {

            System.out.println("Justificatif enregistre");
            System.out.println("En attente de verification");

        } else {

            System.out.println(
                "Document invalide ou deja fourni"
            );
        }
    }

    public void afficherJustificatifs() {

        System.out.println(
            "Statut : " + medecin.getStatut()
        );

        if (medecin.getJustificatifs().isEmpty()) {

            System.out.println(
                "Aucun justificatif en attente"
            );

        } else {

            for (String document : medecin.getJustificatifs()) {

                System.out.println("- " + document);
            }
        }
    }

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
    // CONSOLE - SELECTION DES PATIENTS
    // ========================================

    public void afficherPatients() {

        for (int i = 0; i < patients.size(); i++) {

            Patient patient = patients.get(i);

            System.out.println(
                (i + 1) + ". "
                + patient.getNom()
                + " "
                + patient.getPrenom()
            );
        }
    }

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

    // ========================================
    // CONSOLE - REDIGER UNE ORDONNANCE
    // ========================================

    public void redigerOrdonnance() {

        System.out.println("\n--- NOUVELLE ORDONNANCE ---");

        Patient patient = choisirPatient();

        if (patient == null) {
            return;
        }

        System.out.print("Parcours ordonne (oui/non) : ");

        boolean parcoursOrdonne = lireOuiNon();

        System.out.print("Soins infirmiers requis (oui/non) : ");

        boolean soinsInfirmiers = lireOuiNon();

        System.out.print("Nombre de seances de kine : ");

        int seancesKine = lireEntier();

        List<String> medicaments = new ArrayList<>();

        List<Specialite> specialites = new ArrayList<>();

        System.out.print("Nombre de medicaments fictifs : ");

        int nombreMedicaments = lireEntier();

        int i = 0;

        while (i < nombreMedicaments) {

            System.out.print(
                "Nom du medicament " + (i + 1) + " : "
            );

            String nom = scanner.nextLine().trim();

            if (!nom.isBlank()) {

                medicaments.add(nom);

                i++;

            } else {

                System.out.println("Nom invalide");
            }
        }

        System.out.print(
            "Ajouter une specialite recommandee (oui/non) : "
        );

        boolean continuer = lireOuiNon();

        while (continuer) {

            Specialite specialite = choisirSpecialite();

            if (specialite != null) {

                boolean existe = false;

                for (Specialite s : specialites) {

                    if (s.getCode().equals(specialite.getCode())) {

                        existe = true;
                    }
                }

                if (!existe) {

                    specialites.add(specialite);

                    System.out.println("Specialite ajoutee");

                } else {

                    System.out.println("Specialite deja ajoutee");
                }

                System.out.print(
                    "Ajouter une autre specialite (oui/non) : "
                );

                continuer = lireOuiNon();

            } else {

                continuer = false;
            }
        }

        // Appeler la methode commune a Swing et a la console
        boolean ok = redigerOrdonnance(
            patient,
            parcoursOrdonne,
            soinsInfirmiers,
            seancesKine,
            medicaments,
            specialites
        );

        if (ok) {

            System.out.println("Ordonnance enregistree");

        } else {

            System.out.println(
                "Ordonnance vide ou invalide"
            );
        }
    }

    // ========================================
    // CONSOLE - HISTORIQUE DES ORDONNANCES
    // ========================================

    public void afficherOrdonnances() {

        if (medecin.getOrdonnances().isEmpty()) {

            System.out.println("Aucune ordonnance");

        } else {

            for (Ordonnance ordonnance : medecin.getOrdonnances()) {

                System.out.println("\n--------------------");

                System.out.println(
                    "Date : " + ordonnance.getDate()
                );

                System.out.println(
                    "Medecin : " + ordonnance.getMedecin().getNom()
                );

                System.out.println(
                    "Patient : " + ordonnance.getPatient().getNom()
                );

                System.out.println("Medicaments :");

                for (Medicament m : ordonnance.getMedicaments()) {

                    System.out.println("- " + m.getNom());
                }

                System.out.println("Specialites recommandees :");

                for (Specialite s : ordonnance.getSpecialites()) {

                    System.out.println("- " + s.getLibelle());
                }

                System.out.println(
                    "Parcours ordonne : "
                    + ordonnance.isParcoursOrdonne()
                );

                System.out.println(
                    "Soins infirmiers : "
                    + ordonnance.isSoinsInfirmiersRequis()
                );

                System.out.println(
                    "Seances de kine : "
                    + ordonnance.getSeancesKine()
                );
            }
        }
    }

    // ========================================
    // MENU PRINCIPAL DU MEDECIN - CONSOLE
    // ========================================

    public void menuMedecin() {

        // Ne pas lancer le menu console depuis Swing
        if (scanner == null) {

            System.out.println(
                "Le menu console n'est pas disponible en mode graphique."
            );

            return;
        }

        String choix;

        System.out.println(
            "Bienvenue Dr " + medecin.getNom()
        );

        do {

            System.out.println("\n===== ESPACE MEDECIN =====");

            System.out.println("1. Gerer mes specialites");

            System.out.println(
                "2. Fournir mes diplomes et certifications"
            );

            System.out.println(
                "3. Renseigner mes coordonnees bancaires"
            );

            System.out.println(
                "4. Rediger une ordonnance numerique"
            );

            System.out.println(
                "5. Consulter mes ordonnances redigees"
            );

            System.out.println(
                "6. Gerer ma politique d'annulation"
            );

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

                System.out.println(
                    "Au revoir Dr " + medecin.getNom()
                );

            } else {

                System.out.println("Choix invalide");
            }

        } while (!choix.equals("0"));
    }
}