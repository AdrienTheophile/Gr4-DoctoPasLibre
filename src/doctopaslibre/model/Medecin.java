package doctopaslibre.model;

public class Medecin extends Personnel{

    public Medecin(String numeroRpps, String adresse,
               double tarifConsultation, int dureeConsultationMin) {

    super(numeroRpps, adresse,
          tarifConsultation, dureeConsultationMin);
    }

}
