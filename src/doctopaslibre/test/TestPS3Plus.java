package doctopaslibre.test;

import doctopaslibre.controller.patientplus.AbonnementController;
import doctopaslibre.model.AbonnementSantePlus;
import doctopaslibre.model.Patient;

import java.time.LocalDate;

public class TestPS3Plus {

    public static void main(String[] args) {
        AbonnementController c = new AbonnementController();
        Patient p = new Patient(1, "Dupont", "Marie", "marie@test.fr", "hash");

        System.out.println("Sans abonnement : " + c.arreterAbonnement(p));

        p.setAbonnement(new AbonnementSantePlus(LocalDate.now().minusMonths(2), null, 9.99));
        System.out.println("Avant : " + c.decrireAbonnement(p) + " | Santé+ : " + p.estSantePlus());

        System.out.println("Arrêt : " + c.arreterAbonnement(p));
        System.out.println("Après : " + c.decrireAbonnement(p) + " | Santé+ : " + p.estSantePlus());

        System.out.println("Deuxième arrêt : " + c.arreterAbonnement(p));
    }
}