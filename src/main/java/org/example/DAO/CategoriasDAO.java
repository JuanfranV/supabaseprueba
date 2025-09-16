package org.example.DAO;

import org.example.models.CategoriasModel;

public interface CategoriasDAO {

    CategoriasModel crear(CategoriasModel c);
    void eliminar(int idCategoria);
}
