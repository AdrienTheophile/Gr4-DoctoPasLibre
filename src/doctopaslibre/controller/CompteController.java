package doctopaslibre.controller;

import doctopaslibre.model.Medecin;
import doctopaslibre.model.Moderateur;
import doctopaslibre.model.Patient;
import doctopaslibre.model.Utilisateur;

import java.util.ArrayList;
import java.util.List;

public class CompteController {

    private final List<Utilisateur> utilisateurs = new ArrayList<>();
    private int prochainId = 1;

    public Utilisateur creerModerateur(String nom, String email) {
        if (trouverUtilisateurParEmail(email) != null) 
            return null;

        return enregistrer(new Moderateur(prochainId++, nom, email));
    }

    public Utilisateur creerPatient(String nom, String prenom, String email) {
        if (trouverUtilisateurParEmail(email) != null) 
            return null;
        
        return enregistrer(new Patient(prochainId++, nom, prenom, email));
    }

    public Utilisateur creerMedecin(String rpps, String nom, String prenom, String email) {
        if (trouverUtilisateurParEmail(email) != null) 
            return null;
        
        return enregistrer(new Medecin(prochainId++, rpps, nom, prenom, email));
    }

    // interne à la classe pour ajouter l'utilisateur à la liste des utilisateurs créés
    private Utilisateur enregistrer(Utilisateur u) {
        utilisateurs.add(u);
        return u;
    }

    //trouve un utilisateur grâce à un mail
    public Utilisateur trouverUtilisateurParEmail(String email) {
        if (email == null) 
            return null;
        
        return utilisateurs.stream().filter( u -> u.getEmail() != null && u.getEmail().equalsIgnoreCase(email)).findFirst().orElse(null);
        // equalsIgnoreCase() -> ignore majuscule et minuscule
    }

    /*
    Filtre les utilisateurs par type ( patient, medecin et moderateur)
    public <T extends Utilisateur> List<T> listerParType(Class<T> type) {
        return utilisateurs.stream()
        .filter(type::isInstance)
        .map(type::cast)
        .toList();
    }
    
    */
}
