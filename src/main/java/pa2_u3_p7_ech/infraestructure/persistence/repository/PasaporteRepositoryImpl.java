package pa2_u3_p7_ech.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ech.domain.model.Pasaporte;
import pa2_u3_p7_ech.domain.repository.PasaporteRepository;

@ApplicationScoped
public class PasaporteRepositoryImpl implements PasaporteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pasaporte pasaporte) {
        this.entityManager.persist(pasaporte);
    }

    @Override
    public Optional<Pasaporte> read(Integer id) {
        Pasaporte pasaporte = this.entityManager.find(Pasaporte.class, id);
        return Optional.ofNullable(pasaporte);
    }

    @Override
    public void update(Pasaporte pasaporte) {
        this.entityManager.merge(pasaporte);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pasaporte> pasaporte = this.read(id);
        pasaporte.ifPresent(this.entityManager::remove);
    }
}
