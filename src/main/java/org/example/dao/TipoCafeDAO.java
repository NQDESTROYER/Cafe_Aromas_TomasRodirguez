package org.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.example.modelo.TipoCafeAromas;
import org.example.util.ConectorCafeAromas_Db;

public class TipoCafeDAO {

    private final Connection conexion;

    public TipoCafeDAO() {
        conexion = ConectorCafeAromas_Db.getConnection();
    }

    public boolean agregar(TipoCafeAromas cafe) {
        String sql = "INSERT INTO tipo_cafe (nombre, cantidad_ingredientes, precio) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, cafe.getNombre());
            ps.setInt(2, cafe.getCantidadIngredientes());
            ps.setDouble(3, cafe.getPrecio());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar TipoCafeAromas: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizar(TipoCafeAromas cafe) {
        String sql = "UPDATE tipo_cafe SET nombre = ?, cantidad_ingredientes = ?, precio = ? WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, cafe.getNombre());
            ps.setInt(2, cafe.getCantidadIngredientes());
            ps.setDouble(3, cafe.getPrecio());
            ps.setInt(4, cafe.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar TipoCafeAromas: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM tipo_cafe WHERE id = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar TipoCafeAromas: " + e.getMessage());
            return false;
        }
    }

    public List<TipoCafeAromas> listarTodos() {
        List<TipoCafeAromas> listaCafes = new ArrayList<>();
        String sql = "SELECT id, nombre, cantidad_ingredientes, precio FROM tipo_cafe ORDER BY id ASC";
        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoCafeAromas cafe = new TipoCafeAromas(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("cantidad_ingredientes"),
                        rs.getDouble("precio")
                );
                listaCafes.add(cafe);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar TipoCafeAromas: " + e.getMessage());
        }
        return listaCafes;
    }
}