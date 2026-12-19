package officina.database.web.rest.mapper;

import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Veicolo;
import officina.database.web.rest.model.LavorazioneDTO;
import officina.database.web.rest.model.VeicoloDTO;
import officina.database.web.rest.model.VeicoloListResponse;

import java.time.LocalDateTime;
import java.util.*;

@ApplicationScoped
public class VeicoloMapper {

    private final ProprietarioMapper proprietarioMapper;
    private final LavorazioneMapper lavorazioneMapper;

    public VeicoloMapper(ProprietarioMapper proprietarioMapper, LavorazioneMapper lavorazioneMapper) {
        this.proprietarioMapper = proprietarioMapper;
        this.lavorazioneMapper = lavorazioneMapper;
    }

    public VeicoloDTO toDTO(Veicolo veicolo) {
        return toDTO(veicolo, Collections.emptyList());
    }

    public VeicoloDTO toDTO(Veicolo veicolo, List<Lavorazione> lavorazioniEntity) {
        if (veicolo == null) {
            return null;
        }

        List<Lavorazione> sorgente = lavorazioniEntity == null
                ? Collections.emptyList()
                : lavorazioniEntity;

        List<LavorazioneDTO> lavorazioni = sorgente.stream()
                .map(lavorazioneMapper::toDTO)
                .toList();

        LocalDateTime dataIngresso = sorgente.stream()
                .map(Lavorazione::getDataIngresso)
                .filter(Objects::nonNull)
                .max(Comparator.naturalOrder())
                .orElse(null);

        return new VeicoloDTO(
                veicolo.getId(),
                veicolo.getTarga(),
                veicolo.getMarca(),
                veicolo.getModello(),
                dataIngresso,
                proprietarioMapper.toDTO(veicolo.getProprietario()),
                lavorazioni
        );
    }

    public VeicoloListResponse toListResponse(Map<Veicolo, List<Lavorazione>> veicoliConLavorazioni) {
        List<VeicoloDTO> veicoliDTO = veicoliConLavorazioni.entrySet().stream()
                .map(entry -> toDTO(entry.getKey(), entry.getValue()))
                .toList();
        return new VeicoloListResponse(veicoliDTO, veicoliDTO.size());
    }
}