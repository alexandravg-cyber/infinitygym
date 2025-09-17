package main.java.com.infinitygym.dao;

import main.java.com.infinitygym.model.Cliente;
import main.java.com.infinitygym.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Insertar cliente
    public void insertarCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes (cedula, nombre, edad, telefono, objetivo, fechainicio, fechafin) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, cliente.getCedula());
            statement.setString(2, cliente.getNombre());
            statement.setInt(3, cliente.getEdad());
            statement.setString(4, cliente.getTelefono());
            statement.setString(5, cliente.getObjetivo());
            statement.setDate(6, new java.sql.Date(cliente.getFechainicio().getTime()));
            statement.setDate(7, new java.sql.Date(cliente.getFechafin().getTime()));

            statement.executeUpdate();
            System.out.println("Cliente insertado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar cliente");
            e.printStackTrace();
        }
    }

    // Obtener todos los clientes
    public List<Cliente> obtenerTodosLosClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setCedula(resultSet.getString("cedula"));
                cliente.setNombre(resultSet.getString("nombre"));
                cliente.setEdad(resultSet.getInt("edad"));
                cliente.setTelefono(resultSet.getString("telefono"));
                cliente.setObjetivo(resultSet.getString("objetivo"));
                cliente.setFechainicio(resultSet.getDate("fechainicio"));
                cliente.setFechafin(resultSet.getDate("fechafin"));
                clientes.add(cliente);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener clientes");
            e.printStackTrace();
        }

        return clientes;
    }

    // Actualizar cliente
    public void actualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes SET nombre=?, edad=?, telefono=?, objetivo=?, fechainicio=?, fechafin=? WHERE cedula=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, cliente.getNombre());
            statement.setInt(2, cliente.getEdad());
            statement.setString(3, cliente.getTelefono());
            statement.setString(4, cliente.getObjetivo());
            statement.setDate(5, new java.sql.Date(cliente.getFechainicio().getTime()));
            statement.setDate(6, new java.sql.Date(cliente.getFechafin().getTime()));
            statement.setString(7, cliente.getCedula());

            statement.executeUpdate();
            System.out.println("Cliente actualizado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente");
            e.printStackTrace();
        }
    }

    // Eliminar cliente por cédula
    public void eliminarCliente(String cedula) {
        String sql = "DELETE FROM clientes WHERE cedula=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, cedula);
            statement.executeUpdate();
            System.out.println("Cliente eliminado correctamente");

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente");
            e.printStackTrace();
        }
    }

    // Obtener cliente por cédula
    public Cliente obtenerClientePorCedula(String cedula) {
        Cliente cliente = null;
        String sql = "SELECT * FROM clientes WHERE cedula=?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, cedula);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                cliente = new Cliente();
                cliente.setCedula(resultSet.getString("cedula"));
                cliente.setNombre(resultSet.getString("nombre"));
                cliente.setEdad(resultSet.getInt("edad"));
                cliente.setTelefono(resultSet.getString("telefono"));
                cliente.setObjetivo(resultSet.getString("objetivo"));
                cliente.setFechainicio(resultSet.getDate("fechainicio"));
                cliente.setFechafin(resultSet.getDate("fechafin"));
            }
            resultSet.close();

        } catch (SQLException e) {
            System.out.println("Error al obtener cliente por cédula");
            e.printStackTrace();
        }

        return cliente;
    }
}
