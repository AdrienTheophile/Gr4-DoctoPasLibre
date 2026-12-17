package doctopaslibre.model;

import java.time.LocalDateTime;

public class BloquePatient {
    private LocalDateTime date;
    private String motif;

    public BloquePatient(LocalDateTime date,String motif){
        this.date=date;
        this.motif=motif;
    }

    public LocalDateTime getDate(){return this.date;}
    public String getMotif(){return this.motif;}
}
