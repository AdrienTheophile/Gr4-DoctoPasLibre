package doctopaslibre.controller;

import doctopaslibre.model.Medecin;
import doctopaslibre.model.Patient;
import doctopaslibre.view.MainFrame;
import java.util.List;
import java.util.Scanner;

public class AppController {

    private final MainFrame mainFrame;

    // Constructeur du controller principal
    public AppController(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
    }

    // Gestion de l'interface graphique
    public void afficherEcran(String nomEcran) {
        // mainFrame.afficherEcran(nomEcran);
    }

    // Ouvrir l'espace du medecin
    public void ouvrirEspaceMedecin(Medecin medecin,
                                   List<Patient> patients) {

        Scanner scanner = new Scanner(System.in);

        // Creer le controller avec la liste des patients
        MedecinController controller = new MedecinController(
            medecin,
            scanner,
            patients
        );

        // Lancer le menu principal du medecin
        controller.menuMedecin();
    }
}