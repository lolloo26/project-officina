package officina.database.persistence.repository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;

@ApplicationScoped
public class LavorazioneRepository implements PanacheRepositoryBase<Lavorazione, Integer> { }

