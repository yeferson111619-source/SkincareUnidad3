package com.yeferson.crudproductoorm;

import jakarta.persistence.*;

@Entity
@Table(name = "rutinas_cuidado")
public class RutinaCuidado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String horario;

    public RutinaCuidado() {
    }

    public RutinaCuidado(String nombre, String horario) {
        this.nombre = nombre;
        this.horario = horario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    @Override
    public String toString() {
        return nombre;
    }
}