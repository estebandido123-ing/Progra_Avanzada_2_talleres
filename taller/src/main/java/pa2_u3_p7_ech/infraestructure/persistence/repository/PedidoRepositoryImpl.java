package pa2_u3_p7_ech.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ech.domain.model.Pedido;
import pa2_u3_p7_ech.domain.repository.PedidoRepository;

@ApplicationScoped
@Transactional
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public Pedido buscarPorId(Integer id) {
        return this.entityManager.find(Pedido.class, id);
    }

    @Override
    public void crear(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public void actualizar(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void eliminar(Integer id) {
        Pedido pedido = buscarPorId(id);
        if (pedido != null) {
            this.entityManager.remove(pedido);
        }
    }

    @Override
    public void guardar(Pedido pedido) {
        this.entityManager.persist(pedido);
    }
}
