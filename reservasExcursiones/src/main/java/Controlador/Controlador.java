/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controlador;
/**
 *
 * @author EVA
 */
import BasesDatos.BaseDatosCliente;
import Modelo.Cliente;
import Modelo.Excursion;
import Modelo.Opiniones;
import Modelo.Reservas;
import java.math.BigDecimal;
import java.util.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class Controlador {

    private BaseDatosCliente baseDatosCliente;
    public Controlador() {
        baseDatosCliente = new BaseDatosCliente();
    }
    public Controlador(BaseDatosCliente baseDatosCliente) {
        this.baseDatosCliente = baseDatosCliente;
    }

    // Método para agregar un cliente
    public boolean agregarCliente(String nombre, String apellidos, String telefono, String mail, String contrasena) {
        Cliente cliente = new Cliente(nombre, apellidos, telefono, mail, contrasena, 0); // id se generará automáticamente
        return baseDatosCliente.agregarCliente(cliente);
    }
    
    public boolean agregarReserva(int clienteId, int excursionId, Date fechaReserva, int cantidadPersonas, BigDecimal total) {
        Reservas reserva = new Reservas(clienteId, excursionId, fechaReserva, cantidadPersonas, total);   
        return baseDatosCliente.agregarReserva(reserva);
    }

    // Método para modificar un cliente
    public boolean modificarCliente(int id, String nombre, String apellidos, String telefono, String mail, String contrasena) {
        Cliente cliente = new Cliente(nombre, apellidos, telefono, mail, contrasena, id);
        return baseDatosCliente.modificarCliente(cliente);
    }

    // Método para recuperar un cliente por ID
    public Cliente recuperarCliente(int id) {
        return baseDatosCliente.recuperarCliente(id);
    }
    // Método para recuperar un cliente por mail
    public Cliente buscarClientePorMail(String mail) {
        return baseDatosCliente.recuperarClientePorMail(mail);
    }
    // Implementación del método validarCredenciales
    public Cliente validarCredenciales(String nombreCliente, String password) {
        Cliente cliente = baseDatosCliente.validarCredenciales(nombreCliente, password);
        return cliente; // Ahora devuelve el objeto Cliente o null
    }
    // Método para eliminar un cliente
    public boolean eliminarCliente(int id) {
        return baseDatosCliente.eliminarCliente(id);
    }

    // Método para listar todos los clientes
    public List<Cliente> listarClientes() {
        return baseDatosCliente.listarClientes();
    }
    // Método para verificar si el mail ya existe
    public boolean existeMail(String mail) {
        return baseDatosCliente.existeMail(mail);
    }
        
    public List<Excursion> mostrarExcursiones(List<String> provinciasSeleccionadas) throws SQLException {
        List<Excursion> seleccionExcursiones = new ArrayList<Excursion>();
        for (String provincia : provinciasSeleccionadas) {
            List<Excursion> excursionesPorProvincia = baseDatosCliente.recuperarExcursionesPorProvincia(provincia); // Obtener todas las excursiones de la provincia

            if (excursionesPorProvincia != null) { // Verificar que la lista no sea nula
                seleccionExcursiones.addAll(excursionesPorProvincia); // Añadir todas las excursiones a la lista
            }
        }
        return seleccionExcursiones;            
    }
        
    // Método para insertar una opinión
    public boolean agregarOpinion(Opiniones opinion) throws SQLException {
        return baseDatosCliente.insertarOpinion(opinion);
    }

    // Método para recuperar opiniones con cliente y excursión
    public List<Opiniones> obtenerOpinionesConExcursion() {
        return baseDatosCliente.recuperarOpiniones();
    }
}
