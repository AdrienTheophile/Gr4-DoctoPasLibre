package doctopaslibre.model;

public class TestPersonnel {

    public static void main(String[] args) {

        Medecin medecin = new Medecin(
            1, "Martin", "Jean",
            "medecin@example.com",
            "12345678901", "Toulouse", 30.0, 20
        );

        // TEST 1 : IBAN non renseigne
        System.out.println("--- TEST 1 ---");
        System.out.println(medecin.getIban());

        // TEST 2 : Format correct
        System.out.println("--- TEST 2 ---");
        medecin.setIban("FR0000000000000000000000000");
        System.out.println(medecin.getIban());

        // TEST 3 : Format incorrect
        System.out.println("--- TEST 3 ---");
        medecin.setIban("FR123");
        System.out.println(medecin.getIban());

        // TEST 4 : IBAN avec espaces
        System.out.println("--- TEST 4 ---");
        medecin.setIban("FR00 1111 1111 1111 1111 1111 111");
        System.out.println(medecin.getIban());
    }
}