package doctopaslibre.model;

import java.util.ArrayList;
import java.util.List;

public class Medecin extends Personnel {

    private List<MedecinSpecialite> specialites;
    private List<Ordonnance> ordonnances;
    private PolitiqueAnnulation politiqueAnnulation;

    // Constructeur du medecin
    public Medecin(int id, String nom, String prenom,
                   String email, String numeroRpps,
                   String adresse, double tarifConsultation,
                   int dureeConsultationMin) {

        super(id, nom, prenom, email, numeroRpps,
              adresse, tarifConsultation,
              dureeConsultationMin);

        // Initialiser les listes
        this.specialites = new ArrayList<>();
        this.ordonnances = new ArrayList<>();
    }

    // Consulter la politique d'annulation du médecin
    public PolitiqueAnnulation getPolitiqueAnnulation() {
        return this.politiqueAnnulation;
    }

    // Définir la politique d'annulation du médecin
    public void setPolitiqueAnnulation(PolitiqueAnnulation politiqueAnnulation) {
        this.politiqueAnnulation = politiqueAnnulation;
    }

    @Override
    public String getType() {
        return "Medecin";
    }

    // Ajouter une specialite
    public void ajouterSpecialite(MedecinSpecialite specialite) {
        this.specialites.add(specialite);
    }

    // Supprimer une specialite
    public void supprimerSpecialite(MedecinSpecialite specialite) {
        this.specialites.remove(specialite);
    }

    // Recuperer les specialites
    public List<MedecinSpecialite> getSpecialites() {
        return new ArrayList<>(this.specialites);
    }

    // Ajouter une ordonnance
    public void ajouterOrdonnance(Ordonnance ordonnance) {
        this.ordonnances.add(ordonnance);
    }

    // Recuperer les ordonnances
    public List<Ordonnance> getOrdonnances() {
        return new ArrayList<>(this.ordonnances);
    }
}
