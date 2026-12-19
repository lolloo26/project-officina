package officina.database.service;

import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Veicolo;
import officina.database.persistence.repository.VeicoloRepository;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class VeicoloService {
	private final VeicoloRepository veicoloRepository;

	public VeicoloService(VeicoloRepository veicoloRepository) {
		this.veicoloRepository = veicoloRepository;
	}

	public List<Veicolo> findVeicoliInOfficina() {
		return veicoloRepository.findVeicoliInOfficina();
	}

	public List<Lavorazione> findStoricoDaTarga(String targa) {
		if (targa == null || targa.isEmpty()) {
			throw new IllegalArgumentException("La targa non può essere null o vuota");
		}
		return veicoloRepository.findStoricoDaTarga(targa);
	}

	public List<Veicolo> findVeicoliDaData(LocalDate data) {
		if (data == null) {
			throw new IllegalArgumentException("La data non può essere null");
		}
		return veicoloRepository.findVeicoliDaData(data);
	}
}
