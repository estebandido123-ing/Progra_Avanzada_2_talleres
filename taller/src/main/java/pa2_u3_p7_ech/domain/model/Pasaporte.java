package pa2_u3_p7_ech.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "pasaportes")
public class Pasaporte {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
 
    @Column(name = "pasa_id")
    private Integer id;
    @Column(name = "pasa_numero")
    private String numero;
    @Column(name = "pasa_fecha_emision")
    private LocalDate fechaEmision;
 
    //relacion
    //este pasapprte tiene una persona
 
    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}) //indico que es una relacion uno a uno y que se haga un merge de la entidad padre
    @JoinColumn(name = "pasa_id_persona")//indico la columna con la cual va tener la relacion
    private Persona persona;
 
 
    //getters and setter
 
    @Override
    public String toString() {
        return "Pasaporte [id=" + id + ", numero=" + numero + ", fechaEmision=" + fechaEmision + ", persona=" + persona
                + "]";
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public LocalDate getFechaEmision() {
        return fechaEmision;
    }
    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
 
 
 
}
