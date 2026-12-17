package doctopaslibre.model;


import java.time.LocalDate;

public class Ordonnance extends DocumentMedical {

    private boolean parcoursOrdonne;
    private boolean soinsInfirmiersRequis;
    private int seancesKine;

    public Ordonnance(LocalDate date, boolean parcoursOrdonne, boolean soinsInfirmiersRequis, int seancesKine) {
        super(date);
        this.parcoursOrdonne = parcoursOrdonne;
        this.soinsInfirmiersRequis = soinsInfirmiersRequis;
        this.seancesKine = seancesKine;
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