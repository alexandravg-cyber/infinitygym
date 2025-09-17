<%@ page import="main.java.com.infinitygym.model.Cliente" %>
<%
    Cliente cliente = (Cliente) request.getAttribute("cliente");
    boolean editar = (cliente != null);
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= editar ? "Editar Cliente" : "Nuevo Cliente" %></title>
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
        .form-container {
            width: 500px;
            margin: auto;
            padding: 10px;
            border: 1px solid #ddd;
            box-shadow: 2px 2px 10px #aaa;
            border-radius: 5px;
            margin-top: 5px;
        }
        label {
            display: block;
            margin-top: 10px;
            font-weight: bold;
        }
        input[type=text], input[type=number], input[type=date] {
            width: 100%;
            padding: 7px;
            margin-top: 5px;
            box-sizing: border-box;
        }
        .btn {
            margin-top: 15px;
            padding: 8px 15px;
            border: none;
            cursor: pointer;
            border-radius: 3px;
        }
        .btn-primary {
            background-color: #4CAF50;
            color: white;
        }
        .btn-secondary {
            background-color: #ccc;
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
    <br><br><br>

    <div class="form-container">
        <h2><%= editar ? "Editar Cliente" : "Nuevo Cliente" %></h2>
        <form action="clientes" method="post">
            <input type="hidden" name="action" value="<%= editar ? "actualizar" : "insertar" %>">
            
            <label>Cedula</label>
            <input type="text" name="cedula" value="<%= editar ? cliente.getCedula() : "" %>" <%= editar ? "readonly" : "" %> required>
            
            <label>Nombre</label>
            <input type="text" name="nombre" value="<%= editar ? cliente.getNombre() : "" %>" required>
            
            <label>Edad</label>
            <input type="number" name="edad" value="<%= editar ? cliente.getEdad() : "" %>" required>
            
            <label>Telefono</label>
            <input type="text" name="telefono" value="<%= editar ? cliente.getTelefono() : "" %>" required>
            
            <label>Objetivo</label>
            <input type="text" name="objetivo" value="<%= editar ? cliente.getObjetivo() : "" %>" required>
            
            <label>Fecha Inicio</label>
            <input type="date" name="fechainicio" value="<%= editar ? cliente.getFechainicio() : "" %>" required>
            
            <label>Fecha Fin</label>
            <input type="date" name="fechafin" value="<%= editar ? cliente.getFechafin() : "" %>" required>
            
            <button type="submit" class="btn btn-primary"><%= editar ? "Actualizar" : "Guardar" %></button>
            <a href="clientes" class="btn btn-secondary">Cancelar</a>
        </form>
    </div>
    
</body>
</html>