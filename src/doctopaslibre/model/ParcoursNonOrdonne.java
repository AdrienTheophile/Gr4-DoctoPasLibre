package doctopaslibre.model;

import java.util.ArrayList;
import java.util.List;

public class ParcoursNonOrdonne implements StrategieParcours {

    @Override
    public List<RendezVous> proposer(Ordonnance o, Patient p) {
        return new ArrayList<>();
    }
}