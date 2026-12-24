package ec.edu.uce.avanzada.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pedi_id")
    private Integer id;
    @Column(name = "pedi_fecha")
    private LocalDate fecha;
    @Column(name = "pedi_numero")
    private String numero;

    // pertenece a un unico cliente
    @ManyToOne
    @JoinColumn(name = "pedi_id_cliente")
    private Cliente cliente;
    // uno a muchos cliente (uno ) => Pedidos ( muchos )(OneToMany)
    // muchso a uno : Pedidos ( muchos ) = > Cliente ( uno ) (ManyToOne)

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

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", fecha=" + fecha + ", numero=" + numero + "]";
    }

}
