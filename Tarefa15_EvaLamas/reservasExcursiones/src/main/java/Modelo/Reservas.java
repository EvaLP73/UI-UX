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
public class Reservas {    
    private int id;
    private int clienteId; // Referencia a Cliente
    private int excursionId; // Referencia a Excursion
    private Date fechaReserva;
    private int cantidadPersonas;
    private BigDecimal total;    

    public Reservas(int id, int clienteId, int excursionId, Date fechaReserva, int cantidadPersonas, BigDecimal total) {
        this.id = id;
        this.clienteId = clienteId;
        this.excursionId = excursionId;
        this.fechaReserva = fechaReserva;
        this.cantidadPersonas = cantidadPersonas;
        this.total = total;
    }
    public Reservas(int clienteId, int excursionId, Date fechaReserva, int cantidadPersonas, BigDecimal total) {
    this.clienteId = clienteId;
    this.excursionId = excursionId;
    this.fechaReserva = fechaReserva;
    this.cantidadPersonas = cantidadPersonas;
    this.total = total;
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

    public Date getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(Date fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Reservas{" + "id=" + id + ", clienteId=" + clienteId + ", excursionId=" + excursionId + ", fechaReserva=" + fechaReserva + ", cantidadPersonas=" + cantidadPersonas + ", precio=" + total + '}';
    }

}
