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

/**
 * Acceso a la tabla Horario_MayorAfluencia (antes estaba dentro de HorarioOperativoDAO).
 *
 * @author hilce
 */
public class HorarioMayorAfluenciaDAO implements CruDAOS<HorarioMayorAfluencia> {

    @Override
    public List<HorarioMayorAfluencia> obtenerTodos() throws SQLException {
        List<HorarioMayorAfluencia> lista = new ArrayList<>();
        String sql = "SELECT a.id_mayor_afluencia, a.id_horario_semanal, a.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS suc, "
                   + "a.fecha, a.nivel_afluencia, a.asistencias_promedio, a.observaciones "
                   + "FROM Horario_MayorAfluencia a INNER JOIN Sucursales s ON a.id_sucursal = s.id_sucursal ORDER BY a.id_mayor_afluencia";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int prom = rs.getInt("asistencias_promedio");
                Integer promedio = rs.wasNull() ? null : prom; // wasNull justo después de leer la columna
                HorarioMayorAfluencia item = new HorarioMayorAfluencia(
                    rs.getInt("id_mayor_afluencia"), rs.getInt("id_horario_semanal"), rs.getInt("id_sucursal"),
                    rs.getDate("fecha"), rs.getString("nivel_afluencia"),
                    promedio, rs.getString("observaciones")
                );
                item.setNombreSucursal(rs.getString("suc"));
                lista.add(item);
            }
        }
        return lista;
    }

    @Override
    public boolean insertar(HorarioMayorAfluencia a) throws SQLException {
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

    public boolean actualizar(HorarioMayorAfluencia a) throws SQLException {
        String sql = "UPDATE Horario_MayorAfluencia SET id_horario_semanal = ?, id_sucursal = ?, fecha = ?, nivel_afluencia = ?, asistencias_promedio = ?, observaciones = ? WHERE id_mayor_afluencia = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getIdHorarioSemanal());
            ps.setInt(2, a.getIdSucursal());
            ps.setDate(3, a.getFecha());
            ps.setString(4, a.getNivelAfluencia());
            if (a.getAsistenciasPromedio() == null) ps.setNull(5, Types.INTEGER); else ps.setInt(5, a.getAsistenciasPromedio());
            ps.setString(6, a.getObservaciones());
            ps.setInt(7, a.getIdMayorAfluencia());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Horario_MayorAfluencia WHERE id_mayor_afluencia = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(HorarioMayorAfluencia original, HorarioMayorAfluencia cambios) throws SQLException {
        cambios.setIdMayorAfluencia(original.getIdMayorAfluencia());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(HorarioMayorAfluencia registro) throws SQLException {
        return eliminar(registro.getIdMayorAfluencia());
    }
}
