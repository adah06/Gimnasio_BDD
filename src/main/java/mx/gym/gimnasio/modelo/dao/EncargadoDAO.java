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
import mx.gym.gimnasio.modelo.beans.instalaciones.Encargado;

/**
 *
 * @author hilce
 */
public class EncargadoDAO implements CrudDAO<Encargado> {
    public List<Encargado> obtenerTodos() throws SQLException {
        List<Encargado> lista = new ArrayList<>();
        String sql = "SELECT e.id_encargado, e.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS nombre_sucursal, "
                   + "e.nombre_completo, e.datos_contacto "
                   + "FROM Encargado e INNER JOIN Sucursales s ON e.id_sucursal = s.id_sucursal ORDER BY e.id_encargado";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Encargado enc = new Encargado(
                    rs.getInt("id_encargado"),
                    rs.getInt("id_sucursal"),
                    rs.getString("nombre_completo"),
                    rs.getString("datos_contacto")
                );
                enc.setNombreSucursal(rs.getString("nombre_sucursal"));
                lista.add(enc);
            }
        }
        return lista;
    }

    public boolean insertar(Encargado e) throws SQLException {
        String sql = "INSERT INTO Encargado (id_sucursal, nombre_completo, datos_contacto) VALUES (?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getIdSucursal());
            ps.setString(2, e.getNombreCompleto());
            ps.setString(3, e.getDatosContacto());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Encargado e) throws SQLException {
        String sql = "UPDATE Encargado SET id_sucursal = ?, nombre_completo = ?, datos_contacto = ? WHERE id_encargado = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getIdSucursal());
            ps.setString(2, e.getNombreCompleto());
            ps.setString(3, e.getDatosContacto());
            ps.setInt(4, e.getIdEncargado());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idEncargado) throws SQLException {
        String sql = "DELETE FROM Encargado WHERE id_encargado = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEncargado);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Encargado original, Encargado cambios) throws SQLException {
        cambios.setIdEncargado(original.getIdEncargado());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Encargado registro) throws SQLException {
        return eliminar(registro.getIdEncargado());
    }
}
