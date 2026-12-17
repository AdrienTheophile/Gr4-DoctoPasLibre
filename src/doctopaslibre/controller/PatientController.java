package doctopaslibre.controller;
import doctopaslibre.model.Patient;
import doctopaslibre.model.RendezVous;
import doctopaslibre.model.enums.StatutRdv;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class PatientController {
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
            double distance = CalculDistance(latitude, longitude, m.getLatitude(), m.getlongitude());

            if (distance <= rayon) {
                resultat.add(m);
            }
        }

        return resultat;
    }
    //us.ps2/3 prendre rdv et renseigner la raison de consultation
    public RendezVous prendreRdv(Patient p, Medecin m,LocalDateTime debut, LocalDateTime fin, String motif, double tarifApplique){
        //verifier si patient ete bloque
        if (p.estBloque()){
            return null;
        }

        if (debut.isBefore(LocalDateTime.now())){
            return null;
        }
        if (debut.isAfter(fin)){
            return null;
        }

        RendezVous rdv=new RendezVous(p,m,debut,fin,StatutRdv.PROPOSE,motif,tarifApplique);

        return rdv;
    }


    //us.ps5
    public boolean abonnerSantePlus(Patient p){

        if (p.estSantePlus()){
            return false;
        }

        LocalDateTime dateDebut=LocalDateTime.now();
        LocalDateTime dateFin=dateDebut.plusMonths(1);
        double traifMensuel=14.99;

        AbonnementSantePlus abonnement = new AbonnementSantePlus(dateDebut, dateFin, tarifMensuel,null);

        //mettre à jour le statut de l'abonnement


        return true;

    }

    //us.ps6 annuler rdv
    public boolean annulerRdv(Patient p,RendezVous rdv){

        if (rdv.getStatut() == StatutRdv.ANNULE) {
            return false;
        }

        if (rdv.getDebut().isBefore(LocalDateTime.now())){
            return false;
        }

        rdv.setStatut(StatutRdv.ANNULE);
        return true;

    }


}
