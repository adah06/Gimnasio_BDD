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
import mx.gym.gimnasio.modelo.beans.clases.Clase;

/**
 *
 * @author hilce
 */
public class ClaseDAO implements CruDAOS<Clase> {
    public List<Clase> obtenerTodos() throws SQLException {
        List<Clase> lista = new ArrayList<>();
        String sql = "SELECT c.id_clase, c.id_sucursal, CONCAT"
                   + " (s.colonia,', ', s.ciudad) AS nombre_sucursal, "
                   + " c.id_disciplina, d.nombre AS nombre_disciplina,"
                   + " c.id_instructor, i.nombre_completo AS nombre_instructor, "
                   + " c.dia_semana, c.hora_inicio, c.hora_fin, c.cupo_maximo "
                   + " FROM Clase c "
                   + " INNER JOIN Sucursales s ON c.id_sucursal = s.id_sucursal "
                   + " INNER JOIN Disciplina d ON c.id_disciplina = d.id_disciplina "
                   + "INNER JOIN Instructor i ON "
                   + "c.id_instructor = i.id_instructor ORDER BY c.id_clase";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Clase c = new Clase(
                    rs.getInt("id_clase"), rs.getInt("id_sucursal"),
                    rs.getInt("id_disciplina"), rs.getInt("id_instructor"),
                    rs.getString("dia_semana"), rs.getTime("hora_inicio"),
                    rs.getTime("hora_fin"), rs.getInt("cupo_maximo")
                );
                c.setNombreSucursal(rs.getString("nombre_sucursal"));
                c.setNombreDisciplina(rs.getString("nombre_disciplina"));
                c.setNombreInstructor(rs.getString("nombre_instructor"));
                lista.add(c);
            }
        }
        return lista;
    }

    public boolean insertar(Clase c) throws SQLException {
        String sql = "INSERT INTO Clase (id_sucursal, id_disciplina,"
                   + "id_instructor, dia_semana, hora_inicio, hora_fin,"
                   + "cupo_maximo) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdSucursal());
            ps.setInt(2, c.getIdDisciplina());
            ps.setInt(3, c.getIdInstructor());
            ps.setString(4, c.getDiaSemana());
            ps.setTime(5, c.getHoraInicio());
            ps.setTime(6, c.getHoraFin());
            ps.setInt(7, c.getCupoMaximo());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Clase c) throws SQLException {
        String sql = "UPDATE Clase SET id_sucursal = ?, id_disciplina = ?,"
                   + "id_instructor = ?, dia_semana = ?, hora_inicio = ?,"
                   + "hora_fin = ?, cupo_maximo = ? WHERE id_clase = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdSucursal());
            ps.setInt(2, c.getIdDisciplina());
            ps.setInt(3, c.getIdInstructor());
            ps.setString(4, c.getDiaSemana());
            ps.setTime(5, c.getHoraInicio());
            ps.setTime(6, c.getHoraFin());
            ps.setInt(7, c.getCupoMaximo());
            ps.setInt(8, c.getIdClase());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idClase) throws SQLException {
        String sql = "DELETE FROM Clase WHERE id_clase = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idClase);
            return ps.executeUpdate() > 0;
        }
    }

     // Métodos para (CRUD) DAOs

    @Override
    public boolean actualizar(Clase original, Clase cambios) throws SQLException {
        cambios.setIdClase(original.getIdClase());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Clase registro) throws SQLException {
        return eliminar(registro.getIdClase());
    }
}
