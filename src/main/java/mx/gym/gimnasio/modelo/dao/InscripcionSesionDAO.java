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
import mx.gym.gimnasio.modelo.beans.clases.InscripcionSesion;

/**
 *
 * @author hilce
 */
public class InscripcionSesionDAO implements CrudDAO<InscripcionSesion> {
    public List<InscripcionSesion> obtenerTodos() throws SQLException {
        List<InscripcionSesion> lista = new ArrayList<>();
        String sql = "SELECT ins.id_socio, s.nombre_completo AS nombre_socio, ins.id_sesion, ins.fecha_inscripcion, "
                   + "CONCAT(d.nombre, ' (', se.fecha_sesion, ' ', c.hora_inicio, ')') AS desc_sesion "
                   + "FROM Inscripcion_Sesion ins "
                   + "INNER JOIN Socio s ON ins.id_socio = s.id_socio "
                   + "INNER JOIN Sesion se ON ins.id_sesion = se.id_sesion "
                   + "INNER JOIN Clase c ON se.id_clase = c.id_clase "
                   + "INNER JOIN Disciplina d ON c.id_disciplina = d.id_disciplina "
                   + "ORDER BY ins.fecha_inscripcion DESC";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                InscripcionSesion item = new InscripcionSesion(rs.getInt("id_socio"), rs.getInt("id_sesion"), rs.getTimestamp("fecha_inscripcion"));
                item.setNombreSocio(rs.getString("nombre_socio"));
                item.setDescripcionSesion(rs.getString("desc_sesion"));
                lista.add(item);
            }
        }
        return lista;
    }

    public boolean tieneMembresiaVigente(Connection conn, int idSocio) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Membresia m INNER JOIN Pago p ON m.id_membresia = p.id_membresia "
                   + "WHERE m.id_socio = ? AND m.estado = 'activa' AND m.fecha_vencimiento >= CURDATE()";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public boolean hayCupoDisponible(Connection conn, int idSesion) throws SQLException {
        String sql = "SELECT c.cupo_maximo, (SELECT COUNT(*) FROM Inscripcion_Sesion WHERE id_sesion = se.id_sesion) AS inscritos "
                   + "FROM Sesion se INNER JOIN Clase c ON se.id_clase = c.id_clase WHERE se.id_sesion = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSesion);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("inscritos") < rs.getInt("cupo_maximo");
                }
            }
        }
        return false;
    }

    public boolean insertar(InscripcionSesion ins) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection()) {
            if (!tieneMembresiaVigente(conn, ins.getIdSocio())) {
                throw new SQLException("Regla de negocio: El socio no tiene una membresía activa y pagada vigente.");
            }
            if (!hayCupoDisponible(conn, ins.getIdSesion())) {
                throw new SQLException("Regla de negocio: La sesión ya alcanzó su cupo máximo de asistentes.");
            }
            String sql = "INSERT INTO Inscripcion_Sesion (id_socio, id_sesion) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, ins.getIdSocio());
                ps.setInt(2, ins.getIdSesion());
                return ps.executeUpdate() > 0;
            }
        }
    }

    public boolean eliminar(int idSocio, int idSesion) throws SQLException {
        String sql = "DELETE FROM Inscripcion_Sesion WHERE id_socio = ? AND id_sesion = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            ps.setInt(2, idSesion);
            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Cambia el socio o la sesión de una inscripción (llave compuesta).
     * Aplica las mismas reglas que insertar cuando cambia el socio o la sesión.
     */
    @Override
    public boolean actualizar(InscripcionSesion original, InscripcionSesion nueva) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection()) {
            if (nueva.getIdSocio() != original.getIdSocio() && !tieneMembresiaVigente(conn, nueva.getIdSocio())) {
                throw new SQLException("Regla de negocio: El socio no tiene una membresía activa y pagada vigente.");
            }
            if (nueva.getIdSesion() != original.getIdSesion() && !hayCupoDisponible(conn, nueva.getIdSesion())) {
                throw new SQLException("Regla de negocio: La sesión ya alcanzó su cupo máximo de asistentes.");
            }
            String sql = "UPDATE Inscripcion_Sesion SET id_socio = ?, id_sesion = ? WHERE id_socio = ? AND id_sesion = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, nueva.getIdSocio());
                ps.setInt(2, nueva.getIdSesion());
                ps.setInt(3, original.getIdSocio());
                ps.setInt(4, original.getIdSesion());
                return ps.executeUpdate() > 0;
            }
        }
    }

    @Override
    public boolean eliminar(InscripcionSesion registro) throws SQLException {
        return eliminar(registro.getIdSocio(), registro.getIdSesion());
    }
}
