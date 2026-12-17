package doctopaslibre.model;

import doctopaslibre.model.enums.StatutVerification;

public class Moderateur extends Utilisateur{

    public Moderateur(int id, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
    }

    public void accepterVerification( Personnel p) {

        if ( !p.getStatut().equals(StatutVerification.VERIFIE)) {   
            p.setStatut( StatutVerification.VERIFIE);
            System.out.println("Staut du personnel " + p.getNom() + " " + p.getPrenom() + " -> Accepté");
        } else 
            System.out.println("Mauvais statut !");
        
    }

    public void refuserVerification ( Personnel p) {
        
        if ( p.getStatut().equals(StatutVerification.EN_ATTENTE)) {   
            p.setStatut( StatutVerification.REFUSE);
            System.out.println("Staut du personnel " + p.getNom() + " " + p.getPrenom() + " -> Refusé");
        } else 
            System.out.println("Mauvais statut !");
        
    }

    @Override
    public String getType() {
        return "Moderateur";
    }

}
