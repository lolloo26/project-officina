package officina.database.web.rest.model;
import java.util.List;
public class VeicoloListResponse {
    private List<VeicoloDTO> veicoli;
    private int totale;
    public VeicoloListResponse() {
    }
    public VeicoloListResponse(List<VeicoloDTO> veicoli, int totale) {
        this.veicoli = veicoli;
        this.totale = totale;
    }
    public List<VeicoloDTO> getVeicoli() {
        return veicoli;
    }
    public void setVeicoli(List<VeicoloDTO> veicoli) {
        this.veicoli = veicoli;
    }
    public int getTotale() {
        return totale;
    }
    public void setTotale(int totale) {
        this.totale = totale;
    }
}
