package pa2_u3_p7_ech.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ech.domain.model.Cliente;
import pa2_u3_p7_ech.domain.repository.ClienteRepository;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public Cliente buscarPorId(Integer id) {
        return this.clienteRepository.buscarPorId(id);
    }

    public void crear(Cliente cliente) {
        this.clienteRepository.crear(cliente);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.actualizar(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.eliminar(id);
    }

    public void guardar(Cliente cliente) {
        this.clienteRepository.guardar(cliente);
    }
}
