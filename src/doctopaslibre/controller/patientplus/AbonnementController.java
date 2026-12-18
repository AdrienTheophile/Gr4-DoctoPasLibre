package doctopaslibre.controller.patientplus;

import doctopaslibre.model.AbonnementSantePlus;
import doctopaslibre.model.Patient;

import java.time.LocalDate;

public class AbonnementController {

    /** PS+3 : arrête l'abonnement Santé+. Renvoie "OK" ou la raison du refus. */
    public String arreterAbonnement(Patient patient) {
        AbonnementSantePlus abonnement = patient.getAbonnement();

        if (abonnement == null) {
            return "Vous n'avez pas d'abonnement Santé+.";
        }
        if (abonnement.estResilie()) {
            return "Votre abonnement est déjà arrêté depuis le " + abonnement.getDateResiliation() + ".";
        }
        if (!abonnement.estActif()) {
            return "Votre abonnement n'est plus actif.";
        }

        abonnement.resilier(LocalDate.now());
        return "OK";
    }

    /** Une phrase qui décrit l'état de l'abonnement, pour l'affichage. */
    public String decrireAbonnement(Patient patient) {
        AbonnementSantePlus abonnement = patient.getAbonnement();
        if (abonnement == null) {
            return "Aucun abonnement Santé+.";
        }
        if (abonnement.estResilie()) {
            return "Abonnement arrêté le " + abonnement.getDateResiliation() + ".";
        }
        if (abonnement.estActif()) {
            return "Abonnement actif depuis le " + abonnement.getDateDebut()
                    + ", " + abonnement.getTarifMensuel() + " € par mois.";
        }
        return "Abonnement inactif.";
    }
}