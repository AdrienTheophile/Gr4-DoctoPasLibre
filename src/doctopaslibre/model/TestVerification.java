package doctopaslibre.model;

public class TestVerification {

    public static void main(String[] args) {

        Moderateur moderateur = new Moderateur(
            1, "Admin", "admin@example.com"
        );

        // TEST 1 : ACCEPTATION
        System.out.println("--- TEST DE L'ACCEPTATION ---");

        Medecin medecin = new Medecin(
            1, "Martin", "Jean",
            "medecin@example.com",
            "12345678901", "Toulouse", 30.0, 20
        );

        medecin.fournirJustificatif("Diplome_test.pdf");
        medecin.fournirJustificatif("Certification_test.pdf");

        System.out.println("Statut initial : "
            + medecin.getStatut());

        System.out.println("Justificatifs : "
            + medecin.getJustificatifs());

        moderateur.accepterVerification(medecin);

        System.out.println("Statut final : "
            + medecin.getStatut());

        System.out.println("Justificatifs restants : "
            + medecin.getJustificatifs());


        // TEST 2 : REFUS
        System.out.println("\n--- TEST DU REFUS ---");

        Medecin medecin2 = new Medecin(
            2, "Durand", "Marie",
            "marie@example.com",
            "12345678902", "Toulouse", 30.0, 20
        );

        medecin2.fournirJustificatif("Diplome_test2.pdf");

        System.out.println("Statut initial : "
            + medecin2.getStatut());

        moderateur.refuserVerification(medecin2);

        System.out.println("Statut final : "
            + medecin2.getStatut());

        System.out.println("Justificatifs restants : "
            + medecin2.getJustificatifs());

    }
}