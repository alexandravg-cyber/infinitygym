<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="main.java.com.infinitygym.model.Cliente" %>

<!DOCTYPE html>
<html>
<head>
    <title>Infinity Gym - Lista de Clientes</title>
    <link rel="stylesheet" href="styles/styles.css">
    
    <!--links de materialize-->
    
    <!-- Compiled and minified CSS -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/css/materialize.min.css">

    <!-- Compiled and minified JavaScript -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/materialize/1.0.0/js/materialize.min.js"></script>
            
    
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0px;
            
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: left;
            color: black;
        }
        th {
            background-color: #f2f2f2;
        }
        .btn {
            padding: 5px 10px;
            text-decoration: none;
            border: none;
            cursor: pointer;
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-edit {
            background-color: #2196F3;
            color: white;
        }
        .btn-delete {
            background-color: #f44336;
            color: white;
        }
        
    </style>
</head>
<body>
    <header class="black">
    <img src="images/infinitygymapp.png" class="center-block" alt="Logo del Gimnasio" width="150">
    </header>

    <nav class="#2e7d32 green darken-3">
    
        <ul id="nav-mobile" class="center-align">
        
                <li><a href="index.html">Inicio</a></li>
                <li><a href="servicios.html">Servicios</a></li>
                <li><a href="crear_clientes.html">Crear Cliente</a></li>
            
                <li><a href="#">Salir</a></li>
    
        </ul>
    </nav>

    <h1>Lista de Clientes</h1>
    <a href="clientes?action=nuevo" class="btn btn-primary">Nuevo Cliente</a>
    
    <table>
        <thead>
            <tr>
                <th>Cédula</th>
                <th>Nombre</th>
                <th>Edad</th>
                <th>Teléfono</th>
                <th>Objetivo</th>
                <th>Fecha Inicio</th>
                <th>Fecha Fin</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
            if (clientes != null && !clientes.isEmpty()) {
                for (Cliente cliente : clientes) {
        %>
            <tr>
                <td><%= cliente.getCedula() %></td>
                <td><%= cliente.getNombre() %></td>
                <td><%= cliente.getEdad() %></td>
                <td><%= cliente.getTelefono() %></td>
                <td><%= cliente.getObjetivo() %></td>
                <td><%= cliente.getFechainicio() %></td>
                <td><%= cliente.getFechafin() %></td>
                <td>
                    <a href="clientes?action=editar&cedula=<%= cliente.getCedula() %>" class="btn btn-edit">Editar</a>
                    <a href="clientes?action=eliminar&cedula=<%= cliente.getCedula() %>" 
                       class="btn btn-delete" 
                       onclick="return confirm('¿Está seguro de eliminar este cliente?')">Eliminar</a>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="8" style="text-align: center;">No hay clientes registrados</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <footer style="position:fixed; bottom:0; left:0; width:100%; background:#000; color:#fff; text-align:center; padding:10px;">
    infinitygym
    </footer>
</body>
</html>