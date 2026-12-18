package doctopaslibre.model;

import java.time.LocalDate;

public class ResultatAnalyse extends DocumentMedical {

    private String compteRendu;

    public ResultatAnalyse(LocalDate date, String compteRendu) {
        super(date);
        this.compteRendu = compteRendu;
    }

    public String getCompteRendu() {
        return compteRendu;
    }

    public void setCompteRendu(String compteRendu) {
        this.compteRendu = compteRendu;
    }
}