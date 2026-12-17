package doctopaslibre.view.Patient;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import doctopaslibre.model.Patient;
import doctopaslibre.model.RendezVous;
import doctopaslibre.controller.PatientController;

public class AnnulerRdvView extends JFrame {

        public AnnulerRdvView(Patient p, List<RendezVous> rendezVous, PatientController controller) {

            setTitle("Mes rendez-vous");
            setSize(800, 400);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

            // Récupérer les rendez-vous du patient
            List<RendezVous> liste =
                    controller.consulterMesRendezVous(p, rendezVous);

            // Créer les titres
            JPanel titres = new JPanel(new GridLayout(1, 5));

            titres.add(new JLabel("Médecin"));
            titres.add(new JLabel("Date"));
            titres.add(new JLabel("Motif"));
            titres.add(new JLabel("Statut"));
            titres.add(new JLabel("Action"));

            panel.add(titres);

            // Afficher chaque rendez-vous
            for (RendezVous rdv : liste) {

                JPanel ligne = new JPanel(new GridLayout(1, 5));

                JLabel medecin = new JLabel(rdv.getMedecin().getNom());
                JLabel date = new JLabel(rdv.getDebut().toString());
                JLabel motif = new JLabel(rdv.getMotif());
                JLabel statut = new JLabel(rdv.getStatut().toString());

                JButton annuler = new JButton("Annuler");

                ligne.add(medecin);
                ligne.add(date);
                ligne.add(motif);
                ligne.add(statut);
                ligne.add(annuler);

                ligne.setMaximumSize(
                        new Dimension(Integer.MAX_VALUE, 40));

                panel.add(ligne);

                // Action du bouton Annuler
                annuler.addActionListener(e -> {

                    int choix = JOptionPane.showConfirmDialog(
                            this,
                            "Voulez-vous annuler ce rendez-vous ?",
                            "Confirmation",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (choix == JOptionPane.YES_OPTION) {

                        boolean resultat =
                                controller.annulerRendezVous(p, rdv);

                        if (resultat) {

                            statut.setText(rdv.getStatut().toString());

                            annuler.setEnabled(false);

                            JOptionPane.showMessageDialog(this,
                                    "Rendez-vous annulé !");
                        } else {

                            JOptionPane.showMessageDialog(this,
                                    "Annulation impossible.");
                        }
                    }
                });
            }

            add(new JScrollPane(panel));
        }

}
