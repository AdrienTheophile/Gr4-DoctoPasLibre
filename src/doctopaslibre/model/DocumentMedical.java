package doctopaslibre.model;

import java.time.LocalDate;

public abstract class DocumentMedical {

    private LocalDate date;

    public DocumentMedical(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}