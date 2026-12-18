package doctopaslibre.controller.patientplus;

import doctopaslibre.model.DocumentMedical;
import doctopaslibre.model.Facture;
import doctopaslibre.model.Ordonnance;
import doctopaslibre.model.Patient;
import doctopaslibre.model.ResultatAnalyse;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DocumentsController {

    /** Renvoie "OK" si le patient peut voir ses documents, sinon la raison. */
    public String verifierAcces(Patient patient) {
        if (!patient.estSantePlus()) {
            return "Cet espace est réservé aux abonnés Santé+.";
        }
        if (patient.getDateConsentementSante() == null) {
            return "Vous devez accepter le traitement de vos données de santé.";
        }
        return "OK";
    }

    /** Tous les documents, du plus récent au plus ancien. */
    public List<DocumentMedical> getDocuments(Patient patient) {
        List<DocumentMedical> liste = new ArrayList<>(patient.getDocuments());
        liste.sort(Comparator.comparing(DocumentMedical::getDate).reversed());
        return liste;
    }

    public List<Ordonnance> getOrdonnances(Patient patient) {
        List<Ordonnance> liste = new ArrayList<>();
        for (DocumentMedical d : getDocuments(patient)) {
            if (d instanceof Ordonnance) {
                liste.add((Ordonnance) d);
            }
        }
        return liste;
    }

    public List<Facture> getFactures(Patient patient) {
        List<Facture> liste = new ArrayList<>();
        for (DocumentMedical d : getDocuments(patient)) {
            if (d instanceof Facture) {
                liste.add((Facture) d);
            }
        }
        return liste;
    }

    public List<ResultatAnalyse> getResultats(Patient patient) {
        List<ResultatAnalyse> liste = new ArrayList<>();
        for (DocumentMedical d : getDocuments(patient)) {
            if (d instanceof ResultatAnalyse) {
                liste.add((ResultatAnalyse) d);
            }
        }
        return liste;
    }

    /** Une ligne lisible pour afficher un document. */
    public String decrire(DocumentMedical d) {
        if (d instanceof Facture) {
            Facture f = (Facture) d;
            return "Facture du " + f.getDate() + " : " + f.getMontant() + " €, reste à charge " + f.getResteACharge() + " €";
        }
        if (d instanceof Ordonnance) {
            Ordonnance o = (Ordonnance) d;
            return "Ordonnance du " + o.getDate() + " : " + o.getSeancesKine() + " séance(s) de kiné, soins infirmiers : "
                    + (o.isSoinsInfirmiersRequis() ? "oui" : "non");
        }
        if (d instanceof ResultatAnalyse) {
            ResultatAnalyse r = (ResultatAnalyse) d;
            return "Résultat d'analyse du " + r.getDate() + " : " + r.getCompteRendu();
        }
        return "Document du " + d.getDate();
    }
}