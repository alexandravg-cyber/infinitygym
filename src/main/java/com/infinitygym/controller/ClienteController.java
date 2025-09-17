package main.java.com.infinitygym.controller;

import main.java.com.infinitygym.dao.ClienteDAO;
import main.java.com.infinitygym.model.Cliente;
import java.io.IOException;

import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/clientes")
public class ClienteController extends HttpServlet {

    private ClienteDAO clienteDAO;

    // Inicializamos el DAO cuando se crea el servlet
    @Override
    public void init() {
        clienteDAO = new ClienteDAO();
    }

    // Manejar peticiones GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "listar";
        }

        switch (action) {
            case "nuevo":
                mostrarFormulario(request, response);
                break;
            case "editar":
                mostrarFormularioEdicion(request, response);
                break;
            case "eliminar":
                eliminarCliente(request, response);
                break;
            default:
                listarClientes(request, response);
        }
    }

    // Manejar peticiones POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("insertar".equals(action)) {
            insertarCliente(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarCliente(request, response);
        }
    }

    // Listar clientes
    private void listarClientes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Cliente> clientes = clienteDAO.obtenerTodosLosClientes();
        request.setAttribute("clientes", clientes);
        request.getRequestDispatcher("/lista-clientes.jsp").forward(request, response);
    }

    // Mostrar formulario nuevo cliente
    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/formulario-cliente.jsp").forward(request, response);
    }

    // Mostrar formulario edición
    private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String cedula = request.getParameter("cedula");
        Cliente cliente = clienteDAO.obtenerClientePorCedula(cedula);
        request.setAttribute("cliente", cliente);
        request.getRequestDispatcher("/formulario-cliente.jsp").forward(request, response);
    }

    // Insertar cliente
    private void insertarCliente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Cliente cliente = new Cliente();
        cliente.setCedula(request.getParameter("cedula"));
        cliente.setNombre(request.getParameter("nombre"));
        cliente.setEdad(Integer.parseInt(request.getParameter("edad")));
        cliente.setTelefono(request.getParameter("telefono"));
        cliente.setObjetivo(request.getParameter("objetivo"));
        cliente.setFechainicio(java.sql.Date.valueOf(request.getParameter("fechainicio")));
        cliente.setFechafin(java.sql.Date.valueOf(request.getParameter("fechafin")));

        clienteDAO.insertarCliente(cliente);
        response.sendRedirect("clientes");
    }

    // Actualizar cliente
    private void actualizarCliente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        Cliente cliente = new Cliente();
        cliente.setCedula(request.getParameter("cedula"));
        cliente.setNombre(request.getParameter("nombre"));
        cliente.setEdad(Integer.parseInt(request.getParameter("edad")));
        cliente.setTelefono(request.getParameter("telefono"));
        cliente.setObjetivo(request.getParameter("objetivo"));
        cliente.setFechainicio(java.sql.Date.valueOf(request.getParameter("fechainicio")));
        cliente.setFechafin(java.sql.Date.valueOf(request.getParameter("fechafin")));

        clienteDAO.actualizarCliente(cliente);
        response.sendRedirect("clientes");
    }

    // Eliminar cliente
    private void eliminarCliente(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String cedula = request.getParameter("cedula");
        clienteDAO.eliminarCliente(cedula);
        response.sendRedirect("clientes");
    }
}
