package officina.database.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Veicolo;
import java.util.List;

@ApplicationScoped
public class VeicoloRepository implements PanacheRepositoryBase<Veicolo, Integer> {
	public List<Veicolo> findAllVehicles() {
		return find("select distinct v from Veicolo v join fetch v.proprietario " +
				"join Lavorazione l on l.veicolo = v " +
				"where l.dataRitiro is null and l.stato <> 'ritirato'").list();
	}
}

