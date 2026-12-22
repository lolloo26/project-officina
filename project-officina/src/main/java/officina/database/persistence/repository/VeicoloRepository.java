package officina.database.persistence.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Lavorazione;
import officina.database.persistence.entity.StatoLavorazione;
import officina.database.persistence.entity.Veicolo;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class VeicoloRepository implements PanacheRepositoryBase<Veicolo, Integer> {
	public List<Veicolo> findVeicoliInOfficina() {
		return find("select distinct v from Veicolo v join fetch v.proprietario " +
				"join Lavorazione l on l.veicolo = v " +
				"where l.dataRitiro is null and l.stato <> ?1", StatoLavorazione.ritirato).list();
	}

	public List<Lavorazione> findStoricoDaTarga(String targa) {
		return getEntityManager()
				.createQuery("select l from Lavorazione l join fetch l.veicolo v " +
						"join fetch v.proprietario where v.targa = :targa " +
						"order by l.dataIngresso desc", Lavorazione.class)
				.setParameter("targa", targa)
				.getResultList();
	}

	public Optional<Veicolo> findVeicoloDaTarga(String targa) {
		return find("select v from Veicolo v join fetch v.proprietario where v.targa = ?1", targa)
				.firstResultOptional();
	}

	public List<Veicolo> findByTargaNormalizzata(String targa) {
		return list("select distinct v from Veicolo v join fetch v.proprietario where upper(v.targa) = ?1", targa);
	}

	public List<Veicolo> findVeicoliDaData(LocalDate x) {
		LocalDateTime giornoInizio = x.atStartOfDay();
		LocalDateTime giornoSuccessivo = x.plusDays(1).atStartOfDay();

		return getEntityManager()
				.createQuery("select l from Lavorazione l " +
						"join fetch l.veicolo v " +
						"join fetch v.proprietario " +
						"where l.dataIngresso < :giornoSuccessivo " +
						"and (l.dataRitiro is null or l.dataRitiro >= :giornoInizio)", Lavorazione.class)
				.setParameter("giornoInizio", giornoInizio)
				.setParameter("giornoSuccessivo", giornoSuccessivo)
				.getResultList()
				.stream()
				.map(Lavorazione::getVeicolo)
				.distinct()
				.collect(Collectors.toList());
	}
}

