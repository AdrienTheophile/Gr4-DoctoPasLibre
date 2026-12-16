package doctopaslibre;

import doctopaslibre.controller.AppController;
import doctopaslibre.view.MainFrame;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MainFrame mainFrame = new MainFrame();
            AppController controller = new AppController(mainFrame);

            mainFrame.setController(controller);
            mainFrame.setVisible(true);

        });
        
    }
}
