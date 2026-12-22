package officina.database.web.rest.model;

import jakarta.validation.constraints.NotBlank;

public class CambioStatoRequest {
    @NotBlank
    private String stato;

    public CambioStatoRequest() {
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }
}

