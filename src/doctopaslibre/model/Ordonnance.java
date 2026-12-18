package doctopaslibre.model;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ordonnance extends DocumentMedical {
    private List<Medicament> medicaments;
    private Medecin medecin;
    private Patient patient;
    private List<Specialite> specialites;
    private boolean parcoursOrdonne;
    private boolean soinsInfirmiersRequis;
    private int seancesKine;

    public Ordonnance(Medecin medecin, Patient patient, LocalDate date, boolean parcoursOrdonne, boolean soinsInfirmiersRequis, int seancesKine) {
        super(date);
        this.medecin = medecin;
        this.patient = patient;
        this.specialites = new ArrayList<>();
        this.parcoursOrdonne = parcoursOrdonne;
        this.soinsInfirmiersRequis = soinsInfirmiersRequis;
        this.seancesKine = seancesKine;
        this.medicaments = new ArrayList<>();
    }

    public Medecin getMedecin() {
    return this.medecin;}

    public Patient getPatient() {
    return this.patient;
    }

    // Medecin peut ajouter un médicament à l'ordonnance
    public void ajouterMedicament(Medicament medicament) {
    this.medicaments.add(medicament);
    }

    // Medecin peut supprimer un médicament de l'ordonnance
    public void supprimerMedicament(Medicament medicament) {
    this.medicaments.remove(medicament);
    }

    // Medecin peut consulter la liste des médicaments de l'ordonnance
    public List<Medicament> getMedicaments() {
    return new ArrayList<>(this.medicaments);
    }

    // Medecin peut ajouter une spécialité à l'ordonnance
    public void ajouterSpecialite(Specialite specialite) {
    this.specialites.add(specialite);
    }

    // Medecin peut supprimer une spécialité de l'ordonnance
    public void supprimerSpecialite(Specialite specialite) {
        this.specialites.remove(specialite);
    }

    // Medecin peut consulter la liste des spécialités de l'ordonnance
    public List<Specialite> getSpecialites() {
        return new ArrayList<>(this.specialites);
    }

    public boolean isParcoursOrdonne() {
        return parcoursOrdonne;
    }

    public void setParcoursOrdonne(boolean parcoursOrdonne) {
        this.parcoursOrdonne = parcoursOrdonne;
    }

    public boolean isSoinsInfirmiersRequis() {
        return soinsInfirmiersRequis;
    }

    public void setSoinsInfirmiersRequis(boolean soinsInfirmiersRequis) {
        this.soinsInfirmiersRequis = soinsInfirmiersRequis;
    }

    public int getSeancesKine() {
        return seancesKine;
    }

    public void setSeancesKine(int seancesKine) {
        this.seancesKine = seancesKine;
    }
}