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
@Table(name = "auditorias")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "seq_audi", sequenceName = "seq_audi", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "seq_audi")
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombre_metodo")
    private String nombreMetodo;
    @Column(name = "audi_argumentos")
    private String argumentos;
    @Column(name = "audi_fecha_hora_ejecucion")
    private LocalDateTime fechaHoraEjecucion;
    @Column(name = "tiempo_ejecucion_ms")
    private long tiempoEjecucionMS;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombreMetodo() {
        return nombreMetodo;
    }
    public void setNombreMetodo(String nombreMetodo) {
        this.nombreMetodo = nombreMetodo;
    }
  
    public LocalDateTime getFechaHoraEjecucion() {
        return fechaHoraEjecucion;
    }

    public void setFechaHoraEjecucion(LocalDateTime fechaHoraEjecucion) {
        this.fechaHoraEjecucion = fechaHoraEjecucion;
    }
       public String getArgumentos() {
        return argumentos;
    }
    public void setArgumentos(String argumentos) {
        this.argumentos = argumentos;
    }

    public long getTiempoEjecucionMS() {
        return tiempoEjecucionMS;
    }
    public void setTiempoEjecucionMS(long tiempoEjecucionMS) {
        this.tiempoEjecucionMS = tiempoEjecucionMS;
    }
    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", nombreMetodo=" + nombreMetodo + ", argumentos=" + argumentos
                + ", fechaHoraEjecucion=" + fechaHoraEjecucion + ", tiempoEjecucionMS=" + tiempoEjecucionMS + "]";
    }
    
}
