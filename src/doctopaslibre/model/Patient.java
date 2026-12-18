package doctopaslibre.model;

import java.time.LocalDateTime;

public class Patient extends Utilisateur {

    private String adresse;
    private double latitude;
    private double longitude;
    private String mutuelle;
    private String iban; 
    private String numeroSecu;
    private LocalDateTime dateConsentementSante;

    public Patient(int id, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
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

    public String getMutuelle() {
        return mutuelle;
    }

    public void setMutuelle(String mutuelle) {
        this.mutuelle = mutuelle;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getNumeroSecu() {
        return numeroSecu;
    }

    public void setNumeroSecu(String numeroSecu) {
        this.numeroSecu = numeroSecu;
    }

    public LocalDateTime getDateConsentementSante() {
        return dateConsentementSante;
    }

    public void setDateConsentementSante(LocalDateTime dateConsentementSante) {
        this.dateConsentementSante = dateConsentementSante;
    }

    // dit si un patient est patient+ ou non
    public boolean estSantePlus() {
        return false;
    }

    @Override
    public String getType() {
        return "Patient";
    }

}
