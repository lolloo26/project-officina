package officina.database.service;

import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Veicolo;
import officina.database.persistence.repository.LavorazioneRepository;
import officina.database.persistence.repository.VeicoloRepository;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class VeicoloService {
	private final VeicoloRepository veicoloRepository;
	private final LavorazioneRepository lavorazioneRepository;

	public VeicoloService(VeicoloRepository veicoloRepository, LavorazioneRepository lavorazioneRepository) {
		this.veicoloRepository = veicoloRepository;
		this.lavorazioneRepository = lavorazioneRepository;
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