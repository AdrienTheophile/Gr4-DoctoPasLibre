package doctopaslibre.model;

public class Personnel {
    private String numeroRpps;
    private String adresse;
    private double latitude;
    private double longitude;
    private String iban;
    private StatutVerification statut;
    private double tarifConsultation;
    private int dureeConsultationMin;

    // Constructeurs
    public Personnel(String numeroRpps, String adresse,
                 double latitude, double longitude,
                 double tarifConsultation, int dureeConsultationMin) {

    this.numeroRpps = numeroRpps;
    this.adresse = adresse;
    this.latitude = latitude;
    this.longitude = longitude;
    this.tarifConsultation = tarifConsultation;
    this.dureeConsultationMin = dureeConsultationMin;
    this.statut = StatutVerification.EN_ATTENTE;
}

    // Getters et Setters
    public String getNumeroRpps() {
        return numeroRpps;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public StatutVerification getStatut() {
        return statut;
    }
    
    public double getTarifConsultation() {
        return tarifConsultation;
    }

    public void setTarifConsultation(double tarifConsultation) {
        this.tarifConsultation = tarifConsultation;
    }

    public int getDureeConsultationMin() {
        return dureeConsultationMin;
    }

    public void setDureeConsultationMin(int dureeConsultationMin) {
        this.dureeConsultationMin = dureeConsultationMin;
    }
}
