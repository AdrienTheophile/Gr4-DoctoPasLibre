package doctopaslibre.model;

import java.time.LocalDate;

public class AbonnementSantePlus extends Abonnement {

    public AbonnementSantePlus(LocalDate dateDebut, LocalDate dateFin, double tarifMensuel) {
        super(dateDebut, dateFin, tarifMensuel);
    }
}