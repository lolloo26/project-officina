package officina.database.web.rest.mapper;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Veicolo;
import officina.database.web.rest.model.LavorazioneDTO;
import officina.database.web.rest.model.VeicoloDTO;
import java.util.Collections;
import java.util.List;
@ApplicationScoped
public class VeicoloMapper {
    private final ProprietarioMapper proprietarioMapper;
    private final LavorazioneMapper lavorazioneMapper;
    public VeicoloMapper(ProprietarioMapper proprietarioMapper, LavorazioneMapper lavorazioneMapper) {
        this.proprietarioMapper = proprietarioMapper;
        this.lavorazioneMapper = lavorazioneMapper;
    }
    public VeicoloDTO toDTO(Veicolo veicolo) {
        if (veicolo == null) {
            return null;
        }
        List<LavorazioneDTO> lavorazioni = Collections.emptyList();
        return new VeicoloDTO(
            veicolo.getId(),
            veicolo.getTarga(),
            veicolo.getMarca(),
            veicolo.getModello(),
            null,
            proprietarioMapper.toDTO(veicolo.getProprietario()),
            lavorazioni
        );
    }
}
