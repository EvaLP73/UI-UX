/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.Date;

/**
 *
 * @author EVA
 */
public class Opiniones {
    private int id;
    private int clienteId; // Referencia a Cliente
    private int excursionId; // Referencia a Excursion
    private String texto;
    private int valoracion; // 1 a 5
    private Date fecha;
    private Cliente cliente;
    private Excursion excursion;

    public Opiniones() {
    }

    public Opiniones(int id, int clienteId, int excursionId, String texto, int valoracion, Date fecha) {
        this.id = id;
        this.clienteId = clienteId;
        this.excursionId = excursionId;
        this.texto = texto;
        this.valoracion = valoracion;
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Excursion getExcursion() {
        return excursion;
    }

    public void setExcursion(Excursion excursion) {
        this.excursion = excursion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getExcursionId() {
        return excursionId;
    }

    public void setExcursionId(int excursionId) {
        this.excursionId = excursionId;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public int getValoracion() {
        return valoracion;
    }

    public void setValoracion(int valoracion) {
        this.valoracion = valoracion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Opiniones{" + "id=" + id + ", clienteId=" + clienteId + ", excursionId=" + excursionId + ", texto=" + texto + ", valoracion=" + valoracion + ", fecha=" + fecha + '}';
    }

    
}
