package doctopaslibre.model;

import doctopaslibre.model.enums.TypePolitique;

public class PolitiqueAnnulation {
    private TypePolitique type;
    private int delaiHeures;

    public PolitiqueAnnulation(TypePolitique type, int delaiHeures){
        this.type=type;
        this.delaiHeures=delaiHeures;
    }

    public TypePolitique getType(){return this.type;}
    public void setType(TypePolitique type){this.type=type;}

    public int getDelaiHeures(){return this.delaiHeures;}
    public void setDelaiHeures(int delaiHeures){this.delaiHeures=delaiHeures;}

    public boolean peutReprendreRdv(Patient p){
        return true;
    }
}
