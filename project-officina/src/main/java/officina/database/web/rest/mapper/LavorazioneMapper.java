package officina.database.web.rest.mapper;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.web.rest.model.LavorazioneDTO;
@ApplicationScoped
public class LavorazioneMapper {
    public LavorazioneDTO toDTO(Lavorazione lavorazione) {
        if (lavorazione == null) {
            return null;
        }
        return new LavorazioneDTO(
            lavorazione.getId(),
            lavorazione.getStato() == null ? null : lavorazione.getStato().name(),
            lavorazione.getDescrizione(),
            lavorazione.getDataIngresso(),
            lavorazione.getDataInizioLavorazione(),
            lavorazione.getDataFineLavorazione(),
            lavorazione.getDataRitiro()
        );
    }
}
