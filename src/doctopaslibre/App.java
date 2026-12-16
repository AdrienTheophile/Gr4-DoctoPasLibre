package doctopaslibre;

import doctopaslibre.controller.CompteController;
import doctopaslibre.model.Utilisateur;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        CompteController compteController = new CompteController();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- DoctoPasLibre ---");
            System.out.println("1 - Créer un compte");
            System.out.println("2 - Se connecter");
            System.out.print("Choix : ");

            String choix = scanner.nextLine().trim();

            if (choix.equals("1")) {
                
                System.out.println("\n1 - Créer un compte Patient");
                System.out.println("2 - Créer un compte Modérateur");
                System.out.println("3 - Créer un compte Médecin");
                System.out.print("Choix : ");

                String choixCompte = scanner.nextLine().trim();

                if ( choixCompte.equals("1")) {

                    System.out.print("Nom : ");
                    String nom = scanner.nextLine().trim();
                    System.out.print("Prenom : ");
                    String prenom = scanner.nextLine().trim();
                    System.out.print("Email : ");
                    String email = scanner.nextLine().trim();
                    
                    Utilisateur u = compteController.creerPatient(nom, prenom, email);
                    afficherResultatCreation("Patient", u);
                
                } else if ( choixCompte.equals("2")) {

                    System.out.print("Nom : ");
                    String nom = scanner.nextLine().trim();
                    System.out.print("Email : ");
                    String email = scanner.nextLine().trim();
                    
                    Utilisateur u = compteController.creerModerateur(nom, email);
                    afficherResultatCreation("Modérateur", u);
                
                } else if ( choixCompte.equals("3")) {

                    System.out.print("RPPS : ");
                    String rpps = scanner.nextLine().trim();
                    System.out.print("Nom : ");
                    String nom = scanner.nextLine().trim();
                    System.out.print("Prenom : ");
                    String prenom = scanner.nextLine().trim();
                    System.out.print("Email : ");
                    String email = scanner.nextLine().trim();
                    
                    Utilisateur u = compteController.creerMedecin( rpps, nom, prenom, email);
                    afficherResultatCreation("Médecin", u);
                }

            } else if (choix.equals("2")) {
                System.out.print("Email : ");
                String email = scanner.nextLine().trim();

                Utilisateur u = compteController.trouverUtilisateurParEmail(email);

                if (u != null) {
                    u.seConnecter();
                    System.out.println("\n" + u.getType() + " connecté -> " + u.getNom() + " " + u.getPrenom());
                } else {
                    System.out.println("Aucun compte trouvé avec ce mail");
                }

            } else {
                System.out.println("Choix invalide");

            }
        }

    }

    private static void afficherResultatCreation(String role, Utilisateur u) {
        if (u == null) {
            System.out.println("Un compte existe déjà avec ce mail");
        } else {
            System.out.println(role + " créé (id=" + u.getId() + ", nom=" + u.getNom() + ").");
        }
    }

}
