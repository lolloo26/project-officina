package officina.database.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "proprietario")
public class Proprietario {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "nome", nullable = false, columnDefinition = "text")
	private String nome;

	@Column(name = "cognome", nullable = false, columnDefinition = "text")
	private String cognome;

	@Column(name = "telefono", columnDefinition = "text")
	private String telefono;

	@Column(name = "email", columnDefinition = "text")
	private String email;

	public Proprietario() {
	}

	public Proprietario(Integer id, String nome, String cognome, String telefono, String email) {
		this.id = id;
		this.nome = nome;
		this.cognome = cognome;
		this.telefono = telefono;
		this.email = email;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
