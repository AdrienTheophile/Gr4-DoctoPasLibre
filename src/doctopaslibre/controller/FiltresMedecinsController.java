package doctopaslibre.controller;

import doctopaslibre.model.Disponibilite;
import doctopaslibre.model.MedecinSpecialite;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class FiltresMedecinsController {

    /**
     * PS+1 : garde les médecins qui ont la bonne spécialité
     * et au moins un créneau dans les jours et la plage horaire choisis.
     * specialites vide = toutes les spécialités ; jours vide = tous les jours.
     */
    public List<MedecinSpecialite> filtrer(List<MedecinSpecialite> medecins, Set<DayOfWeek> jours,
                                          LocalTime debut, LocalTime fin, Set<String> specialites) {
        List<MedecinSpecialite> resultat = new ArrayList<>();
        for (MedecinSpecialite ms : medecins) {
            if (ms.isActif() && aLaBonneSpecialite(ms, specialites) ) { // && aUnCreneau(ms, jours, debut, fin) 
                resultat.add(ms);
            }
        }
        return resultat;
    }

    private boolean aLaBonneSpecialite(MedecinSpecialite ms, Set<String> specialites) {
        return specialites.isEmpty() || specialites.contains(ms.getSpecialite().getCode());
    }

    /*
     * Vérifie si le médecin a un créneau correspondant aux critères donnés.
     *
    private boolean aUnCreneau(MedecinSpecialite ms, Set<DayOfWeek> jours, LocalTime debut, LocalTime fin) {
        for (Disponibilite d : ms.getDisponibilites()) {
            if (d.correspond(jours, debut, fin)) {
                return true;
            }
        }
        return false;
    }*/
}