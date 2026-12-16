package doctopaslibre.model;

import java.time.LocalDate;

public class Facture extends DocumentMedical {

    private double montant;
    private double resteACharge;

    public Facture(LocalDate date, double montant, double resteACharge) {
        super(date);
        this.montant = montant;
        this.resteACharge = resteACharge;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public double getResteACharge() {
        return resteACharge;
    }

    public void setResteACharge(double resteACharge) {
        this.resteACharge = resteACharge;
    }
}