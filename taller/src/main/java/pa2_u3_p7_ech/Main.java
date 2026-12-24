package pa2_u3_p7_ech;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u3_p7_ech.application.ClienteService;
import pa2_u3_p7_ech.application.PasaporteService;
import pa2_u3_p7_ech.application.PedidoService;
import pa2_u3_p7_ech.application.PersonaService;
import pa2_u3_p7_ech.domain.model.Cliente;
import pa2_u3_p7_ech.domain.model.Cliente;
import pa2_u3_p7_ech.domain.model.Pasaporte;
import pa2_u3_p7_ech.domain.model.Pedido;
import pa2_u3_p7_ech.domain.model.Persona;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PasaporteService pasaporteService;

    @Inject
    private PersonaService personaService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {

    Optional<Pasaporte> pass = this.pasaporteService.buscarPorId(1);

      System.out.println("----------------------------------");

      Cliente cliente = new Cliente();
        cliente.setCedula("1721670106");
        cliente.setNombre("Carlos");

        Pedido p1 = new Pedido();
        p1.setFecha(LocalDate.now());
        p1.setNumero("PED-001");

        Pedido p2 = new Pedido();
        p2.setFecha(LocalDate.now());
        p2.setNumero("PED-002");

        Pedido p3 = new Pedido();
        p3.setFecha(LocalDate.now());
        p3.setNumero("PED-003");

        cliente.setPedidos(List.of(p1, p2, p3));

        this.clienteService.guardar(cliente);

        Cliente guardado = this.clienteService.buscarPorId(cliente.getId());
        System.out.println("Cliente guardado: " + guardado);

        Pedido pedidoBuscado = this.pedidoService.buscarPorId(p1.getId());
        System.out.println("Pedido 1 guardado: " + pedidoBuscado);

        
        return 0;
    }
}
