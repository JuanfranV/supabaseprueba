package org.example.models;

import java.sql.Timestamp;

public class Contactos {

    private int id;
    private String nombre;
    private String apellido;
    private String numTelefono;
    private String correo;
    private int idCategoria;
    private boolean activo;
    private java.sql.Timestamp fechaBaja;

    public Contactos() {
    }

    public Contactos(int id, String nombre, String correo, String apellido, String numTelefono, int idCategoria, boolean activo, Timestamp fechaBaja) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.apellido = apellido;
        this.numTelefono = numTelefono;
        this.idCategoria = idCategoria;
        this.activo = activo;
        this.fechaBaja = fechaBaja;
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

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNumTelefono() {
        return numTelefono;
    }

    public void setNumTelefono(String  numTelefono) {
        this.numTelefono = numTelefono;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Timestamp getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Timestamp fechaBaja) {
        this.fechaBaja = fechaBaja;
    }




}
