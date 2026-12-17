package doctopaslibre.model;

public class Specialite {
    private String code;
    private String libelle;

    public Specialite(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() {
        return this.code;
    }

    public String getLibelle() {
        return this.libelle;
    }
}
