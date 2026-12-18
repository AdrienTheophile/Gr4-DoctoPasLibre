package doctopaslibre.model;

import doctopaslibre.model.enums.StatutVerification;
import java.util.ArrayList;
import java.util.List;

public abstract class Personnel extends Utilisateur {

    private String numeroRpps;
    private String adresse;
    private String iban;
    private StatutVerification statut;
    private double tarifConsultation;
    private int dureeConsultationMin;
    private List<String> justificatifs;

    // Constructeurs
    public Personnel(int id, String numeroRpps, String nom, String prenom, String email, String mdp) {
        super(id, nom, prenom, email, mdp);
        this.numeroRpps = numeroRpps;
        this.statut = StatutVerification.EN_ATTENTE;
        this.justificatifs = new ArrayList<>();
    }

    public Personnel(int id, String numeroRpps, String nom, String prenom, String email, String adresse, String mdp) {
        super(id, nom, prenom, email, mdp);
        this.numeroRpps = numeroRpps;
        this.adresse = adresse;
        this.statut = StatutVerification.EN_ATTENTE;
        this.justificatifs = new ArrayList<>();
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
    
    public void setIban(String iban) {
        this.iban = iban;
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

    // JUSTIFICATIFS
    // Méthode pour obtenir la liste des justificatifs
    public List<String> getJustificatifs() {
        return new ArrayList<>(justificatifs);
    }

    // Méthode pour supprimer tous les justificatifs
    public void supprimerJustificatifs() {
        this.justificatifs.clear();
    }

    // Méthode pour fournir un justificatif
    public void fournirJustificatif(String justificatif) {
        this.justificatifs.add(justificatif);
    }


}
