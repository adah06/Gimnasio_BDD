package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.instalaciones.DisponibilidadEquipo;

/**
 * Acceso a la tabla Disponibilidad_Equipo (antes estaba dentro de HorarioOperativoDAO).
 *
 * @author hilce
 */
public class DisponibilidadEquipoDAO implements CruDAOS<DisponibilidadEquipo> {

    @Override
    public List<DisponibilidadEquipo> obtenerTodos() throws SQLException {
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

    @Override
    public boolean insertar(DisponibilidadEquipo d) throws SQLException {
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

    public boolean actualizar(DisponibilidadEquipo d) throws SQLException {
        String sql = "UPDATE Disponibilidad_Equipo SET id_sucursal = ?, num_inventario = ?, dia_semana = ?, hora_inicio = ?, hora_fin = ?, cantidad_total = ?, cantidad_ocupada = ? WHERE id_disp_equipo = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdSucursal());
            ps.setInt(2, d.getNumInventario());
            ps.setString(3, d.getDiaSemana());
            ps.setTime(4, d.getHoraInicio());
            ps.setTime(5, d.getHoraFin());
            ps.setInt(6, d.getCantidadTotal());
            ps.setInt(7, d.getCantidadOcupada());
            ps.setInt(8, d.getIdDispEquipo());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Disponibilidad_Equipo WHERE id_disp_equipo = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(DisponibilidadEquipo original, DisponibilidadEquipo cambios) throws SQLException {
        cambios.setIdDispEquipo(original.getIdDispEquipo());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(DisponibilidadEquipo registro) throws SQLException {
        return eliminar(registro.getIdDispEquipo());
    }
}
