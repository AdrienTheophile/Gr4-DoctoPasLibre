package doctopaslibre.model;

import doctopaslibre.model.enums.Orientation;
import java.util.List;

public class Cardiologie extends Specialite {

    public Cardiologie() {
        super("CARDIO", "Cardiologie");
    }

    @Override
    public List<Orientation> orientationsPossibles() {
        return List.of();
    }
}