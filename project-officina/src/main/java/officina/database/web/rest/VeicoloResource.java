package officina.database.web.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Veicolo;
import officina.database.service.VeicoloService;
import officina.database.web.rest.mapper.LavorazioneMapper;
import officina.database.web.rest.mapper.VeicoloMapper;
import officina.database.web.rest.model.LavorazioneDTO;
import officina.database.web.rest.model.VeicoloDTO;
import officina.database.web.rest.model.VeicoloListResponse;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Comparator;
import java.util.Objects;

@Path("/api/veicoli")
@Produces(MediaType.APPLICATION_JSON)
public class VeicoloResource {
	private final VeicoloService veicoloService;
	private final VeicoloMapper veicoloMapper;
	private final LavorazioneMapper lavorazioneMapper;

	@Inject
	public VeicoloResource(VeicoloService veicoloService, VeicoloMapper veicoloMapper,
						   LavorazioneMapper lavorazioneMapper) {
		this.veicoloService = veicoloService;
		this.veicoloMapper = veicoloMapper;
		this.lavorazioneMapper = lavorazioneMapper;
	}

	@GET
	@Path("/presenti")
	public VeicoloListResponse getVeicoliPresenti() {
		return veicoloMapper.toListResponse(veicoloService.findVeicoliInOfficinaConLavorazioni());
	}

	@GET
	@Path("/{targa}/storico")
	public VeicoloListResponse getStoricoVeicolo(@PathParam("targa") String targa) {
		Veicolo veicolo = veicoloService.findVeicoloDaTarga(targa)
				.orElseThrow(() -> new NotFoundException("Veicolo non trovato"));
		List<Lavorazione> lavorazioni = veicoloService.findStoricoDaTarga(targa);
		if (lavorazioni.isEmpty()) {
			return new VeicoloListResponse(List.of(), 0);
		}

		VeicoloDTO veicoloDTO = veicoloMapper.toDTO(veicolo);
		List<LavorazioneDTO> lavorazioniDTO = lavorazioni.stream()
				.map(lavorazioneMapper::toDTO)
				.toList();
		LocalDateTime dataIngresso = lavorazioni.stream()
				.map(Lavorazione::getDataIngresso)
				.filter(Objects::nonNull)
				.max(Comparator.naturalOrder())
				.orElse(null);
		veicoloDTO.setLavorazioni(lavorazioniDTO);
		veicoloDTO.setDataIngresso(dataIngresso);
		return new VeicoloListResponse(List.of(veicoloDTO), 1);
	}

	@GET
	@Path("/presenti/{data}")
	public VeicoloListResponse getVeicoliPresentiInData(@PathParam("data") String data) {
		try {
			return veicoloMapper.toListResponse(
					veicoloService.findVeicoliDaDataConLavorazioni(LocalDate.parse(data)));
		} catch (DateTimeParseException exception) {
			throw new BadRequestException("Formato data non valido; usare yyyy-MM-dd", exception);
		}
	}
}


