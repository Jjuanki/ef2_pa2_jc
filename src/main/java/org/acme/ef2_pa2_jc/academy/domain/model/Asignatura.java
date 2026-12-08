package org.acme.ef2_pa2_jc.academy.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignaturas")
public class Asignatura {

    @Id
    @SequenceGenerator(name = "seq_asig", sequenceName = "seq_asig", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_asig")
    @Column(name = "asig_id")
    private Integer id;
    @Column(name = "asig_codigo")
    private String codigo;
    @Column(name = "asig_nombre")
    private String nombre;
    @Column(name = "asig_nivel")
    private String nivel;
    @Column(name = "asig_numero_creditos")
    private Integer numeroCreditos;
    @Column(name = "asig_fecha_creacion")
    private LocalDateTime fechaCreacion;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNivel() {
        return nivel;
    }
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
    public Integer getNumeroCreditos() {
        return numeroCreditos;
    }
    public void setNumeroCreditos(Integer numeroCreditos) {
        this.numeroCreditos = numeroCreditos;
    }
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    @Override
    public String toString() {
        return "Asignatura [id=" + id + ", codigo=" + codigo + ", nombre=" + nombre + ", nivel=" + nivel
                + ", numeroCreditos=" + numeroCreditos + ", fechaCreacion=" + fechaCreacion + "]";
    }
    
}
