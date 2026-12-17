package doctopaslibre.view.patient;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import doctopaslibre.model.Medecin;
import doctopaslibre.controller.PatientController;

public class RechercherMedecin extends JFrame {

    public RechercherMedecin(List<Medecin> medecins,
                                PatientController controller) {

        setTitle("Rechercher un médecin");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        // Création des champs de saisie
        JTextField latitude = new JTextField();
        JTextField longitude = new JTextField();
        JTextField rayon = new JTextField();

        // Création du bouton
        JButton rechercher = new JButton("Rechercher");

        // Création de la liste des résultats
        DefaultListModel<String> modele = new DefaultListModel<>();
        JList<String> resultat = new JList<>(modele);

        // Ajouter les composants
        panel.add(new JLabel("Latitude"));
        panel.add(latitude);

        panel.add(new JLabel("Longitude"));
        panel.add(longitude);

        panel.add(new JLabel("Rayon (km)"));
        panel.add(rayon);

        panel.add(rechercher);

        panel.add(new JLabel("Résultats"));

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(resultat), BorderLayout.CENTER);

        // Action du bouton Rechercher
        rechercher.addActionListener(e -> {

            double lat = Double.parseDouble(latitude.getText());
            double lon = Double.parseDouble(longitude.getText());
            double r = Double.parseDouble(rayon.getText());

            List<Medecin> liste = controller.rechercherMedecins(
                    medecins, lat, lon, r
            );

            //effacer les dernuers resultats
            modele.clear();

            for (Medecin m : liste) {
                modele.addElement(m.getNom());
            }
        });
    }
}
