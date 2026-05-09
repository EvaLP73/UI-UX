/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasesDatos;

/**
 *
 * @author EVA
 */

import Modelo.Cliente;
import Modelo.Excursion;
import Modelo.Opiniones;
import Modelo.Reservas;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BaseDatosCliente {

    private Connection connection;

    public BaseDatosCliente() {
        try {
            // Cambia la URL, usuario y contraseña según tu configuración
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/excursiones", "root", "abc123."
                    + "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean agregarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombre, apellidos, mail, telefono, contrasena) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getApellidos());
            pstmt.setString(3, cliente.getMail());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getContrasena());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean agregarReserva(Reservas reserva) {
        String sql = "INSERT INTO reservas (clienteId, excursionId, fechaReserva, cantidadPersonas, total) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, reserva.getClienteId());
            pstmt.setInt(2, reserva.getExcursionId()); 
            pstmt.setDate(3, new java.sql.Date(reserva.getFechaReserva().getTime()));            
            pstmt.setInt(4, reserva.getCantidadPersonas());
            pstmt.setBigDecimal(5,reserva.getTotal());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Cliente recuperarClientePorMail(String mail) {
    String sql = "SELECT * FROM cliente WHERE mail = ?";
    try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
        pstmt.setString(1, mail);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            return new Cliente(
                rs.getString("nombre"),
                rs.getString("apellidos"),
                rs.getString("telefono"),
                rs.getString("mail"),
                rs.getString("contrasena"),
                rs.getInt("id")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null; // No se encontró cliente
}

    public Cliente recuperarCliente(int id) {
        String sql = "SELECT * FROM cliente WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Cliente(rs.getString("nombre"), rs.getString("apellidos"), rs.getString("telefono"), rs.getString("mail"), rs.getString("contrasena"), rs.getInt("id"));
            }
        } catch (SQLException e) {
                e.printStackTrace();
        }
        return null; // Retorna null si no se encuentra el cliente
    }
    // Método para modificar un cliente
    public boolean modificarCliente(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre = ?, apellidos = ?, mail = ?, telefono = ?, contrasena = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getApellidos());
            pstmt.setString(3, cliente.getMail());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getContrasena());
            pstmt.setInt(6, cliente.getId());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean eliminarCliente(int id) {
        String sql = "DELETE FROM cliente WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }    
    
    // Nuevo método para comprobar si ya existe mail en la base de datos
    public boolean existeMail(String mail) {
        String sql = "SELECT 1 FROM cliente WHERE mail = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, mail);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // true si existe al menos un registro
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Cliente validarCredenciales(String nombreCliente, String password) {
    String sql = "SELECT * FROM cliente WHERE nombre = ? AND contrasena = ?";
    try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
        pstmt.setString(1, nombreCliente); 
        pstmt.setString(2, password);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            Cliente cliente = new Cliente();
            cliente.setId(rs.getInt("id"));
            cliente.setNombre(rs.getString("nombre"));
            cliente.setApellidos(rs.getString("apellidos"));
            cliente.setMail(rs.getString("mail"));
            cliente.setTelefono(rs.getString("telefono"));
            cliente.setContrasena(rs.getString("contrasena"));
            return cliente;
        } else {
            return null; // No se encontraron credenciales coincidentes
        }
    } catch (SQLException e) {
        e.printStackTrace();
        return null; // Ocurrió un error
    }
  }
    public List<Cliente> listarClientes() {
            List<Cliente> clientes = new ArrayList<>();
            String sql = "SELECT * FROM cliente";
            try (java.sql.Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Cliente cliente = new Cliente(rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("mail"),
                        rs.getString("contrasena"),
                        rs.getInt("id"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clientes;
    }
    
    /**
     * Obtiene la lista de excursiones desde la base de datos.
     * @return Listado de excursiones
     * @throws SQLException en caso de error en la consulta
     */
    public ArrayList<Excursion> listarExcursiones() throws SQLException {
        ArrayList<Excursion> excursiones = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion, precio, provincia FROM excursion";
        try (java.sql.Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Excursion e = new Excursion(rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getBigDecimal("precio"),
                        rs.getString("provincia"));
                excursiones.add(e);
            }
        }catch (SQLException e) {
            e.printStackTrace();        
        }        
        return excursiones;
    }
    public Excursion recuperarExcursion(String provincia) throws SQLException {
        String sql = "SELECT id, nombre, descripcion, precio, provincia FROM excursion WHERE provincia = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, provincia);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Excursion(rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getBigDecimal("precio"),
                        rs.getString("provincia"));                
            }
        }catch (SQLException e) {
            e.printStackTrace();        
        }
        return null;
    } 
    public List<Excursion> recuperarExcursionesPorProvincia(String provincia) throws SQLException {
    List<Excursion> excursiones = new ArrayList<>(); // Crear una lista para almacenar las excursiones
    String sql = "SELECT id, nombre, descripcion, precio, provincia FROM excursion WHERE provincia = ?";
    
    try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
        pstmt.setString(1, provincia);
        ResultSet rs = pstmt.executeQuery();
        
        while (rs.next()) { // Iterar sobre todos los resultados
            Excursion excursion = new Excursion(rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getBigDecimal("precio"),
                    rs.getString("provincia"));
            excursiones.add(excursion); // Añadir cada excursión a la lista
        }
    } catch (SQLException e) {
        e.printStackTrace();        
    }    
    return excursiones; // Devolver la lista de excursiones
  }
    
    public List<Opiniones> recuperarOpiniones() {
        List<Opiniones> lista = new ArrayList<>();

        String sql = "SELECT c.nombre AS nombre_cliente, c.apellidos, e.nombre AS nombre_excursion,o.texto,o.valoracion,o.fecha FROM opiniones o JOIN cliente c ON o.clienteId = c.id JOIN excursion e ON o.excursionId = e.id;";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                // Crear cliente
                Cliente cliente = new Cliente();
                cliente.setNombre(rs.getString("nombre_cliente"));
                cliente.setApellidos(rs.getString("apellidos"));

                // Crear excursion
                Excursion excursion = new Excursion();
                excursion.setNombre(rs.getString("nombre_excursion"));

                // Crear opinion
                Opiniones opinion = new Opiniones();
                opinion.setCliente(cliente);
                opinion.setExcursion(excursion);
                opinion.setTexto(rs.getString("texto"));
                opinion.setValoracion(rs.getInt("valoracion"));
                opinion.setFecha(rs.getTimestamp("fecha"));

                lista.add(opinion);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    
    public boolean insertarOpinion(Opiniones opinion) throws SQLException {
        String sql = "INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, opinion.getCliente().getId());
            stmt.setInt(2, opinion.getExcursion().getId());
            stmt.setString(3, opinion.getTexto());
            stmt.setInt(4, opinion.getValoracion());

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    } 
    public void cerrar() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
