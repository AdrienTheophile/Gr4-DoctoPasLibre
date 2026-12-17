package doctopaslibre.test;

import doctopaslibre.controller.patientplus.CoordonneesController;
import doctopaslibre.model.Patient;

public class TestPS4Plus {

    public static void main(String[] args) {
        Patient p = new Patient(1, "Dupont", "Marie", "marie@test.fr", "hash");
        CoordonneesController c = new CoordonneesController();

        System.out.println("Test 1 (mutuelle vide) : "
                + c.enregistrerCoordonnees(p, "12 rue des Lilas", "185033155504217", "", "FR76"));

        System.out.println("Test 2 (sécu trop court) : "
                + c.enregistrerCoordonnees(p, "12 rue des Lilas", "1850331", "Mutuelle Test", "FR76"));

        System.out.println("Test 3 (tout correct) : "
                + c.enregistrerCoordonnees(p, "12 rue des Lilas", "1 85 03 31 555 042 17", "Mutuelle Test", "FR76"));

        System.out.println("Mutuelle enregistrée : " + p.getMutuelle());
        System.out.println("N° sécu enregistré : " + p.getNumeroSecu());
    }
}