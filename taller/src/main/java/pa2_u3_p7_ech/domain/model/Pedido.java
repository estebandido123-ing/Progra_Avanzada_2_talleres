package pa2_u3_p7_ech.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "pedidos")
@Entity

public class Pedido {

    @Id
    @Column(name = "pedi_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "pedi_fecha")
    private LocalDate fecha;
    @Column(name = "pedi_numero")
    private String numero;

    //pertenece a un cliente
    @ManyToOne
    @JoinColumn(name = "pedo_id_cliente")
    private Cliente cliente;

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", fecha=" + fecha + ", numero=" + numero + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    //uno a muchos: Cliente (uno) <-> Pedidos (muchos) (OneToMany)
    //muchos a uno: Pedidos (muchos) <-> Cliente (uno) (ManyToOne)

}
