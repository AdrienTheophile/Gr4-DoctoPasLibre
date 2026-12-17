package doctopaslibre.model;

import doctopaslibre.model.enums.Typepolitique;

public class PolitiqueAnnulation {
    private Typepolitique type;
    private int delaiheures;

    public PolitiqueAnnulation(Typepolitique type, int delaiheures){
        this.type=type;
        this.delaiheures=delaiheures;
    }

    public Typepolitique getType(){return this.type;}
    public void setType(Typepolitique type){this.type=type;}

    public int getDelaiheures(){return this.delaiheures;}
    public void setDelaiheures(int Delaiheures){this.delaiheures=delaiheures;}

    public boolean peutReprendreRdv(Patient p){
        return true;
    }
}
