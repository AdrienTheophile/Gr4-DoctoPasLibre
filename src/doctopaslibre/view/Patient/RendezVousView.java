package doctopaslibre.view.Patient;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

import doctopaslibre.model.RendezVous;
import doctopaslibre.model.Patient;
import doctopaslibre.model.Medecin;
import doctopaslibre.controller.PatientController;

public class RendezVousView extends JFrame {

    public RendezVousView(Patient p, Medecin m, PatientController controller, double tarifApplique) {

        setTitle("Prendre un rendez-vous");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        // Création des champs de saisie
        JTextField date = new JTextField();
        JTextField heureDebut = new JTextField();
        JTextField heureFin = new JTextField();
        JTextField motif = new JTextField();

        JButton confirmer = new JButton("Confirmer");

        // Ajouter les composants
        panel.add(new JLabel("Médecin"));
        panel.add(new JLabel(m.getNom()));

        panel.add(new JLabel("Date (AAAA-MM-JJ)"));
        panel.add(date);

        panel.add(new JLabel("Heure de début (HH:MM)"));
        panel.add(heureDebut);

        panel.add(new JLabel("Heure de fin (HH:MM)"));
        panel.add(heureFin);

        panel.add(new JLabel("Motif de consultation"));
        panel.add(motif);

        panel.add(confirmer);

        add(panel);

        // Action du bouton Confirmer
        confirmer.addActionListener(e -> {

            LocalDate jour = LocalDate.parse(date.getText());

            LocalDateTime debut = LocalDateTime.of(
                    jour,
                    LocalTime.parse(heureDebut.getText())
            );

            LocalDateTime fin = LocalDateTime.of(
                    jour,
                    LocalTime.parse(heureFin.getText())
            );

            String raison = motif.getText();

            RendezVous rdv = controller.prendreRdv(
                    p, m, debut, fin, raison, tarifApplique
            );

            if (rdv != null) {
                JOptionPane.showMessageDialog(this,
                        "Rendez-vous confirmé !");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Réservation impossible.");
            }
        });
    }
}