
package doctopaslibre;

import doctopaslibre.controller.AppController;
import doctopaslibre.model.Medecin;
import doctopaslibre.model.Patient;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {

        // Creer un medecin fictif
        Medecin medecin = new Medecin(
            1,
            "Martin",
            "Jean",
            "medecin@example.com",
            "12345678901",
            "Toulouse",
            30.0,
            20
        );

        // Creer un premier patient fictif
        Patient patient1 = new Patient(
            2,
            "Dupont",
            "Marie",
            "patient1@example.com",
            "mdp",
            "Toulouse",
            0.0,
            0.0,
            "FICTIF1",
            "Mutuelle fictive",
            null
        );

        // Creer un deuxieme patient fictif
        Patient patient2 = new Patient(
            3,
            "Bernard",
            "Paul",
            "patient2@example.com",
            "mdp",
            "Toulouse",
            0.0,
            0.0,
            "FICTIF2",
            "Mutuelle fictive",
            null
        );

        // Creer la liste des patients
        List<Patient> patients = new ArrayList<>();

        patients.add(patient1);
        patients.add(patient2);

        // Creer le controller principal sans interface graphique
        AppController controller = new AppController(null);

        // Lancer l'espace du medecin
        controller.ouvrirEspaceMedecin(medecin, patients);
    }
}
