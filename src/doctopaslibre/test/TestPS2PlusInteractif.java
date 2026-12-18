package doctopaslibre.test;

import doctopaslibre.controller.patientplus.DocumentsController;
import doctopaslibre.model.AbonnementSantePlus;
import doctopaslibre.model.DocumentMedical;
import doctopaslibre.model.Facture;
import doctopaslibre.model.Ordonnance;
import doctopaslibre.model.Patient;
import doctopaslibre.model.ResultatAnalyse;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class TestPS2PlusInteractif {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DocumentsController c = new DocumentsController();

        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Prénom : ");
        String prenom = sc.nextLine();
        Patient p = new Patient(1, nom, prenom, "test@mail.fr", "motdepasse",
                "", 0, 0, "", "", "", null, null);
        System.out.println("Bonjour " + prenom + " !");

        String choix = "";
        while (!choix.equals("0")) {
            System.out.println();
            System.out.println("1. Vérifier mon accès à l'espace documents");
            System.out.println("2. Simuler une souscription Santé+");
            System.out.println("3. Donner mon consentement (données de santé)");
            System.out.println("4. Ajouter un document (simule le médecin ou le laboratoire)");
            System.out.println("5. Voir tous mes documents (PS+2)");
            System.out.println("6. Voir un seul type de document (PS+2)");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextLine().trim();

            if (choix.equals("1")) {
                System.out.println("Accès : " + c.verifierAcces(p));

            } else if (choix.equals("2")) {
                p.setAbonnement(new AbonnementSantePlus(LocalDate.now(), null, 14.99));
                System.out.println("Abonnement Santé+ créé.");

            } else if (choix.equals("3")) {
                p.setDateConsentementSante(LocalDateTime.now());
                System.out.println("Consentement enregistré.");

            } else if (choix.equals("4")) {
                ajouterDocument(sc, p);

            } else if (choix.equals("5")) {
                String acces = c.verifierAcces(p);
                if (!acces.equals("OK")) {
                    System.out.println(acces);
                } else {
                    afficher(c, c.getDocuments(p));
                }

            } else if (choix.equals("6")) {
                String acces = c.verifierAcces(p);
                if (!acces.equals("OK")) {
                    System.out.println(acces);
                } else {
                    System.out.print("Type (o = ordonnances, f = factures, r = résultats) : ");
                    String type = sc.nextLine().trim().toLowerCase();
                    if (type.equals("o")) {
                        afficher(c, c.getOrdonnances(p));
                    } else if (type.equals("f")) {
                        afficher(c, c.getFactures(p));
                    } else if (type.equals("r")) {
                        afficher(c, c.getResultats(p));
                    } else {
                        System.out.println("Type invalide.");
                    }
                }

            } else if (!choix.equals("0")) {
                System.out.println("Choix invalide.");
            }
        }
        System.out.println("Au revoir " + prenom + ".");
    }

    // Ajoute un document daté d'aujourd'hui, du type choisi
    private static void ajouterDocument(Scanner sc, Patient p) {
        System.out.print("Type (o = ordonnance, f = facture, r = résultat) : ");
        String type = sc.nextLine().trim().toLowerCase();
        if (type.equals("f")) {
            double montant = lireNombre(sc, "Montant (€) : ");
            double reste = lireNombre(sc, "Reste à charge (€) : ");
            p.ajouterDocument(new Facture(LocalDate.now(), montant, reste));
            System.out.println("Facture ajoutée.");
        } else if (type.equals("o")) {
            int seances = (int) lireNombre(sc, "Nombre de séances de kiné : ");
            System.out.print("Soins infirmiers requis ? (o/n) : ");
            boolean soins = sc.nextLine().trim().equalsIgnoreCase("o");
            p.ajouterDocument(new Ordonnance(LocalDate.now(), false, soins, seances));
            System.out.println("Ordonnance ajoutée.");
        } else if (type.equals("r")) {
            System.out.print("Compte rendu : ");
            p.ajouterDocument(new ResultatAnalyse(LocalDate.now(), sc.nextLine()));
            System.out.println("Résultat d'analyse ajouté.");
        } else {
            System.out.println("Type invalide.");
        }
    }

    // Affiche une liste de documents, ou un message si elle est vide
    private static void afficher(DocumentsController c, List<? extends DocumentMedical> documents) {
        if (documents.isEmpty()) {
            System.out.println("Aucun document.");
        }
        for (DocumentMedical d : documents) {
            System.out.println(" - " + c.decrire(d));
        }
    }

    // Redemande tant que la saisie n'est pas un nombre (ex. 50 ou 12.5)
    private static double lireNombre(Scanner sc, String question) {
        System.out.print(question);
        String saisie = sc.nextLine().trim().replace(",", ".");
        while (!saisie.matches("\\d+(\\.\\d+)?")) {
            System.out.print("Nombre invalide, recommencez : ");
            saisie = sc.nextLine().trim().replace(",", ".");
        }
        return Double.parseDouble(saisie);
    }
}