package doctopaslibre.model;

import doctopaslibre.model.enums.StatutVerification;

public class Moderateur extends Utilisateur{

    public Moderateur( int id, String nom, String email) {
        super(id, nom, null, email);
    }

    public void accepterVerification(Personnel p) {

    if (p.getStatut() == StatutVerification.EN_ATTENTE
            && !p.getJustificatifs().isEmpty()) {

        p.setStatut(StatutVerification.VALIDE);
        p.supprimerJustificatifs();

        System.out.println("Personnel " 
            + p.getNumeroRpps() + " : accepte");

    } else {
        System.out.println("Verification impossible");
    }
}
    public void refuserVerification(Personnel p) {

    if (p.getStatut() == StatutVerification.EN_ATTENTE
            && !p.getJustificatifs().isEmpty()) {

        p.setStatut(StatutVerification.REFUSE);
        p.supprimerJustificatifs();

        System.out.println("Personnel "
            + p.getNumeroRpps() + " : refuse");

    } else {
        System.out.println("Verification impossible");
    }
}

    @Override
    public String getType() {
        return "Moderateur";
    }

}
