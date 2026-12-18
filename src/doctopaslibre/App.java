package doctopaslibre;

import doctopaslibre.controller.AppController;
import doctopaslibre.controller.CompteController;
import doctopaslibre.view.MainFrame;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            CompteController compteController = new CompteController();
            MainFrame mainFrame = new MainFrame();
            AppController appController = new AppController(mainFrame, compteController);

            mainFrame.setController(appController);
            mainFrame.setVisible(true);
        });

    }        

}
