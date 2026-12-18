package doctopaslibre.controller;

import doctopaslibre.model.Medecin;

import java.util.ArrayList;
import java.util.List;

public class RechercheMedecinController {

    //calculer distance entre patient et medecin
    private double CalculDistance(double lot1,double lat1,double lot2,double lat2){
        double dlat = (lat1 - lat2) * 111;
        double dlon = (lot1 - lot2) * 111 * Math.cos(Math.toRadians(lat1));
        double distance = Math.sqrt(dlon * dlon + dlat * dlat);
        return distance;
    }

    //rechercher Medecins proche
    public List<Medecin> rechercherMedecins(List<Medecin> medecins, double latitude, double longitude, double rayon) {

        List<Medecin> resultat = new ArrayList<Medecin>();

        for (Medecin m : medecins) {
            double distance = CalculDistance(longitude,latitude, coordonnees[0],coordonnees[1]);

            if (distance <= rayon) {
                resultat.add(m);
            }
        }

        return resultat;
    }
}
