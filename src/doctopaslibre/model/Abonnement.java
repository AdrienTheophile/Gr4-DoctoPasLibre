package doctopaslibre.model;

import java.time.LocalDate;

public abstract class Abonnement {

    private LocalDate dateDebut;
    private LocalDate dateFin;
    private double tarifMensuel;
    private LocalDate dateResiliation;

    public Abonnement(LocalDate dateDebut, LocalDate dateFin, double tarifMensuel) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.tarifMensuel = tarifMensuel;
        this.dateResiliation = null;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public double getTarifMensuel() {
        return tarifMensuel;
    }

    public void setTarifMensuel(double tarifMensuel) {
        this.tarifMensuel = tarifMensuel;
    }

    public LocalDate getDateResiliation() {
        return dateResiliation;
    }

    public void setDateResiliation(LocalDate dateResiliation) {
        this.dateResiliation = dateResiliation;
    }

    public boolean estActif() {
        LocalDate aujourdhui = LocalDate.now();
        boolean commence = !dateDebut.isAfter(aujourdhui);
        boolean pasTermine = dateFin == null || !dateFin.isBefore(aujourdhui);
        boolean pasResilie = dateResiliation == null || dateResiliation.isAfter(aujourdhui);
        return commence && pasTermine && pasResilie;
    }
}