package com.yeferson.crudproductoorm;

import jakarta.persistence.*;

@Entity
@Table(name = "resenas_clientes")
public class ResenaCliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String cliente;
    private String comentario;
    private int calificacion;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    public ResenaCliente() {
    }

    public ResenaCliente(String cliente, String comentario, int calificacion, Producto producto) {
        this.cliente = cliente;
        this.comentario = comentario;
        this.calificacion = calificacion;
        this.producto = producto;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getComentario() {
        return comentario;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public Producto getProducto() {
        return producto;
    }

    @Override
    public String toString() {
        return "Cliente: " + cliente +
                " | Producto: " + producto.getNombre() +
                " | Calificación: " + calificacion +
                " | Comentario: " + comentario;
    }
}