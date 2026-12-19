package officina.database.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "lavorazione")
public class Lavorazione {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_veicolo", nullable = false)
	private Veicolo veicolo;

	@Enumerated(EnumType.STRING)
	@JdbcTypeCode(SqlTypes.NAMED_ENUM)
	@Column(name = "stato", nullable = false)
	private StatoLavorazione stato;

	@Column(name = "descrizione", columnDefinition = "text")
	private String descrizione;

	@Column(name = "data_ingresso", nullable = false)
	private LocalDateTime dataIngresso;

	@Column(name = "data_inizio_lavorazione")
	private LocalDateTime dataInizioLavorazione;

	@Column(name = "data_fine_lavorazione")
	private LocalDateTime dataFineLavorazione;

	@Column(name = "data_ritiro")
	private LocalDateTime dataRitiro;

	public Lavorazione() {
	}

	public Lavorazione(Integer id, Veicolo veicolo, StatoLavorazione stato, String descrizione,
					   LocalDateTime dataIngresso, LocalDateTime dataInizioLavorazione,
					   LocalDateTime dataFineLavorazione, LocalDateTime dataRitiro) {
		this.id = id;
		this.veicolo = veicolo;
		this.stato = stato;
		this.descrizione = descrizione;
		this.dataIngresso = dataIngresso;
		this.dataInizioLavorazione = dataInizioLavorazione;
		this.dataFineLavorazione = dataFineLavorazione;
		this.dataRitiro = dataRitiro;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Veicolo getVeicolo() {
		return veicolo;
	}

	public void setVeicolo(Veicolo veicolo) {
		this.veicolo = veicolo;
	}

	public StatoLavorazione getStato() {
		return stato;
	}

	public void setStato(StatoLavorazione stato) {
		this.stato = stato;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public LocalDateTime getDataIngresso() {
		return dataIngresso;
	}

	public void setDataIngresso(LocalDateTime dataIngresso) {
		this.dataIngresso = dataIngresso;
	}

	public LocalDateTime getDataInizioLavorazione() {
		return dataInizioLavorazione;
	}

	public void setDataInizioLavorazione(LocalDateTime dataInizioLavorazione) {
		this.dataInizioLavorazione = dataInizioLavorazione;
	}

	public LocalDateTime getDataFineLavorazione() {
		return dataFineLavorazione;
	}

	public void setDataFineLavorazione(LocalDateTime dataFineLavorazione) {
		this.dataFineLavorazione = dataFineLavorazione;
	}

	public LocalDateTime getDataRitiro() {
		return dataRitiro;
	}

	public void setDataRitiro(LocalDateTime dataRitiro) {
		this.dataRitiro = dataRitiro;
	}
}
