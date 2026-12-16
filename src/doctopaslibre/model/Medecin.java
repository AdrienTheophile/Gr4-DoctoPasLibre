package doctopaslibre.model;

public class Medecin extends Personnel{

    public Medecin(String numeroRpps, String adresse,
               double latitude, double longitude,
               double tarifConsultation, int dureeConsultationMin) {

    super(numeroRpps, adresse, latitude, longitude,
          tarifConsultation, dureeConsultationMin);
    }

}
