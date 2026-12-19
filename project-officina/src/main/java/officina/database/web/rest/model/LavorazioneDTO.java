package officina.database.web.rest.model;
import java.time.LocalDateTime;
public class LavorazioneDTO {
    private Integer id;
    private String stato;
    private String descrizione;
    private LocalDateTime dataIngresso;
    private LocalDateTime dataInizioLavorazione;
    private LocalDateTime dataFineLavorazione;
    private LocalDateTime dataRitiro;
    public LavorazioneDTO() {
    }
    public LavorazioneDTO(Integer id, String stato, String descrizione, LocalDateTime dataIngresso,
                         LocalDateTime dataInizioLavorazione, LocalDateTime dataFineLavorazione,
                         LocalDateTime dataRitiro) {
        this.id = id;
        this.stato = stato;
        this.descrizione = descrizione;
        this.dataIngresso = dataIngresso;
        this.dataInizioLavorazione = dataInizioLavorazione;
        this.dataFineLavorazione = dataFineLavorazione;
        this.dataRitiro = dataRitiro;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getStato() {
        return stato;
    }
    public void setStato(String stato) {
        this.stato = stato;
    }
    public String getDescrizione() {
        return descrizione;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public LocalDateTime getDataIngresso() {
        return dataIngresso;
    }
    public void setDataIngresso(LocalDateTime dataIngresso) {
        this.dataIngresso = dataIngresso;
    }
    public LocalDateTime getDataInizioLavorazione() {
        return dataInizioLavorazione;
    }
    public void setDataInizioLavorazione(LocalDateTime dataInizioLavorazione) {
        this.dataInizioLavorazione = dataInizioLavorazione;
    }
    public LocalDateTime getDataFineLavorazione() {
        return dataFineLavorazione;
    }
    public void setDataFineLavorazione(LocalDateTime dataFineLavorazione) {
        this.dataFineLavorazione = dataFineLavorazione;
    }
    public LocalDateTime getDataRitiro() {
        return dataRitiro;
    }
    public void setDataRitiro(LocalDateTime dataRitiro) {
        this.dataRitiro = dataRitiro;
    }
}
