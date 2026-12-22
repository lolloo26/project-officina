package officina.database.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Proprietario;
import officina.database.persistence.entity.StatoLavorazione;
import officina.database.persistence.entity.Veicolo;
import officina.database.persistence.repository.LavorazioneRepository;
import officina.database.persistence.repository.ProprietarioRepository;
import officina.database.persistence.repository.VeicoloRepository;
import officina.database.web.rest.model.NuovoVeicoloRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import jakarta.ws.rs.NotFoundException;
import java.util.Comparator;

@ApplicationScoped
public class VeicoloService {
	private final VeicoloRepository veicoloRepository;
	private final LavorazioneRepository lavorazioneRepository;
	private final ProprietarioRepository proprietarioRepository;

	public VeicoloService(VeicoloRepository veicoloRepository, LavorazioneRepository lavorazioneRepository,
						  ProprietarioRepository proprietarioRepository) {
		this.veicoloRepository = veicoloRepository;
		this.lavorazioneRepository = lavorazioneRepository;
		this.proprietarioRepository = proprietarioRepository;
	}

	public List<Veicolo> findVeicoliInOfficina() {
		return veicoloRepository.findVeicoliInOfficina();
	}

	public Map<Veicolo, List<Lavorazione>> findVeicoliInOfficinaConLavorazioni() {
		return mappaLavorazioni(veicoloRepository.findVeicoliInOfficina());
	}

	public List<Lavorazione> findStoricoDaTarga(String targa) {
		if (targa == null || targa.isEmpty()) {
			throw new IllegalArgumentException("La targa non può essere null o vuota");
		}
		return veicoloRepository.findStoricoDaTarga(targa);
	}

	public Optional<Veicolo> findVeicoloDaTarga(String targa) {
		if (targa == null || targa.isEmpty()) {
			throw new IllegalArgumentException("La targa non può essere null o vuota");
		}
		return veicoloRepository.findVeicoloDaTarga(targa);
	}

	public List<Veicolo> findVeicoliDaData(LocalDate data) {
		if (data == null) {
			throw new IllegalArgumentException("La data non può essere null");
		}
		return veicoloRepository.findVeicoliDaData(data);
	}

	public Map<Veicolo, List<Lavorazione>> findVeicoliDaDataConLavorazioni(LocalDate data) {
		if (data == null) {
			throw new IllegalArgumentException("La data non può essere null");
		}
		return mappaLavorazioni(veicoloRepository.findVeicoliDaData(data));
	}

	@Transactional
	public Lavorazione registraNuovoVeicolo(NuovoVeicoloRequest request) {
		if (request == null) {
			throw new BadRequestException("Il corpo della richiesta è obbligatorio");
		}

		String targa = request.getTarga() == null
				? ""
				: request.getTarga().replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
		String nome = request.getNomeProprietario() == null ? "" : request.getNomeProprietario().trim();
		String cognome = request.getCognomeProprietario() == null ? "" : request.getCognomeProprietario().trim();
		if (!targa.matches("[A-Z0-9-]{2,15}") || nome.isEmpty() || cognome.isEmpty()) {
			throw new BadRequestException("Targa, nome e cognome del proprietario sono obbligatori e validi");
		}

		List<Veicolo> corrispondenze = veicoloRepository.findByTargaNormalizzata(targa);
		if (corrispondenze.size() > 1) {
			throw new WebApplicationException("La targa corrisponde a più veicoli", Response.Status.CONFLICT);
		}

		Veicolo veicolo;
		if (corrispondenze.isEmpty()) {
			Proprietario proprietario = new Proprietario(null, nome, cognome,
					testoOpzionale(request.getTelefonoProprietario()),
					testoOpzionale(request.getEmailProprietario()));
			proprietarioRepository.persistAndFlush(proprietario);
			veicolo = new Veicolo(null, targa, testoOpzionale(request.getMarca()),
					testoOpzionale(request.getModello()), proprietario);
			veicoloRepository.persistAndFlush(veicolo);
		} else {
			veicolo = corrispondenze.get(0);
			boolean lavorazioneNonRitirata = lavorazioneRepository.findByVeicoloId(veicolo.getId()).stream()
					.anyMatch(lavorazione -> lavorazione.getDataRitiro() == null);
			if (lavorazioneNonRitirata) {
				throw new WebApplicationException("Il veicolo ha già una lavorazione non ritirata",
						Response.Status.CONFLICT);
			}
		}

		Lavorazione lavorazione = new Lavorazione(null, veicolo, StatoLavorazione.arrivato,
				null, LocalDateTime.now(), null, null, null);
		lavorazioneRepository.persistAndFlush(lavorazione);
		return lavorazione;
	}
	@Transactional
	public Lavorazione cambiaStato(String targa, String nuovoStato) {
		if (targa == null || targa.isBlank()) {
			throw new BadRequestException("La targa è obbligatoria");
		}
		if (nuovoStato == null || nuovoStato.isBlank()) {
			throw new BadRequestException("Lo stato è obbligatorio");
		}

		StatoLavorazione nuovo;
		try {
			nuovo = StatoLavorazione.valueOf(nuovoStato.trim().toLowerCase(Locale.ROOT));
		} catch (IllegalArgumentException e) {
			throw new BadRequestException("Stato non valido: " + nuovoStato);
		}

		String targaNormalizzata = targa.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
		List<Veicolo> veicoli = veicoloRepository.findByTargaNormalizzata(targaNormalizzata);
		if (veicoli.isEmpty()) {
			throw new NotFoundException("Nessun veicolo con targa " + targaNormalizzata);
		}

		Lavorazione corrente = lavorazioneRepository.findByVeicoloId(veicoli.get(0).getId()).stream()
				.filter(l -> l.getDataRitiro() == null)
				.max(Comparator.comparing(Lavorazione::getDataIngresso))
				.orElseThrow(() -> new NotFoundException("Il veicolo non è presente in officina"));

		StatoLavorazione attuale = corrente.getStato();
		if (nuovo.ordinal() != attuale.ordinal() + 1) {
			throw new WebApplicationException(
					"Transizione non consentita: da " + attuale + " a " + nuovo,
					Response.Status.CONFLICT);
		}

		LocalDateTime ora = LocalDateTime.now();
		switch (nuovo) {
			case in_lavorazione -> corrente.setDataInizioLavorazione(ora);
			case pronto -> corrente.setDataFineLavorazione(ora);
			case ritirato -> corrente.setDataRitiro(ora);
			default -> { }
		}
		corrente.setStato(nuovo);
		return corrente;
	}

	private String testoOpzionale(String valore) {
		if (valore == null) {
			return null;
		}
		String normalizzato = valore.trim();
		return normalizzato.isEmpty() ? null : normalizzato;
	}

	private Map<Veicolo, List<Lavorazione>> mappaLavorazioni(List<Veicolo> veicoli) {
		Map<Veicolo, List<Lavorazione>> risultato = new LinkedHashMap<>();
		for (Veicolo veicolo : veicoli) {
			List<Lavorazione> lavorazioni = veicolo.getId() == null
					? Collections.emptyList()
					: lavorazioneRepository.findByVeicoloId(veicolo.getId());
			risultato.put(veicolo, lavorazioni);
		}
		return risultato;
	}
}