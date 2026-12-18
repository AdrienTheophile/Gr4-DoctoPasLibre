package doctopaslibre.model;

import doctopaslibre.model.enums.Orientation;
import java.util.List;

public class Dermatologie extends Specialite {

    public Dermatologie() {
        super("DERMATO", "Dermatologie");
    }

    @Override
    public List<Orientation> orientationsPossibles() {
        return List.of(
            Orientation.ESTHETIQUE,
            Orientation.PATHOLOGIQUE
        );
    }
}