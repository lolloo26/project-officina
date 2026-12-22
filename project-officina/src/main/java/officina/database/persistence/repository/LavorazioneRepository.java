package officina.database.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.StatoLavorazione;
import java.util.List;

@ApplicationScoped
public class LavorazioneRepository implements PanacheRepositoryBase<Lavorazione, Integer> {

    public List<Lavorazione> findByVeicoloId(Integer veicoloId) {
        if (veicoloId == null) {
            return List.of();
        }
        return list("veicolo.id = ?1 order by dataIngresso desc", veicoloId);
    }

    public boolean existsOpenByVeicoloId(Integer veicoloId) {
        return count("veicolo.id = ?1 and dataRitiro is null and stato <> ?2",
                veicoloId, StatoLavorazione.ritirato) > 0;
    }

}