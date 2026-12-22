package pa2_u3_p7_ech.domain.repository;

import java.util.Optional;

import pa2_u3_p7_ech.domain.model.Persona;

public interface PersonaRepository {

    public void create(Persona persona);

    public Optional<Persona> read(Integer id);

    public void update(Persona persona);

    public void delete(Integer id);
}
