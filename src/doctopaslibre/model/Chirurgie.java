package doctopaslibre.model;

import doctopaslibre.model.enums.Orientation;
import java.util.List;

public class Chirurgie extends Specialite {

    public Chirurgie() {
        super("CHIR", "Chirurgie");
    }

    @Override
    public List<Orientation> orientationsPossibles() {
        return List.of(
            Orientation.ORTHOPEDIQUE,
            Orientation.CARDIAQUE
        );
    }
}