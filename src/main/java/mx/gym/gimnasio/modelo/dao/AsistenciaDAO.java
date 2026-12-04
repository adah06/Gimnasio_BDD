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
import mx.gym.gimnasio.modelo.beans.instalaciones.Asistencia;

/**
 *
 * @author hilce
 */
public class AsistenciaDAO implements CruDAOS<Asistencia> {
    public List<Asistencia> obtenerTodos() throws SQLException {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT a.id_asistencia, a.id_socio,"
                   + "s.nombre_completo AS nombre_socio, "
                   + "a.id_sucursal, CONCAT(su.colonia,"
                   + "', ',su.ciudad) AS nombre_sucursal, "
                   + "a.fecha_ingreso, a.hora_ingreso "
                   + "FROM Asistencia a "
                   + "INNER JOIN Socio s ON a.id_socio = s.id_socio "
                   + "INNER JOIN Sucursales su ON a.id_sucursal = su.id_sucursal "
                   + "ORDER BY a.fecha_ingreso DESC, a.hora_ingreso DESC";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Asistencia a = new Asistencia(
                    rs.getInt("id_asistencia"), rs.getInt("id_socio"),
                    rs.getInt("id_sucursal"), rs.getDate("fecha_ingreso"),
                    rs.getTime("hora_ingreso")
                );
                a.setNombreSocio(rs.getString("nombre_socio"));
                a.setNombreSucursal(rs.getString("nombre_sucursal"));
                lista.add(a);
            }
        }
        return lista;
    }

    public boolean insertar(Asistencia a) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection()) {
            InscripcionSesionDAO validador = new InscripcionSesionDAO();
            if (!validador.tieneMembresiaVigente(conn, a.getIdSocio())) {
                throw new SQLException("Regla de negocio: Acceso denegado."
                        + "El socio no cuenta con membresia activa y pagada.");
            }
            String sql = "INSERT INTO Asistencia (id_socio, id_sucursal,"
                       + "fecha_ingreso, hora_ingreso) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, a.getIdSocio());
                ps.setInt(2, a.getIdSucursal());
                ps.setDate(3, a.getFechaIngreso());
                ps.setTime(4, a.getHoraIngreso());
                return ps.executeUpdate() > 0;
            }
        }
    }

    public boolean actualizar(Asistencia a) throws SQLException {
        String sql = "UPDATE Asistencia SET id_socio = ?, id_sucursal = ?,"
                   + "fecha_ingreso = ?, hora_ingreso = ? WHERE id_asistencia = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdSocio());
            ps.setInt(2, a.getIdSucursal());
            ps.setDate(3, a.getFechaIngreso());
            ps.setTime(4, a.getHoraIngreso());
            ps.setInt(5, a.getIdAsistencia());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idAsistencia) throws SQLException {
        String sql = "DELETE FROM Asistencia WHERE id_asistencia = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAsistencia);
            return ps.executeUpdate() > 0;
        }
    }

    // Métodos para (CRUD) DAOs

    @Override
    public boolean actualizar(Asistencia original, Asistencia cambios)
                              throws SQLException {
        cambios.setIdAsistencia(original.getIdAsistencia());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Asistencia registro) throws SQLException {
        return eliminar(registro.getIdAsistencia());
    }
}
