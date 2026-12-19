package officina.database.service;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.repository.LavorazioneRepository;
@ApplicationScoped
public class LavorazioneService {
    private final LavorazioneRepository lavorazioneRepository;
    public LavorazioneService(LavorazioneRepository lavorazioneRepository) {
        this.lavorazioneRepository = lavorazioneRepository;
    }
}
