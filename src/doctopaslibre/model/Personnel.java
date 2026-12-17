package doctopaslibre.model;

import java.util.List;
import java.util.ArrayList;

import doctopaslibre.model.enums.StatutVerification;

public abstract class Personnel extends Utilisateur {
    private String numeroRpps;
    private String adresse;
    private String iban;
    private StatutVerification statut;
    private double tarifConsultation;
    private int dureeConsultationMin;
    private List<String> justificatifs;

    // Constructeurs
    public Personnel(int id, String nom, String prenom,
        String email, String numeroRpps, String adresse,
        double tarifConsultation, int dureeConsultationMin) {

    super(id, nom, prenom, email);

    this.numeroRpps = numeroRpps;
    this.adresse = adresse;
    this.tarifConsultation = tarifConsultation;
    this.dureeConsultationMin = dureeConsultationMin;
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

    // JUSTIFICATIFS
    // Méthode pour obtenir la liste des justificatifs
    public List<String> getJustificatifs() {
        return new ArrayList<>(justificatifs);
    }
    // Méthode pour supprimer tous les justificatifs
    public void supprimerJustificatifs() {
    this.justificatifs.clear();
    }
    // Méthode pour fournir un justificatif et mettre à jour le statut
    public void fournirJustificatif(String justificatif) {
    if (justificatif != null && !justificatif.isBlank()) {
        this.justificatifs.add(justificatif);
        this.statut = StatutVerification.EN_ATTENTE;
    }
    }


}
