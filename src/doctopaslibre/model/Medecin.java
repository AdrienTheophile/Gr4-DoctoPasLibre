package doctopaslibre.model;

public class Medecin extends Personnel {

    public Medecin(int id, String rpps, String nom, String prenom, String email) {
        super(id, rpps, nom, prenom, email);
    }

    @Override
    public String getType() {
        return "Medecin";
    }
   
}
