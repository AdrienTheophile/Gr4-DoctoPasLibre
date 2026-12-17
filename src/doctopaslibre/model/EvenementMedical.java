package doctopaslibre.model;

import doctopaslibre.model.enums.StatutRdv;

import java.time.LocalDateTime;

public abstract class EvenementMedical {
    protected LocalDateTime debut;
    protected LocalDateTime fin;
    protected StatutRdv statut;

    public EvenementMedical(LocalDateTime debut,LocalDateTime fin,StatutRdv statut){
        this.debut=debut;
        this.fin=fin;
        this.statut=statut;
    }

    public LocalDateTime getDebut(){return this.debut;}
    public void setDebut(LocalDateTime debut){this.debut=this.debut;}

    public LocalDateTime getFin(){return this.fin;}
    public void setFin(LocalDateTime fin){this.fin=fin;}

    public StatutRdv getStatut(){return this.statut;}
    public void setStatut(StatutRdv statut){this.statut=statut;}

}
