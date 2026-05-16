package com.yeferson.crudproductoorm;

import jakarta.persistence.*;

@Entity
@Table(name = "productos_skincare")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;

    @ManyToOne
    @JoinColumn(name = "tipo_piel_id")
    private TipoPiel tipoPiel;

    @ManyToOne
    @JoinColumn(name = "ingrediente_activo_id")
    private IngredienteActivo ingredienteActivo;

    @ManyToOne
    @JoinColumn(name = "rutina_cuidado_id")
    private RutinaCuidado rutinaCuidado;

    public Producto() {
    }

    public Producto(String nombre, String descripcion, double precio, int stock,
                    TipoPiel tipoPiel, IngredienteActivo ingredienteActivo,
                    RutinaCuidado rutinaCuidado) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.tipoPiel = tipoPiel;
        this.ingredienteActivo = ingredienteActivo;
        this.rutinaCuidado = rutinaCuidado;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public TipoPiel getTipoPiel() {
        return tipoPiel;
    }

    public IngredienteActivo getIngredienteActivo() {
        return ingredienteActivo;
    }

    public RutinaCuidado getRutinaCuidado() {
        return rutinaCuidado;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Producto: " + nombre +
                " | Descripción: " + descripcion +
                " | Precio: $" + precio +
                " | Stock: " + stock +
                " | Tipo de piel: " + tipoPiel +
                " | Ingrediente activo: " + ingredienteActivo +
                " | Rutina: " + rutinaCuidado;
    }
}