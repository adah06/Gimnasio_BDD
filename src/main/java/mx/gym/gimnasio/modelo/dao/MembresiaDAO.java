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
import mx.gym.gimnasio.modelo.beans.membresias.Membresia;

/**
 *
 * @author hilce
 */
public class MembresiaDAO implements CruDAOS<Membresia> {
    public List<Membresia> obtenerTodos() throws SQLException {
        List<Membresia> lista = new ArrayList<>();
        String sql = "SELECT m.id_membresia, m.id_socio, s.nombre_completo AS nombre_socio, "
                   + "m.id_catalogoPlanes, p.nombre AS nombre_plan, m.fecha_inicio, m.fecha_vencimiento, m.estado "
                   + "FROM Membresia m "
                   + "INNER JOIN Socio s ON m.id_socio = s.id_socio "
                   + "INNER JOIN Catalogo_Planes p ON m.id_catalogoPlanes = p.id_catalogoPlanes "
                   + "ORDER BY m.id_membresia";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Membresia m = new Membresia(
                    rs.getInt("id_membresia"),
                    rs.getInt("id_socio"),
                    rs.getInt("id_catalogoPlanes"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_vencimiento"),
                    rs.getString("estado")
                );
                m.setNombreSocio(rs.getString("nombre_socio"));
                m.setNombrePlan(rs.getString("nombre_plan"));
                lista.add(m);
            }
        }
        return lista;
    }

    public boolean tieneMembresiaActiva(int idSocio, int excluirIdMembresia) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Membresia WHERE id_socio = ? AND estado = 'activa' AND id_membresia <> ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            ps.setInt(2, excluirIdMembresia);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    public boolean insertar(Membresia m) throws SQLException {
        if ("activa".equalsIgnoreCase(m.getEstado()) && tieneMembresiaActiva(m.getIdSocio(), -1)) {
            throw new SQLException("Regla de negocio: El socio ya cuenta con una membresía activa simultánea.");
        }
        String sql = "INSERT INTO Membresia (id_socio, id_catalogoPlanes, fecha_inicio, fecha_vencimiento, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getIdSocio());
            ps.setInt(2, m.getIdPlan());
            ps.setDate(3, m.getFechaInicio());
            ps.setDate(4, m.getFechaVencimiento());
            ps.setString(5, m.getEstado());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Membresia m) throws SQLException {
        if ("activa".equalsIgnoreCase(m.getEstado()) && tieneMembresiaActiva(m.getIdSocio(), m.getIdMembresia())) {
            throw new SQLException("Regla de negocio: El socio ya cuenta con otra membresía activa simultánea.");
        }
        String sql = "UPDATE Membresia SET id_socio = ?, id_catalogoPlanes = ?, fecha_inicio = ?, fecha_vencimiento = ?, estado = ? WHERE id_membresia = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getIdSocio());
            ps.setInt(2, m.getIdPlan());
            ps.setDate(3, m.getFechaInicio());
            ps.setDate(4, m.getFechaVencimiento());
            ps.setString(5, m.getEstado());
            ps.setInt(6, m.getIdMembresia());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idMembresia) throws SQLException {
        String sql = "DELETE FROM Membresia WHERE id_membresia = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMembresia);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CruDAOS -----

    @Override
    public boolean actualizar(Membresia original, Membresia cambios) throws SQLException {
        cambios.setIdMembresia(original.getIdMembresia());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Membresia registro) throws SQLException {
        return eliminar(registro.getIdMembresia());
    }
}
