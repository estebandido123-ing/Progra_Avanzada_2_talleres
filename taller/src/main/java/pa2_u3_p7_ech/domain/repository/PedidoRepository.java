package pa2_u3_p7_ech.domain.repository;

import pa2_u3_p7_ech.domain.model.Pedido;

public interface PedidoRepository {
   Pedido buscarPorId(Integer id);
    void crear(Pedido pedido);
    void actualizar(Pedido pedido);
    void eliminar(Integer id);
    void guardar(Pedido pedido);
}
