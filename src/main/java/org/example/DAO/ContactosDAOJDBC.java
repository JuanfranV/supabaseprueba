package org.example.DAO;

import org.example.db.Database;
import org.example.models.Contactos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

    public class ContactosDAOJDBC implements ContactosDAO{

        @Override
        public Contactos crear(Contactos c) {
            String sql = "INSERT INTO contactos (nombre, apellido, correo, num_telefono, id_categoria, activo, fecha_baja) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (Connection con = Database.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)){
                ps.setString(1, c.getNombre());
                ps.setString(2, c.getApellido());
                ps.setString(3, c.getCorreo());
                ps.setString(4, c.getNumTelefono());
                ps.setBoolean(5, c.getActivo());
                if (c.getFechaBaja() != null) {
                    ps.setTimestamp(6, c.getFechaBaja());
                } else {
                    ps.setNull(6, Types.TIMESTAMP);
                }
                ps.executeUpdate();
                return c;
            }catch (SQLException e){
                throw new RuntimeException("Error al crear Contacto", e);
            }
        }

        @Override
        public List<Contactos> listarTodos() {
            List<Contactos> lista = new ArrayList<>();
            String sql = "SELECT id, nombre, apellido, correo, num_telefono, activo, fecha_baja FROM contactos";
            try (Connection con = Database.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)){
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    Contactos c = new Contactos();
                    c.setId(rs.getInt("id"));
                    c.setNombre(rs.getString("nombre"));
                    c.setApellido(rs.getString("apellido"));
                    c.setCorreo(rs.getString("correo"));
                    c.setNumTelefono(rs.getString("num_telefono"));
                    c.setActivo(rs.getBoolean("activo"));
                    c.setFechaBaja(rs.getTimestamp("fecha_baja"));
                    lista.add(c);
                }
            }catch (SQLException e){throw new RuntimeException("Erros al listar los contactos", e);}

            return lista;

        }

        @Override
        public void desactivar(int idContacto){
            String sql = "UPDATE contactos SET activo = 0, fecha_baja = NOW() WHERE id = ?";
            try(Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
                ps.setInt(1, idContacto);
                ps.executeUpdate();
        } catch (SQLException e){
                throw new RuntimeException("Error al desactivar el contacto", e);
            }
        }




    }
