package doctopaslibre.test;

import doctopaslibre.controller.patientplus.DocumentsController;
import doctopaslibre.model.AbonnementSantePlus;
import doctopaslibre.model.DocumentMedical;
import doctopaslibre.model.Facture;
import doctopaslibre.model.Ordonnance;
import doctopaslibre.model.Patient;
import doctopaslibre.model.ResultatAnalyse;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class TestPS2Plus {

    public static void main(String[] args) {
        DocumentsController c = new DocumentsController();
        Patient p = new Patient(1, "Dupont", "Marie", "marie@test.fr", "hash",
        "", 0, 0, "", "", "", null, null);
        System.out.println("Accès sans abonnement : " + c.verifierAcces(p));

        p.setAbonnement(new AbonnementSantePlus(LocalDate.now(), LocalDate.now().plusMonths(1), 9.99));
        System.out.println("Accès sans consentement : " + c.verifierAcces(p));

        p.setDateConsentementSante(LocalDateTime.now());
        System.out.println("Accès complet : " + c.verifierAcces(p));

        p.ajouterDocument(new Facture(LocalDate.of(2026, 11, 3), 50.0, 15.0));
        p.ajouterDocument(new Ordonnance(LocalDate.of(2026, 12, 1), false, true, 5));
        p.ajouterDocument(new ResultatAnalyse(LocalDate.of(2026, 12, 10), "Bilan sanguin normal"));

        System.out.println("\nTous les documents (du plus récent) :");
        for (DocumentMedical d : c.getDocuments(p)) {
            System.out.println(" - " + c.decrire(d));
        }

        System.out.println("\nNombre d'ordonnances : " + c.getOrdonnances(p).size());
        System.out.println("Nombre de factures : " + c.getFactures(p).size());
        System.out.println("Nombre de résultats : " + c.getResultats(p).size());
    }
}