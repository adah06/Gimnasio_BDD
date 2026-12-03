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
import mx.gym.gimnasio.modelo.beans.clases.InstructorDisciplina;

/**
 *
 * @author hilce
 */
public class InstructorDisciplinaDAO implements CrudDAO<InstructorDisciplina> {
    public List<InstructorDisciplina> obtenerTodos() throws SQLException {
        List<InstructorDisciplina> lista = new ArrayList<>();
        String sql = "SELECT id.id_instructor, i.nombre_completo AS nombre_instructor, "
                   + "id.id_disciplina, d.nombre AS nombre_disciplina "
                   + "FROM Instructor_Disciplina id "
                   + "INNER JOIN Instructor i ON id.id_instructor = i.id_instructor "
                   + "INNER JOIN Disciplina d ON id.id_disciplina = d.id_disciplina "
                   + "ORDER BY i.nombre_completo, d.nombre";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                InstructorDisciplina item = new InstructorDisciplina(
                    rs.getInt("id_instructor"),
                    rs.getInt("id_disciplina")
                );
                item.setNombreInstructor(rs.getString("nombre_instructor"));
                item.setNombreDisciplina(rs.getString("nombre_disciplina"));
                lista.add(item);
            }
        }
        return lista;
    }

    public boolean insertar(InstructorDisciplina item) throws SQLException {
        String sql = "INSERT INTO Instructor_Disciplina (id_instructor, id_disciplina) VALUES (?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getIdInstructor());
            ps.setInt(2, item.getIdDisciplina());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idInstructor, int idDisciplina) throws SQLException {
        String sql = "DELETE FROM Instructor_Disciplina WHERE id_instructor = ? AND id_disciplina = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInstructor);
            ps.setInt(2, idDisciplina);
            return ps.executeUpdate() > 0;
        }
    }

    /** Cambia la disciplina o el instructor de una asignación (llave compuesta). */
    @Override
    public boolean actualizar(InstructorDisciplina original, InstructorDisciplina nuevo) throws SQLException {
        String sql = "UPDATE Instructor_Disciplina SET id_instructor = ?, id_disciplina = ? WHERE id_instructor = ? AND id_disciplina = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevo.getIdInstructor());
            ps.setInt(2, nuevo.getIdDisciplina());
            ps.setInt(3, original.getIdInstructor());
            ps.setInt(4, original.getIdDisciplina());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(InstructorDisciplina registro) throws SQLException {
        return eliminar(registro.getIdInstructor(), registro.getIdDisciplina());
    }
}
