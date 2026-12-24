package pa2_u3_p7_ech.domain.repository;

import java.util.Optional;

import pa2_u3_p7_ech.domain.model.Pasaporte;

public interface PasaporteRepository {

    public void create(Pasaporte pasaporte);

    public Optional<Pasaporte> read(Integer id);

    public void update(Pasaporte pasaporte);

    public void delete(Integer id);
}
