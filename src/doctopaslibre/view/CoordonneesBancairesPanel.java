package doctopaslibre.view;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CoordonneesBancairesPanel extends JPanel {
    private JLabel labelIban;
    private JTextField champIban;
    private JButton boutonEnregistrer;

    public CoordonneesBancairesPanel() {

    labelIban = new JLabel("IBAN :");
    champIban = new JTextField(27);
    boutonEnregistrer = new JButton("Enregistrer");

    add(labelIban);
    add(champIban);
    add(boutonEnregistrer);
    }
    public String getIbanSaisi() {
    return champIban.getText();
}

public JButton getBoutonEnregistrer() {
    return boutonEnregistrer;
}
}

