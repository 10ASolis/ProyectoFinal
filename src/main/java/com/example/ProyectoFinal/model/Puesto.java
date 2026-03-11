package com.example.ProyectoFinal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "puestos")
public class Puesto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String puesto;

    @Column(length = 255)
    private String descripcion;

    public Puesto() {}

    public Puesto(String puesto, String descripcion) {
        this.puesto = puesto;
        this.descripcion = descripcion;
    }

    // getters y setters

    public Long getId() {
        return id;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}