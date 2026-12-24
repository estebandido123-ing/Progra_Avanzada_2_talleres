package pa2_u3_p7_ech.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pa2_u3_p7_ech.domain.model.Pedido;
import pa2_u3_p7_ech.domain.repository.PedidoRepository;


@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public Pedido buscarPorId(Integer id) {
        return this.pedidoRepository.buscarPorId(id);
    }

    public void crear(Pedido pedido) {
        this.pedidoRepository.crear(pedido);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.actualizar(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.eliminar(id);
    }

    public void guardar(Pedido pedido) {
        this.pedidoRepository.guardar(pedido);
    }
}
