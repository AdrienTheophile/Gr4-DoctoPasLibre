package doctopaslibre.model;

import java.time.LocalDate;

public class TestOrdonnance {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(
    1, "Martin", "Jean",
    "medecin@example.com",
    "12345678901", "Toulouse", 30.0, 20
);

        Patient patient = new Patient(
            1, "Dupont", "Paul",
            "patient@example.com", "hash-test",
            "Toulouse", 0.0, 0.0,
            "", "", ""
        );

        Ordonnance ordonnance = new Ordonnance(
    medecin, patient, LocalDate.now(),
    false, false, 0
);

        Medicament m1 = new Medicament("Medicament A");
        Medicament m2 = new Medicament("Medicament B");

        ordonnance.ajouterMedicament(m1);
        ordonnance.ajouterMedicament(m2);

        System.out.println("Date : " + ordonnance.getDate());
        System.out.println("Medecin : " 
            + ordonnance.getMedecin().getNumeroRpps());

        System.out.println("Patient : " 
            + ordonnance.getPatient().getNom());

        System.out.println("Medicaments :");

        for (Medicament m : ordonnance.getMedicaments()) {
            System.out.println(m.getNom());
        }

        ordonnance.supprimerMedicament(m1);

        System.out.println("Nombre restant : " 
            + ordonnance.getMedicaments().size());

        Specialite s1 = new Cardiologie();

ordonnance.ajouterSpecialite(s1);

System.out.println("Specialites recommandees :");

for (Specialite s : ordonnance.getSpecialites()) {
    System.out.println(s.getLibelle());
}
    }
}