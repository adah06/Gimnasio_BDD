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
import mx.gym.gimnasio.modelo.beans.clases.Disciplina;

/**
 *
 * @author hilce
 */
public class DisciplinaDAO implements CruDAOS<Disciplina> {
    public List<Disciplina> obtenerTodos() throws SQLException {
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT id_disciplina, nombre FROM Disciplina ORDER BY"
                   + "id_disciplina";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Disciplina(rs.getInt("id_disciplina"),
                                         rs.getString("nombre")));
            }
        }
        return lista;
    }

    public boolean insertar(Disciplina d) throws SQLException {
        String sql = "INSERT INTO Disciplina (nombre) VALUES (?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getNombre());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Disciplina d) throws SQLException {
        String sql = "UPDATE Disciplina SET nombre = ? WHERE id_disciplina = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, d.getNombre());
            ps.setInt(2, d.getIdDisciplina());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idDisciplina) throws SQLException {
        String sql = "DELETE FROM Disciplina WHERE id_disciplina = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idDisciplina);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CruDAOS -----

    @Override
    public boolean actualizar(Disciplina original, Disciplina cambios)
                              throws SQLException {
        cambios.setIdDisciplina(original.getIdDisciplina());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Disciplina registro) throws SQLException {
        return eliminar(registro.getIdDisciplina());
    }
}
