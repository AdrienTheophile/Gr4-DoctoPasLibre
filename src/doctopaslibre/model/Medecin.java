package doctopaslibre.model;

public class Medecin extends Personnel {

    public Medecin(int id, String rpps, String nom, String prenom, String email, String motDePasse) {
        super(id, rpps, nom, prenom, email, motDePasse);
    }

    @Override
    public String getType() {
        return "Medecin";
    }
   
}
