package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.instalaciones.DisponibilidadInstructor;

/**
 * Acceso a la tabla Disponibilidad_Instructor (antes estaba dentro de HorarioOperativoDAO).
 *
 * @author hilce
 */
public class DisponibilidadInstructorDAO implements CruDAOS<DisponibilidadInstructor> {

    @Override
    public List<DisponibilidadInstructor> obtenerTodos() throws SQLException {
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

    @Override
    public boolean insertar(DisponibilidadInstructor d) throws SQLException {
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

    public boolean actualizar(DisponibilidadInstructor d) throws SQLException {
        String sql = "UPDATE Disponibilidad_Instructor SET id_instructor = ?, id_disciplina = ?, id_horario_semanal = ?, disponible = ? WHERE id_disp_instructor = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, d.getIdInstructor());
            ps.setInt(2, d.getIdDisciplina());
            ps.setInt(3, d.getIdHorarioSemanal());
            ps.setBoolean(4, d.isDisponible());
            ps.setInt(5, d.getIdDispInstructor());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM Disponibilidad_Instructor WHERE id_disp_instructor = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(DisponibilidadInstructor original, DisponibilidadInstructor cambios) throws SQLException {
        cambios.setIdDispInstructor(original.getIdDispInstructor());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(DisponibilidadInstructor registro) throws SQLException {
        return eliminar(registro.getIdDispInstructor());
    }
}
