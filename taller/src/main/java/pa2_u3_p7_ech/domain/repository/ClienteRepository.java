package pa2_u3_p7_ech.domain.repository;

import pa2_u3_p7_ech.domain.model.Cliente;

public interface ClienteRepository {
    Cliente buscarPorId(Integer id);
    void crear(Cliente cliente);
    void actualizar(Cliente cliente);
    void eliminar(Integer id);
    void guardar(Cliente cliente);
}
