package officina.database.persistence.repository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import officina.database.persistence.entity.Proprietario;

@ApplicationScoped
public class ProprietarioRepository implements PanacheRepositoryBase<Proprietario, Integer> { }

