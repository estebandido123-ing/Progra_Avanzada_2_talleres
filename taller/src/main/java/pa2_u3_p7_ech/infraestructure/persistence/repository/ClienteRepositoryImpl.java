package pa2_u3_p7_ech.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ech.domain.model.Cliente;
import pa2_u3_p7_ech.domain.repository.ClienteRepository;

@ApplicationScoped
@Transactional
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Cliente buscarPorId(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void crear(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public void actualizar(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void eliminar(Integer id) {
        Cliente cliente = buscarPorId(id);
        if (cliente != null) {
            this.entityManager.remove(cliente);
        }
    }

    @Override
    public void guardar(Cliente cliente) {
        if (cliente.getPedidos() != null) {
            cliente.getPedidos().forEach(p -> p.setCliente(cliente));
        }
        this.entityManager.persist(cliente);
    }
}
