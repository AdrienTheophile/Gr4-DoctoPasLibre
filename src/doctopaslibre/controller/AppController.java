package doctopaslibre.controller;

import doctopaslibre.model.Medecin;
import doctopaslibre.model.Patient;
import doctopaslibre.view.MainFrame;

/*
 * Contrôleur principal reliant la vue Swing aux contrôleurs métier.
 */
public class AppController {

    private final MainFrame mainFrame;
    private final CompteController compteController;

    public AppController(MainFrame mainFrame, CompteController compteController) {
        this.mainFrame = mainFrame;
        this.compteController = compteController;
    }

    public CompteController getCompteController() {
        return compteController;
    }

    public void afficherAccueil() {
        mainFrame.afficherEcran(MainFrame.ECRAN_ACCUEIL);
    }

    public void afficherInscription() {
        mainFrame.afficherEcran(MainFrame.ECRAN_INSCRIPTION);
    }

    public void afficherConnexion() {
        mainFrame.afficherEcran(MainFrame.ECRAN_CONNEXION);
    }

    public void afficherEspaceConnecte() {
        mainFrame.rafraichirEspaceConnecte();
        mainFrame.afficherEcran(MainFrame.ECRAN_ESPACE_CONNECTE);
    }

    /*
     * Affiche le profil de l'utilisateur connecté
     */
    public void afficherProfil() {
        mainFrame.rafraichirProfil();
        mainFrame.afficherEcran(MainFrame.ECRAN_PROFIL);
    }

    /*
     * Actualise l'écran après déconnexion
     */
    public void deconnecter() {
        compteController.deconnecter();
        afficherAccueil();
    }

    // Recuperer le controller du medecin actuellement connecte
    public MedecinController getMedecinController() {

        if (compteController.getUtilisateurConnecte()
                instanceof Medecin medecin) {

            return new MedecinController(
                medecin,
                compteController.listerParType(Patient.class)
            );
        }

        return null;
    }

    // Afficher l'espace des specialites du medecin
    public void afficherSpecialites() {

        if (getMedecinController() != null) {
            mainFrame.afficherEcran(MainFrame.ECRAN_SPECIALITES);
        }
    }
}
