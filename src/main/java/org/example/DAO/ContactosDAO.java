package org.example.DAO;

import org.example.models.Contactos;

import java.util.List;

public interface ContactosDAO {

    Contactos crear(Contactos c);
    List<Contactos> listarTodos();
    void desactivar(int idContacto);
}
