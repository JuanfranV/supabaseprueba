package org.example;

import org.example.DAO.ContactosDAO;
import org.example.DAO.ContactosDAOJDBC;
import org.example.models.Contactos;

public class Main {
    public static void main(String[] args) {

        ContactosDAO dao = new ContactosDAOJDBC();


        // Listar todos los contactos
        System.out.println("📋 Lista de contactos:");
        for (Contactos c : dao.listarTodos()) {
            System.out.println(
                    c.getId() + " - " + c.getNombre() + " " + c.getApellido() +
                            " | " + c.getCorreo() +
                            " | Número de teléfono: " + c.getNumTelefono() +
                            " | Activo: " + c.getActivo() +
                            " | Fecha Baja: " + c.getFechaBaja()
            );
        }
    }}

