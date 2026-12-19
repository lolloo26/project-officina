package officina.database.web.rest.mapper;
import jakarta.enterprise.context.ApplicationScoped;
@ApplicationScoped
public class VeicoloMapper {
    private final ProprietarioMapper proprietarioMapper;
    private final LavorazioneMapper lavorazioneMapper;
    public VeicoloMapper(ProprietarioMapper proprietarioMapper, LavorazioneMapper lavorazioneMapper) {
        this.proprietarioMapper = proprietarioMapper;
        this.lavorazioneMapper = lavorazioneMapper;
    }
}
