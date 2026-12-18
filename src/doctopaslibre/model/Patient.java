package doctopaslibre.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Utilisateur{
    private String adresse;
    private double latitude;
    private double longitude;
    private String numeroSecu;
    private String mutuelle;
    private String iban;
    private LocalDateTime dateConsentementSante;
    private AbonnementSantePlus abonnement;
    private BlocagePatient blocage;
    private List<DocumentMedical> documents=new ArrayList<>();

    public Patient(int ID, String nom, String prenom, String email, String motDePasseHash, String adresse,double latitude, double longitude, String numeroSecu, String mutuelle, String iban, AbonnementSantePlus abonnement, BlocagePatient blocage) {
        super(ID,nom,prenom,email,motDePasseHash);
    }

    public String getAdresse(){return this.adresse;}
    public void setAdresse(String adresse){this.adresse=adresse;}

    public double getLatitude() {return this.latitude;}
    public void setLatitude(double latitude){this.latitude=latitude;}

    public void setLongitute(double longtitude) {this.longitude=longtitude;}
    public double getLongitute(){return this.longitude;}

    public String getNumeroSecu() {return this.numeroSecu;}
    public void setNumeroSecu(String numeroSecu) {this.numeroSecu = numeroSecu;}

    public String getMutuelle() {return this.mutuelle;}
    public void setMutuelle(String mutuelle) {this.mutuelle = mutuelle;}

    public String getIban() {return this.iban;}
    public void setIban(String iban) {this.iban = iban;}

    public LocalDateTime getDateConsentementSante() {return this.dateConsentementSante;}
    public void setDateConsentementSante(LocalDateTime dateConsentementSante) {this.dateConsentementSante = dateConsentementSante;}

    public AbonnementSantePlus getAbonnement(){return this.abonnement;}
    public void setAbonnement(AbonnementSantePlus abonnement){this.abonnement=abonnement;}

    public BlocagePatient getBlocage() {return blocage;}
    public void setBlocage(BlocagePatient blocage) {this.blocage = blocage;}

    public boolean estSantePlus(){
        return abonnement!=null && abonnement.estActif();
    }
    public boolean estBloque() {
        return blocage != null;
    }

    public List<DocumentMedical> getDocuments(){return documents;}
    public void ajouterDocument(DocumentMedical document){documents.add(document);}

    @Override
    public String getType(){return "Patient";}



}
