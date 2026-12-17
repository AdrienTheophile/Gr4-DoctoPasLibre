package doctopaslibre.model;

import doctopaslibre.model.enums.Typepolitique;

public class PolitiqueAnnulation {
    private Typepolitique type;
    private int delaiHeures;

    public PolitiqueAnnulation(Typepolitique type, int delaiHeures){
        this.type=type;
        this.delaiHeures=delaiHeures;
    }

    public Typepolitique getType(){return this.type;}
    public void setType(Typepolitique type){this.type=type;}

    public int getDelaiHeures(){return this.delaiHeures;}
    public void setDelaiHeures(int delaiHeures){this.delaiHeures=delaiHeures;}

    public boolean peutReprendreRdv(Patient p){
        return true;
    }
}
