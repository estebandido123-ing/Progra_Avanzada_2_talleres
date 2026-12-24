package pa2_u3_p7_ech.application;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ech.domain.model.Pasaporte;
import pa2_u3_p7_ech.domain.repository.PasaporteRepository;

@ApplicationScoped
@Transactional
public class PasaporteService {

    @Inject
    private PasaporteRepository pasaporteRepository;

    public void guardar(Pasaporte pasaporte) {
        this.pasaporteRepository.create(pasaporte);
    }

    public Optional<Pasaporte> buscarPorId(Integer id) {
        return this.pasaporteRepository.read(id);
    }

    public void actualizar(Pasaporte pasaporte) {
        this.pasaporteRepository.update(pasaporte);
    }

    public void eliminar(Integer id) {
        this.pasaporteRepository.delete(id);
    }
}
