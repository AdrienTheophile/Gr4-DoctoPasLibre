package doctopaslibre.model;


import java.util.List;

public interface StrategieParcours {

    List<RendezVous> proposer(Ordonnance o, Patient p);
}