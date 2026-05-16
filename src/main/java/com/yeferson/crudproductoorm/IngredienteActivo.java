package com.yeferson.crudproductoorm;

import jakarta.persistence.*;

@Entity
@Table(name = "ingredientes_activos")
public class IngredienteActivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String beneficio;

    public IngredienteActivo() {
    }

    public IngredienteActivo(String nombre, String beneficio) {
        this.nombre = nombre;
        this.beneficio = beneficio;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getBeneficio() {
        return beneficio;
    }

    @Override
    public String toString() {
        return nombre;
    }
}