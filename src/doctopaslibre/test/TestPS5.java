package doctopaslibre.test;

import doctopaslibre.controller.AbonnementPatientController;
import doctopaslibre.model.Patient;

public class TestPS5 {

    public static void main(String[] args) {
        AbonnementPatientController c = new AbonnementPatientController();
        Patient p = new Patient(1, "Dupont", "Marie", "marie@test.fr", "motdepasse",
                "", 0, 0, "", "", "", null, null);

        System.out.println("Santé+ avant : " + p.estSantePlus());               // false
        System.out.println("Souscription : " + c.abonnerSantePlus(p));         // true
        System.out.println("Santé+ après : " + p.estSantePlus());              // true
        System.out.println("Tarif : " + p.getAbonnement().getTarifMensuel());  // 14.99
        System.out.println("Deuxième souscription : " + c.abonnerSantePlus(p)); // false
    }
}
