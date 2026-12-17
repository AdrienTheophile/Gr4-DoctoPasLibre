package doctopaslibre.controller.patientplus;

import doctopaslibre.model.Patient;

public class CoordonneesController {

    /**
     * PS+4 : vérifie et enregistre les coordonnées du patient.
     * Renvoie "OK" si tout est enregistré, sinon le message d'erreur.
     */
    public String enregistrerCoordonnees(Patient patient, String adresse, String numeroSecu,
                                         String mutuelle, String iban) {
        String secu = numeroSecu.replace(" ", "");

        if (mutuelle.trim().isEmpty()) {
            return "La mutuelle est obligatoire.";
        }
        if (!secu.isEmpty() && !secu.matches("\\d{15}")) {
            return "Le numéro de sécurité sociale doit contenir 15 chiffres.";
        }

        patient.setAdresse(adresse.trim());
        patient.setNumeroSecu(secu);
        patient.setMutuelle(mutuelle.trim());
        patient.setIban(iban.trim());
        return "OK";
    }
}