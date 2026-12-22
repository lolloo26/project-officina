package officina.database.web.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Veicolo;
import officina.database.service.VeicoloService;
import officina.database.service.VeicoloExcelExporter;
import officina.database.web.rest.mapper.VeicoloMapper;
import officina.database.web.rest.model.VeicoloListResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import officina.database.web.rest.model.CambioStatoRequest;
import officina.database.web.rest.model.NuovoVeicoloRequest;
import officina.database.web.rest.model.VeicoloDTO;
import java.util.Locale;

@Path("/api/veicoli")
@Produces(MediaType.APPLICATION_JSON)
public class VeicoloResource {
	private static final String XLSX_MEDIA_TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

	private final VeicoloService veicoloService;
	private final VeicoloExcelExporter veicoloExcelExporter;
	private final VeicoloMapper veicoloMapper;

	@Inject
	public VeicoloResource(VeicoloService veicoloService, VeicoloExcelExporter veicoloExcelExporter,
						   VeicoloMapper veicoloMapper) {
		this.veicoloService = veicoloService;
		this.veicoloExcelExporter = veicoloExcelExporter;
		this.veicoloMapper = veicoloMapper;
	}

	@GET
	@Path("/presenti")
	public VeicoloListResponse getVeicoliPresenti() {
		return veicoloMapper.toListResponse(veicoloService.findVeicoliInOfficinaConLavorazioni());
	}

	@GET
	@Path("/{targa}/storico")
	public VeicoloListResponse getStoricoVeicolo(@PathParam("targa") String targa) {
		return storicoVeicolo(targa);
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
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	public Response registraVeicolo(@Valid NuovoVeicoloRequest request) {
		Lavorazione lavorazione = veicoloService.registraNuovoVeicolo(request);
		VeicoloDTO dto = veicoloMapper.toDTO(lavorazione.getVeicolo(), List.of(lavorazione));
		return Response.status(Response.Status.CREATED).entity(dto).build();
	}
	@PATCH
	@Path("/{targa}/stato")
	@Consumes(MediaType.APPLICATION_JSON)
	public VeicoloListResponse cambiaStato(@PathParam("targa") String targa,
										   @Valid CambioStatoRequest request) {
		String targaNormalizzata = targa.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
		veicoloService.cambiaStato(targaNormalizzata, request.getStato());
		return storicoVeicolo(targaNormalizzata);
	}

	@GET
	@Path("/export/presenti")
	@Produces(XLSX_MEDIA_TYPE)
	public Response esportaVeicoliPresenti() throws IOException {
		VeicoloListResponse response = veicoloMapper.toListResponse(
				veicoloService.findVeicoliInOfficinaConLavorazioni());
		return rispostaExcel(response, "veicoli-presenti.xlsx");
	}

	@GET
	@Path("/export/presenti/{data}")
	@Produces(XLSX_MEDIA_TYPE)
	public Response esportaVeicoliPresentiInData(@PathParam("data") String data) throws IOException {
		try {
			VeicoloListResponse response = veicoloMapper.toListResponse(
					veicoloService.findVeicoliDaDataConLavorazioni(LocalDate.parse(data)));
			return rispostaExcel(response, "veicoli-presenti-" + data + ".xlsx");
		} catch (DateTimeParseException exception) {
			throw new BadRequestException("Formato data non valido; usare yyyy-MM-dd", exception);
		}
	}

	@GET
	@Path("/export/{targa}/storico")
	@Produces(XLSX_MEDIA_TYPE)
	public Response esportaStoricoVeicolo(@PathParam("targa") String targa) throws IOException {
		return rispostaExcel(storicoVeicolo(targa), "storico-" + nomeFileSicuro(targa) + ".xlsx");
	}

	private VeicoloListResponse storicoVeicolo(String targa) {
		Veicolo veicolo = veicoloService.findVeicoloDaTarga(targa)
				.orElseThrow(() -> new NotFoundException("Veicolo non trovato"));
		List<Lavorazione> lavorazioni = veicoloService.findStoricoDaTarga(targa);
		return veicoloMapper.toListResponse(Map.of(veicolo, lavorazioni));
	}

	private Response rispostaExcel(VeicoloListResponse response, String nomeFile) throws IOException {
		byte[] contenuto = veicoloExcelExporter.esporta(response);
		return Response.ok(contenuto, XLSX_MEDIA_TYPE)
				.header("Content-Disposition", "attachment; filename=\"" + nomeFile + "\"")
				.build();
	}

	private String nomeFileSicuro(String valore) {
		return valore.replaceAll("[^A-Za-z0-9._-]", "_");
	}
}


