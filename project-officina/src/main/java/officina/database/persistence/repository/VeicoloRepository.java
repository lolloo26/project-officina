package officina.database.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.Veicolo;
import java.util.List;

@ApplicationScoped
public class VeicoloRepository implements PanacheRepositoryBase<Veicolo, Integer> {
	public List<Veicolo> findAllVehicles() {
		return find("select distinct v from Veicolo v join fetch v.proprietario " +
				"join Lavorazione l on l.veicolo = v " +
				"where l.dataRitiro is null and l.stato <> 'ritirato'").list();
	}

	public List<Lavorazione> findVehicleHistoryByPlate(String targa) {
		return getEntityManager()
				.createQuery("select l from Lavorazione l where l.veicolo.targa = :targa " +
						"order by l.dataIngresso desc", Lavorazione.class)
				.setParameter("targa", targa)
				.getResultList();
	}
}

