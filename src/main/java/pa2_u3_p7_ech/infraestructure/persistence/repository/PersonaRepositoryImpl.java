package pa2_u3_p7_ech.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import pa2_u3_p7_ech.domain.model.Persona;
import pa2_u3_p7_ech.domain.repository.PersonaRepository;

@ApplicationScoped
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Persona persona) {
        this.entityManager.persist(persona);
    }

    @Override
    public Optional<Persona> read(Integer id) {
        Persona persona = this.entityManager.find(Persona.class, id);
        return Optional.ofNullable(persona);
    }

    @Override
    public void update(Persona persona) {
        this.entityManager.merge(persona);
    }

    @Override
    public void delete(Integer id) {
        Optional<Persona> persona = this.read(id);
        persona.ifPresent(this.entityManager::remove);
    }
}
