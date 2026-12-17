package doctopaslibre.controller;
import doctopaslibre.model.*;
import doctopaslibre.model.enums.StatutRdv;
import doctopaslibre.model.enums.Typepolitique;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PatientController {

    List<RendezVous> rendezVous = new ArrayList<>();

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
            double distance = CalculDistance(longitude,latitude, m.getlongitude(),m.getLatitude());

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
        if (!fin.isAfter(debut)){
            return null;
        }
        if (!estDisponible(m,debut,fin)){
            return null;
        }
        if (motif==null||motif.trim().isEmpty()){
            return null;
        }

        RendezVous rdv=new RendezVous(p,m,debut,fin,StatutRdv.COMFIRME,motif,tarifApplique);
        rendezVous.add(rdv);
        return rdv;
    }

    //afficher tous les rdv
    public List<RendezVous> consulterMesRendezVous(
            Patient p, List<RendezVous> rendezVous) {

        List<RendezVous> resultat = new ArrayList<>();

        for (RendezVous rdv : rendezVous) {

            if (rdv.getPatient().equals(p)) {
                resultat.add(rdv);
            }
        }

        return resultat;
    }


    //us.ps5
    public boolean abonnerSantePlus(Patient p){

        if (p.estSantePlus()){
            return false;
        }

        LocalDate dateDebut= LocalDate.now();
        LocalDate dateFin=dateDebut.plusMonths(1);
        double tarifMensuel=14.99;

        AbonnementSantePlus abonnement = new AbonnementSantePlus(dateDebut, dateFin, tarifMensuel,null);

        //mettre à jour le statut de l'abonnement
        p.setAbonnement(abonnement);
        return true;

    }



    //us.ps6 annuler rdv
    public boolean annulerRdv(Patient p, RendezVous rdv, PolitiqueAnnulation politique){

        if (rdv.getPatient()!=p){
            return false;
        }

        if (rdv.getDebut().isBefore(LocalDateTime.now())){
            return false;
        }

        if (rdv.getStatut() != StatutRdv.PROPOSE&&rdv.getStatut() != StatutRdv.COMFIRME) {
            return false;
        }

        LocalDateTime maintenant = LocalDateTime.now();

        LocalDateTime limite = rdv.getDebut().minusHours(politique.getDelaiHeures());

        if (maintenant.isAfter(limite)) {

            if (politique.getType() == Typepolitique.DELAI) {
                return false;
            }

            if (politique.getType() == Typepolitique.BLOCAGE) {

                BlocagePatient blocage = new BlocagePatient(
                        maintenant,
                        "Annulation tardive"
                );

                p.setBlocage(blocage);
            }
        }

        rdv.setStatut(StatutRdv.ANNULE);

        return true;




    }


}
