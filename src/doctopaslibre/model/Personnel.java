package doctopaslibre.model;

import doctopaslibre.model.enums.StatutVerification;

public class Personnel {
    private String numeroRpps;
    private String adresse;
    private String iban;
    private StatutVerification statut;
    private double tarifConsultation;
    private int dureeConsultationMin;

    // Constructeurs
    public Personnel(String numeroRpps, String adresse,
                 double tarifConsultation, int dureeConsultationMin) {

    this.numeroRpps = numeroRpps;
    this.adresse = adresse;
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

    public String getIban() {
        return iban;
    }

    // Vérification de l'IBAN avant de le définir
    public void setIban(String iban) {
    
        iban = iban.replace(" ", "");

        if (iban.matches("FR[0-9]{12}[A-Z0-9]{11}[0-9]{2}")) {
            this.iban = iban;
        } else {
            System.out.println("Format IBAN invalide");
        }
    
    }

    public StatutVerification getStatut() {
        return statut;
    }
    public void setStatut(StatutVerification statut) {
        this.statut = statut;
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
