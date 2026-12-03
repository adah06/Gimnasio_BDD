/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.clases.HorarioMayorAfluencia;
import mx.gym.gimnasio.modelo.beans.clases.HorarioSemanal;
import mx.gym.gimnasio.modelo.beans.instalaciones.DisponibilidadEquipo;
import mx.gym.gimnasio.modelo.beans.instalaciones.DisponibilidadInstructor;

/**
 *
 * @author hilce
 */
public class HorarioOperativoDAO {
    // --- METODO PARA HORARIO SEMANAL ---
    public List<HorarioSemanal> obtenerHorarios() throws SQLException {
        List<HorarioSemanal> lista = new ArrayList<>();
        String sql = "SELECT h.id_horario_semanal, h.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS suc, "
                   + "h.id_clase, h.id_instructor, i.nombre_completo AS inst, h.dia_semana, h.hora_inicio, h.hora_fin "
                   + "FROM Horario_Semanal h "
                   + "INNER JOIN Sucursales s ON h.id_sucursal = s.id_sucursal "
                   + "INNER JOIN Instructor i ON h.id_instructor = i.id_instructor ORDER BY h.id_horario_semanal";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int idClase = rs.getInt("id_clase");
                HorarioSemanal hs = new HorarioSemanal(
                    rs.getInt("id_horario_semanal"), rs.getInt("id_sucursal"),
                    rs.wasNull() ? null : idClase, rs.getInt("id_instructor"),
                    rs.getString("dia_semana"), rs.getTime("hora_inicio"), rs.getTime("hora_fin")
                );
                hs.setNombreSucursal(rs.getString("suc"));
                hs.setNombreInstructor(rs.getString("inst"));
                lista.add(hs);
            }
        }
        return lista;
    }

    public boolean insertarHorario(HorarioSemanal h) throws SQLException {
        String sql = "INSERT INTO Horario_Semanal (id_sucursal, id_clase, id_instructor, dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, h.getIdSucursal());
            if (h.getIdClase() == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, h.getIdClase());
            ps.setInt(3, h.getIdInstructor());
            ps.setString(4, h.getDiaSemana());
            ps.setTime(5, h.getHoraInicio());
            ps.setTime(6, h.getHoraFin());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarHorario(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Horario_Semanal WHERE id_horario_semanal = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // --- METODO PARA HORARIO MAYOR AFLUENCIA ---
    public List<HorarioMayorAfluencia> obtenerAfluencias() throws SQLException {
        List<HorarioMayorAfluencia> lista = new ArrayList<>();
        String sql = "SELECT a.id_mayor_afluencia, a.id_horario_semanal, a.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS suc, "
                   + "a.fecha, a.nivel_afluencia, a.asistencias_promedio, a.observaciones "
                   + "FROM Horario_MayorAfluencia a INNER JOIN Sucursales s ON a.id_sucursal = s.id_sucursal ORDER BY a.id_mayor_afluencia";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int prom = rs.getInt("asistencias_promedio");
                HorarioMayorAfluencia item = new HorarioMayorAfluencia(
                    rs.getInt("id_mayor_afluencia"), rs.getInt("id_horario_semanal"), rs.getInt("id_sucursal"),
                    rs.getDate("fecha"), rs.getString("nivel_afluencia"),
                    rs.wasNull() ? null : prom, rs.getString("observaciones")
                );
                item.setNombreSucursal(rs.getString("suc"));
                lista.add(item);
            }
        }
        return lista;
    }

    public boolean insertarAfluencia(HorarioMayorAfluencia a) throws SQLException {
        String sql = "INSERT INTO Horario_MayorAfluencia (id_horario_semanal, id_sucursal, fecha, nivel_afluencia, asistencias_promedio, observaciones) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdHorarioSemanal());
            ps.setInt(2, a.getIdSucursal());
            ps.setDate(3, a.getFecha());
            ps.setString(4, a.getNivelAfluencia());
            if (a.getAsistenciasPromedio() == null) ps.setNull(5, Types.INTEGER); else ps.setInt(5, a.getAsistenciasPromedio());
            ps.setString(6, a.getObservaciones());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarAfluencia(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Horario_MayorAfluencia WHERE id_mayor_afluencia = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // --- METODO PARA DISPONIBILIDAD EQUIPO ---
    public List<DisponibilidadEquipo> obtenerDispEquipo() throws SQLException {
        List<DisponibilidadEquipo> lista = new ArrayList<>();
        String sql = "SELECT d.id_disp_equipo, d.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS suc, d.num_inventario, "
                   + "d.dia_semana, d.hora_inicio, d.hora_fin, d.cantidad_total, d.cantidad_ocupada "
                   + "FROM Disponibilidad_Equipo d INNER JOIN Sucursales s ON d.id_sucursal = s.id_sucursal ORDER BY d.id_disp_equipo";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DisponibilidadEquipo item = new DisponibilidadEquipo(
                    rs.getInt("id_disp_equipo"), rs.getInt("id_sucursal"), rs.getInt("num_inventario"),
                    rs.getString("dia_semana"), rs.getTime("hora_inicio"), rs.getTime("hora_fin"),
                    rs.getInt("cantidad_total"), rs.getInt("cantidad_ocupada")
                );
                item.setNombreSucursal(rs.getString("suc"));
                lista.add(item);
            }
        }
        return lista;
    }

    public boolean insertarDispEquipo(DisponibilidadEquipo d) throws SQLException {
        String sql = "INSERT INTO Disponibilidad_Equipo (id_sucursal, num_inventario, dia_semana, hora_inicio, hora_fin, cantidad_total, cantidad_ocupada) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdSucursal());
            ps.setInt(2, d.getNumInventario());
            ps.setString(3, d.getDiaSemana());
            ps.setTime(4, d.getHoraInicio());
            ps.setTime(5, d.getHoraFin());
            ps.setInt(6, d.getCantidadTotal());
            ps.setInt(7, d.getCantidadOcupada());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarDispEquipo(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Disponibilidad_Equipo WHERE id_disp_equipo = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // --- METODO PARA DISPONIBILIDAD INSTRUCTOR ---
    public List<DisponibilidadInstructor> obtenerDispInstructor() throws SQLException {
        List<DisponibilidadInstructor> lista = new ArrayList<>();
        String sql = "SELECT di.id_disp_instructor, di.id_instructor, i.nombre_completo AS inst, "
                   + "di.id_disciplina, d.nombre AS disc, di.id_horario_semanal, di.disponible "
                   + "FROM Disponibilidad_Instructor di "
                   + "INNER JOIN Instructor i ON di.id_instructor = i.id_instructor "
                   + "INNER JOIN Disciplina d ON di.id_disciplina = d.id_disciplina ORDER BY di.id_disp_instructor";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DisponibilidadInstructor item = new DisponibilidadInstructor(
                    rs.getInt("id_disp_instructor"), rs.getInt("id_instructor"),
                    rs.getInt("id_disciplina"), rs.getInt("id_horario_semanal"), rs.getBoolean("disponible")
                );
                item.setNombreInstructor(rs.getString("inst"));
                item.setNombreDisciplina(rs.getString("disc"));
                lista.add(item);
            }
        }
        return lista;
    }

    public boolean insertarDispInstructor(DisponibilidadInstructor d) throws SQLException {
        String sql = "INSERT INTO Disponibilidad_Instructor (id_instructor, id_disciplina, id_horario_semanal, disponible) VALUES (?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdInstructor());
            ps.setInt(2, d.getIdDisciplina());
            ps.setInt(3, d.getIdHorarioSemanal());
            ps.setBoolean(4, d.isDisponible());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarDispInstructor(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Disponibilidad_Instructor WHERE id_disp_instructor = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
