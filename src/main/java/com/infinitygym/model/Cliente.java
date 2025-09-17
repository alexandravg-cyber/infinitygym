package main.java.com.infinitygym.model;

import java.util.Date;

public class Cliente {
    private String id;
    private String cedula;
    private String nombre;
    private String correo;
    private String telefono;
    private String meta;
    private String objetivo;
    private int edad;
    private Date fechainicio;
    private Date fechafin;

    public Cliente() {}

    // Getters y setters (TODOS)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getMeta() { return meta; }
    public void setMeta(String meta) { this.meta = meta; }

    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public Date getFechainicio() { return fechainicio; }
    public void setFechainicio(Date fechainicio) { this.fechainicio = fechainicio; }

    public Date getFechafin() { return fechafin; }
    public void setFechafin(Date fechafin) { this.fechafin = fechafin; }
}