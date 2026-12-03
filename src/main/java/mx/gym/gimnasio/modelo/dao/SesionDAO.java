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
import mx.gym.gimnasio.modelo.beans.clases.Sesion;

/**
 *
 * @author hilce
 */
public class SesionDAO implements CrudDAO<Sesion> {
    public List<Sesion> obtenerTodos() throws SQLException {
        List<Sesion> lista = new ArrayList<>();
        String sql = "SELECT se.id_sesion, se.id_clase, se.fecha_sesion, "
                   + "CONCAT(d.nombre, ' - ', c.dia_semana, ' ', c.hora_inicio) AS desc_clase "
                   + "FROM Sesion se "
                   + "INNER JOIN Clase c ON se.id_clase = c.id_clase "
                   + "INNER JOIN Disciplina d ON c.id_disciplina = d.id_disciplina ORDER BY se.id_sesion";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sesion s = new Sesion(rs.getInt("id_sesion"), rs.getInt("id_clase"), rs.getDate("fecha_sesion"));
                s.setDescripcionClase(rs.getString("desc_clase"));
                lista.add(s);
            }
        }
        return lista;
    }

    public boolean insertar(Sesion s) throws SQLException {
        String sql = "INSERT INTO Sesion (id_clase, fecha_sesion) VALUES (?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getIdClase());
            ps.setDate(2, s.getFechaSesion());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Sesion s) throws SQLException {
        String sql = "UPDATE Sesion SET id_clase = ?, fecha_sesion = ? WHERE id_sesion = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getIdClase());
            ps.setDate(2, s.getFechaSesion());
            ps.setInt(3, s.getIdSesion());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idSesion) throws SQLException {
        String sql = "DELETE FROM Sesion WHERE id_sesion = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSesion);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Sesion original, Sesion cambios) throws SQLException {
        cambios.setIdSesion(original.getIdSesion());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Sesion registro) throws SQLException {
        return eliminar(registro.getIdSesion());
    }
}
