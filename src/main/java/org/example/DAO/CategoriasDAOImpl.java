package org.example.DAO;

import org.example.db.Database;
import org.example.models.CategoriasModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class CategoriasDAOImpl implements CategoriasDAO{

    @Override
    public CategoriasModel crear(CategoriasModel c) {
        String sql = "INSERT INTO categorias (nombre) VALUES (?)";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, c.getNombre());
            ps.executeUpdate();
            return c;
        }catch (SQLException e){
            throw new RuntimeException("Error al crear Categoria", e);
        }
    }

    @Override
    public void eliminar(int idCategoria) {
        String sql = "DELETE FROM categorias WHERE id = ?";
        try (Connection con = Database.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar categoria", e);
        }
    }


}
