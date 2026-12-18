package officina.database.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "veicolo")
public class Veicolo {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "targa", unique = true, nullable = false, columnDefinition = "text")
	private String targa;

	@Column(name = "marca", columnDefinition = "text")
	private String marca;

	@Column(name = "modello", columnDefinition = "text")
	private String modello;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_proprietario", nullable = false)
	private Proprietario proprietario;

	public Veicolo() {
	}

	public Veicolo(Integer id, String targa, String marca, String modello, Proprietario proprietario) {
		this.id = id;
		this.targa = targa;
		this.marca = marca;
		this.modello = modello;
		this.proprietario = proprietario;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTarga() {
		return targa;
	}

	public void setTarga(String targa) {
		this.targa = targa;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModello() {
		return modello;
	}

	public void setModello(String modello) {
		this.modello = modello;
	}

	public Proprietario getProprietario() {
		return proprietario;
	}

	public void setProprietario(Proprietario proprietario) {
		this.proprietario = proprietario;
	}
}
