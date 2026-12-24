package pa2_u3_p7_ech.application;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ech.domain.model.Persona;
import pa2_u3_p7_ech.domain.repository.PersonaRepository;

@ApplicationScoped
@Transactional
public class PersonaService {

    @Inject
    private PersonaRepository personaRepository;

    public void guardar(Persona persona) {
        this.personaRepository.create(persona);
    }

    public Optional<Persona> buscarPorId(Integer id) {
        return this.personaRepository.read(id);
    }

    public void actualizar(Persona persona) {
        this.personaRepository.update(persona);
    }

    public void eliminar(Integer id) {
        this.personaRepository.delete(id);
    }
}
