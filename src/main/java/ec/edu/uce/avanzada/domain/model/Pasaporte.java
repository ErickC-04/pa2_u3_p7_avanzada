package ec.edu.uce.avanzada.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
    @Column(name = "pasa_fechaEmision")
    private LocalDate fechaEmision;

    // declarar una persona porq ese pasaporte tiene una persona
    @OneToOne(cascade ={ CascadeType.MERGE , CascadeType.PERSIST } , fetch = FetchType.EAGER) // CADA VEZ Q PERSISTA UN PASAPORTE EN CASCADA SE VA APERSISTIR LA PERSONA 
    //EAGER POR DEFECTO 
    //LAZY CARGA PERSOSA SI NO SE USA LOS DATOS DE PERSONA 
    // MERGE ACTUALIZAR
    // REMOVE ELIMINAR ENVES DE PERSIST
    //para guardar y para actualizar y guardar
    @JoinColumn(name = "pasa_id_persona")

    private Persona persona;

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

    @Override
    public String toString() {
        return "Pasaporte [id=" + id + ", numero=" + numero + ", fechaEmision=" + fechaEmision + "]";
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

}
