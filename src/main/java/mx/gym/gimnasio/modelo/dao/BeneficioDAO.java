/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.membresias.Beneficio;

/**
 *
 * @author hilce
 */
public class BeneficioDAO implements CruDAOS<Beneficio> {
    public List<Beneficio> obtenerTodos() throws SQLException {
        List<Beneficio> lista = new ArrayList<>();
        String sql = "SELECT id_beneficio, nombre FROM Beneficio ORDER BY"
                   + "id_beneficio";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Beneficio(rs.getInt("id_beneficio"),
                          rs.getString("nombre")));
            }
        }
        return lista;
    }

    public boolean insertar(Beneficio b) throws SQLException {
        String sql = "INSERT INTO Beneficio (nombre) VALUES (?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNombre());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Beneficio b) throws SQLException {
        String sql = "UPDATE Beneficio SET nombre = ? WHERE id_beneficio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getNombre());
            ps.setInt(2, b.getIdBeneficio());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idBeneficio) throws SQLException {
        String sql = "DELETE FROM Beneficio WHERE id_beneficio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idBeneficio);
            return ps.executeUpdate() > 0;
        }
    }

    // Métodos para (CRUD) DAOs

    @Override
    public boolean actualizar(Beneficio original, Beneficio cambios)
                              throws SQLException {
        cambios.setIdBeneficio(original.getIdBeneficio());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Beneficio registro) throws SQLException {
        return eliminar(registro.getIdBeneficio());
    }
}
