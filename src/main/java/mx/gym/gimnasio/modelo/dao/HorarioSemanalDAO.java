package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.clases.HorarioSemanal;

/**
 * Acceso a la tabla Horario_Semanal (antes estaba dentro de HorarioOperativoDAO).
 *
 * @author hilce
 */
public class HorarioSemanalDAO implements CruDAOS<HorarioSemanal> {

    @Override
    public List<HorarioSemanal> obtenerTodos() throws SQLException {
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
                Integer clase = rs.wasNull() ? null : idClase; // wasNull justo después de leer la columna
                HorarioSemanal hs = new HorarioSemanal(
                    rs.getInt("id_horario_semanal"), rs.getInt("id_sucursal"),
                    clase, rs.getInt("id_instructor"),
                    rs.getString("dia_semana"), rs.getTime("hora_inicio"), rs.getTime("hora_fin")
                );
                hs.setNombreSucursal(rs.getString("suc"));
                hs.setNombreInstructor(rs.getString("inst"));
                lista.add(hs);
            }
        }
        return lista;
    }

    @Override
    public boolean insertar(HorarioSemanal h) throws SQLException {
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

    public boolean actualizar(HorarioSemanal h) throws SQLException {
        String sql = "UPDATE Horario_Semanal SET id_sucursal = ?, id_clase = ?, id_instructor = ?, dia_semana = ?, hora_inicio = ?, hora_fin = ? WHERE id_horario_semanal = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, h.getIdSucursal());
            if (h.getIdClase() == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, h.getIdClase());
            ps.setInt(3, h.getIdInstructor());
            ps.setString(4, h.getDiaSemana());
            ps.setTime(5, h.getHoraInicio());
            ps.setTime(6, h.getHoraFin());
            ps.setInt(7, h.getIdHorarioSemanal());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Horario_Semanal WHERE id_horario_semanal = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(HorarioSemanal original, HorarioSemanal cambios) throws SQLException {
        cambios.setIdHorarioSemanal(original.getIdHorarioSemanal());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(HorarioSemanal registro) throws SQLException {
        return eliminar(registro.getIdHorarioSemanal());
    }
}
