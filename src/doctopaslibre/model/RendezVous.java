package doctopaslibre.model;

import doctopaslibre.model.enums.StatutRdv;

import java.time.LocalDateTime;

public class RendezVous extends EvenementMedical{
    private Patient patient;
    private Medecin medecin;
    private String motif;
    private double tarifApplique;

    public RendezVous(Patient p, Medecin m,LocalDateTime debut, LocalDateTime fin, StatutRdv statut, String motif, double tarifApplique){
        super(debut,fin,statut);
        this.patient=patient;
        this.medecin=medecin;
        this.motif=motif;
        this.tarifApplique=tarifApplique;
    }

    public Patient getPatient(){return this.patient;}

    public Medecin getMedecin() {return this.medecin;}

    public String getMotif(){return this.motif;}
    public void setMotif(String motif){this.motif=motif;}

    public double gettarifApplique(){return this.tarifApplique;}
    public void settarifApplique(double tarifApplique){this.tarifApplique=tarifApplique;}
}
