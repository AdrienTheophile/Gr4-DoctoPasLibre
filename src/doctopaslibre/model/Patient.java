package doctopaslibre.model;
import java.time.LocalDateTime;

public class Patient extends Utilisateur{
    private String adress;
    private double latitude;
    private double longitute;
    private String numeroSecu;
    private String mutuelle;
    private String iban;
    private LocalDateTime dateConsentementSante;

    public Patient(int ID, String nom, String prenom, String email, String motDePasseHash, String adress, double latitude, double longitute, String numeroSecu, String mutuelle, String iban) {
        super(ID, nom, prenom, email);
        this.setMdpHash(motDePasseHash);
    }

    public String getAdress(){return this.adress;}
    public void setAdress(String adress){this.adress=adress;}

    public double getLatitude() {return this.latitude;}
    public void setLatitude(double latitude){this.latitude=latitude;}

    public void setlongitute(double longtitude) {this.longitute=longtitude;}
    public double getlongitute(){return this.longitute;}

    public String getNumeroSecu() {return this.numeroSecu;}
    public void setNumeroSecu(String numeroSecu) {this.numeroSecu = numeroSecu;}

    public String getMutuelle() {return this.mutuelle;}
    public void setMutuelle(String mutuelle) {this.mutuelle = mutuelle;}

    public String getIban() {return this.iban;}
    public void setIban(String iban) {this.iban = iban;}

    public LocalDateTime getDateConsentementSante() {return this.dateConsentementSante;}
    public void setDateConsentementSante(LocalDateTime dateConsentementSante) {this.dateConsentementSante = dateConsentementSante;}

    public boolean estSantePlus() {
    throw new UnsupportedOperationException(
        "Abonnement pas encore integre"
    );}

    @Override
    public String getType() {
        return "Patient";}
    }











