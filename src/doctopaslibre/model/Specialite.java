package doctopaslibre.model;

import doctopaslibre.model.enums.Orientation;
import java.util.List;

public abstract class Specialite {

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

    public abstract List<Orientation> orientationsPossibles();
}