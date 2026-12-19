package officina.database.web.rest.mapper;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Proprietario;
import officina.database.web.rest.model.ProprietarioDTO;
@ApplicationScoped
public class ProprietarioMapper {
    public ProprietarioDTO toDTO(Proprietario proprietario) {
        if (proprietario == null) {
            return null;
        }
        return new ProprietarioDTO(
            proprietario.getId(),
            proprietario.getNome(),
            proprietario.getCognome(),
            proprietario.getTelefono(),
            proprietario.getEmail()
        );
    }
}
