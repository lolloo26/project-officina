package officina.database.web.rest.model;
import java.time.LocalDateTime;
import java.util.List;
public class VeicoloDTO {
    private Integer id;
    private String targa;
    private String marca;
    private String modello;
    private LocalDateTime dataIngresso;
    private ProprietarioDTO proprietario;
    private List<LavorazioneDTO> lavorazioni;
    public VeicoloDTO() {
    }
    public VeicoloDTO(Integer id, String targa, String marca, String modello,
                      LocalDateTime dataIngresso, ProprietarioDTO proprietario,
                      List<LavorazioneDTO> lavorazioni) {
        this.id = id;
        this.targa = targa;
        this.marca = marca;
        this.modello = modello;
        this.dataIngresso = dataIngresso;
        this.proprietario = proprietario;
        this.lavorazioni = lavorazioni;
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
    public LocalDateTime getDataIngresso() {
        return dataIngresso;
    }
    public void setDataIngresso(LocalDateTime dataIngresso) {
        this.dataIngresso = dataIngresso;
    }
    public ProprietarioDTO getProprietario() {
        return proprietario;
    }
    public void setProprietario(ProprietarioDTO proprietario) {
        this.proprietario = proprietario;
    }
    public List<LavorazioneDTO> getLavorazioni() {
        return lavorazioni;
    }
    public void setLavorazioni(List<LavorazioneDTO> lavorazioni) {
        this.lavorazioni = lavorazioni;
    }
}
