package doctopaslibre.controller;

import doctopaslibre.model.AbonnementSantePlus;
import doctopaslibre.model.Medecin;
import doctopaslibre.model.Patient;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AbonnementPatientController {
    //us.ps5
    public boolean abonnerSantePlus(Patient p){

        if (p.estSantePlus()){
            return false;
        }

        LocalDate dateDebut= LocalDate.now();
        LocalDate dateFin=dateDebut.plusMonths(1);
        double tarifMensuel=14.99;

        AbonnementSantePlus abonnement = new AbonnementSantePlus(dateDebut, dateFin, tarifMensuel);

        //mettre à jour le statut de l'abonnement
        p.setAbonnement(abonnement);
        return true;

    }

}
