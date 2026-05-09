/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author EVA
 */
public class Excursion {    
    private int id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private String provincia;
    
    //contructor para listar las provincias
    public Excursion(String nombre, String descripcion, BigDecimal precio, String provincia) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.provincia = provincia;
    }

    public Excursion(int id, String nombre, String descripcion, BigDecimal precio, String provincia) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.provincia = provincia;
    }    

    public Excursion() {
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    
    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    @Override
    public String toString() {
        return "Excursion{" + "id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", precio=" + precio + ", provincia=" + provincia + '}';
    }      
}
