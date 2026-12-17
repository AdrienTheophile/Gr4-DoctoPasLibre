package doctopaslibre.model;

import doctopaslibre.model.enums.StatutVerification;

public abstract class Personnel extends Utilisateur {

    private String numeroRpps;
    private String adresse;
    private String iban;
    private StatutVerification statut;
    private double tarifConsultation;
    private int dureeConsultationMin;

    public Personnel(int id, String rpps, String nom, String prenom, String email, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
        this.numeroRpps = rpps;
        this.statut = StatutVerification.EN_ATTENTE;
    }

    public Personnel(int id, String rpps, String nom, String prenom, String email, String adresse, String motDePasse) {
        super(id, nom, prenom, email, motDePasse);
        this.numeroRpps = rpps;
        this.adresse = adresse;
        this.statut = StatutVerification.EN_ATTENTE;
    }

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

    public void setIban(String iban) {
        
        iban = iban.replace(" ", "");

        if ( iban.matches("FR[0-9]{12}[A-Z0-9]{11}[0-9]{2}") )
            this.iban = iban;

        else 
            System.out.println("Format IBAN invalide");
        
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

    //public abstract int getCapaciteParCreneau();

}
