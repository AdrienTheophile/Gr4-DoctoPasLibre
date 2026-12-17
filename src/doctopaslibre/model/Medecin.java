package doctopaslibre.model;

public class Medecin extends Personnel {

    public Medecin(int id, String nom, String prenom,
            String email, String numeroRpps, String adresse,
            double tarifConsultation, int dureeConsultationMin) {

        super(id, nom, prenom, email,
            numeroRpps, adresse,
            tarifConsultation, dureeConsultationMin);
    }

    @Override
    public String getType() {
        return "Medecin";
    }
}