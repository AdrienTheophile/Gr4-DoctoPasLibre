package doctopaslibre.controller;

import doctopaslibre.view.MainFrame;

/**
 * Contrôleur principal reliant la vue Swing et le modèle.
 */
public class AppController {

    private final MainFrame mainFrame;

    public AppController(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
    }

    public void afficherEcran(String nomEcran) {
        mainFrame.afficherEcran(nomEcran);
    }
    
}
