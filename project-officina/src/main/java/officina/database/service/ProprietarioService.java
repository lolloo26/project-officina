package officina.database.service;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.repository.ProprietarioRepository;
@ApplicationScoped
public class ProprietarioService {
    private final ProprietarioRepository proprietarioRepository;
    public ProprietarioService(ProprietarioRepository proprietarioRepository) {
        this.proprietarioRepository = proprietarioRepository;
    }
}
