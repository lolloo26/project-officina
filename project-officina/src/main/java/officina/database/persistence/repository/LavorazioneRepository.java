package officina.database.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import java.util.List;

@ApplicationScoped
public class LavorazioneRepository implements PanacheRepositoryBase<Lavorazione, Integer> {

    public List<Lavorazione> findByVeicoloId(Integer veicoloId) {
        if (veicoloId == null) {
            return List.of();
        }
        return list("veicolo.id = ?1 order by dataIngresso desc", veicoloId);
    }
}