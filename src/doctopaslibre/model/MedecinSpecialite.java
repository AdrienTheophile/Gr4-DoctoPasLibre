package doctopaslibre.model;

import doctopaslibre.model.enums.Orientation;
import java.util.HashSet;
import java.util.Set;

public class MedecinSpecialite {

    private Specialite specialite;
    private boolean actif;
    private double tarif;
    private int dureeConsultationMin;
    private Set<Orientation> orientations;

    // Constructeur
    public MedecinSpecialite(Specialite specialite,
                             double tarif,
                             int dureeConsultationMin) {

        this.specialite = specialite;
        this.actif = true;
        this.tarif = tarif;
        this.dureeConsultationMin = dureeConsultationMin;
        this.orientations = new HashSet<>();
    }

    // Getters
    public Specialite getSpecialite() {
        return this.specialite;
    }

    public boolean isActif() {
        return this.actif;
    }

    public double getTarif() {
        return this.tarif;
    }

    public int getDureeConsultationMin() {
        return this.dureeConsultationMin;
    }

    public Set<Orientation> getOrientations() {
        return new HashSet<>(this.orientations);
    }

    // Setters
    public void setActif(boolean actif) {
        this.actif = actif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public void setDureeConsultationMin(int dureeConsultationMin) {
        this.dureeConsultationMin = dureeConsultationMin;
    }

    // Ajouter une orientation dans la collection
    public void ajouterOrientation(Orientation orientation) {
        this.orientations.add(orientation);
    }

    // Supprimer une orientation de la collection
    public void supprimerOrientation(Orientation orientation) {
        this.orientations.remove(orientation);
    }
}