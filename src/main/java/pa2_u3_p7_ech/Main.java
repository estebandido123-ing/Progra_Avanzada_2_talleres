package pa2_u3_p7_ech;

import java.time.LocalDate;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import pa2_u3_p7_ech.application.PasaporteService;
import pa2_u3_p7_ech.application.PersonaService;
import pa2_u3_p7_ech.domain.model.Pasaporte;
import pa2_u3_p7_ech.domain.model.Persona;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
/* 
        Persona persona = new Persona();
        persona.setNombre("Juan Perez");
        persona.setCedula("1712345678");
        this.personaService.guardar(persona);

        
        Persona persona2 = new Persona();
        persona2.setNombre("Daniel Perez");
        persona2.setCedula("1712345678");
        this.personaService.guardar(persona2);
        


        Pasaporte pasaporte = new Pasaporte();
        pasaporte.setNumero("0001");
        pasaporte.setFechaEmision(LocalDate.now());
        pasaporte.setPersona(persona);
        this.pasaporteService.guardar(pasaporte);
*/

        Optional<Persona> persona = this.personaService.buscarPorId(1);
        Optional<Pasaporte> pasaporte = this.pasaporteService.buscarPorId(3);

        System.out.println("Persona: " + persona);
        System.out.println("Pasaporte: " + pasaporte);

        /*
        // 2. READ
        Optional<Pasaporte> pasaporteBuscado = this.pasaporteService.buscarPorId(pasaporte.getId());
        if (pasaporteBuscado.isPresent()) {
            Pasaporte p = pasaporteBuscado.get();
            System.out.println("Pasaporte encontrado: " + p.getNumero()
                    + " | Titular: " + p.getPersona().getNombre());
        }

        // 3. UPDATE
        persona.setNombre("Juan Carlos Perez");
        this.personaService.actualizar(persona);

        pasaporte.setNumero("PAS-0002");
        this.pasaporteService.actualizar(pasaporte);

        // 4. DELETE: Primero el hijo (Pasaporte), luego el padre (Persona)
        this.pasaporteService.eliminar(pasaporte.getId());
        this.personaService.eliminar(persona.getId());

        */
        return 0;
    }
}
