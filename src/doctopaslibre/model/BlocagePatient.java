package doctopaslibre.model;

import java.time.LocalDateTime;

public class BlocagePatient {
    private LocalDateTime date;
    private String motif;

    public BlocagePatient(LocalDateTime date, String motif){
        this.date=date;
        this.motif=motif;
    }

    public LocalDateTime getDate(){return this.date;}
    public String getMotif(){return this.motif;}
}
