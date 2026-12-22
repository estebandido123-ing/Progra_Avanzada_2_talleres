package pa2_u3_p7_ech.domain.model;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "persona")
public class Persona {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    @Column(name = "pers_id")
    private Integer id;
    @Column(name = "pers_nombre")
    private String nombre;
    @Column(name = "pers_cedula")
    private String cedula;
 
    //no programo ningun vinculo al ser una entidad padre
 
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCedula() {
        return cedula;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    
    @Override
    public String toString() {
        return "Persona [id=" + id + ", nombre=" + nombre + ", cedula=" + cedula + "]";
    }
 
 
}