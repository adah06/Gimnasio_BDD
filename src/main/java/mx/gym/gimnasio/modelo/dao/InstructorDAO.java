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
import mx.gym.gimnasio.modelo.beans.clases.Instructor;

/**
 *
 * @author hilce
 */
public class InstructorDAO implements CruDAOS<Instructor> {
    public List<Instructor> obtenerTodos() throws SQLException {
        List<Instructor> lista = new ArrayList<>();
        String sql = "SELECT i.id_instructor, i.id_sucursal_base, i.nombre_completo, i.id_encargado, "
                   + "CONCAT(s.colonia, ', ', s.ciudad) AS nombre_sucursal, e.nombre_completo AS nombre_encargado "
                   + "FROM Instructor i "
                   + "INNER JOIN Sucursales s ON i.id_sucursal_base = s.id_sucursal "
                   + "INNER JOIN Encargado e ON i.id_encargado = e.id_encargado ORDER BY i.id_instructor";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Instructor inst = new Instructor(rs.getInt
        ("id_instructor"), rs.getInt("id_sucursal_base"), rs.getString("nombre_completo"));
                inst.setIdEncargado(rs.getInt("id_encargado"));
                inst.setNombreSucursalBase(rs.getString("nombre_sucursal"));
                inst.setNombreEncargado(rs.getString("nombre_encargado"));
                lista.add(inst);
            }
        }
        return lista;
    }

    public boolean insertar(Instructor i) throws SQLException {
        String sql = "INSERT INTO Instructor (id_sucursal_base, nombre_completo, id_encargado) VALUES (?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, i.getIdSucursalBase());
            ps.setString(2, i.getNombreCompleto());
            ps.setInt(3, i.getIdEncargado());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Instructor i) throws SQLException {
        String sql = "UPDATE Instructor SET id_sucursal_base = ?, nombre_completo = ?, id_encargado = ? WHERE id_instructor = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, i.getIdSucursalBase());
            ps.setString(2, i.getNombreCompleto());
            ps.setInt(3, i.getIdEncargado());
            ps.setInt(4, i.getIdInstructor());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idInstructor) throws SQLException {
        String sql = "DELETE FROM Instructor WHERE id_instructor = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInstructor);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CruDAOS -----

    @Override
    public boolean actualizar(Instructor original, Instructor cambios) throws SQLException {
        cambios.setIdInstructor(original.getIdInstructor());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Instructor registro) throws SQLException {
        return eliminar(registro.getIdInstructor());
    }
}
