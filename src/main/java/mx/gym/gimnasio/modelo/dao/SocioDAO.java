/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.socios.Socio;

/**
 *
 * @author hilce
 */
public class SocioDAO implements CrudDAO<Socio> {
    public List<Socio> obtenerTodos() throws SQLException {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT id_socio, nombre_completo, fecha_nacimiento, calle, colonia, ciudad, codigo_postal, correo_electronico FROM Socio ORDER BY id_socio";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Socio(
                    rs.getInt("id_socio"),
                    rs.getString("nombre_completo"),
                    rs.getDate("fecha_nacimiento"),
                    rs.getString("calle"),
                    rs.getString("colonia"),
                    rs.getString("ciudad"),
                    rs.getString("codigo_postal"),
                    rs.getString("correo_electronico")
                ));
            }
        }
        return lista;
    }

    @Override
    public boolean insertar(Socio s) throws SQLException {
        String sql = "INSERT INTO Socio (nombre_completo, fecha_nacimiento, calle, colonia, ciudad, codigo_postal, correo_electronico) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getNombreCompleto());
            ps.setDate(2, s.getFechaNacimiento());
            ps.setString(3, s.getCalle());
            ps.setString(4, s.getColonia());
            ps.setString(5, s.getCiudad());
            ps.setString(6, s.getCodigoPostal());
            ps.setString(7, s.getCorreoElectronico());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    s.setIdSocio(rs.getInt(1)); // el id generado queda en el bean
                    return true;
                }
            }
        }
        return false;
    }

    public boolean actualizar(Socio s) throws SQLException {
        String sql = "UPDATE Socio SET nombre_completo = ?, fecha_nacimiento = ?, calle = ?, colonia = ?, ciudad = ?, codigo_postal = ?, correo_electronico = ? WHERE id_socio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNombreCompleto());
            ps.setDate(2, s.getFechaNacimiento());
            ps.setString(3, s.getCalle());
            ps.setString(4, s.getColonia());
            ps.setString(5, s.getCiudad());
            ps.setString(6, s.getCodigoPostal());
            ps.setString(7, s.getCorreoElectronico());
            ps.setInt(8, s.getIdSocio());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idSocio) throws SQLException {
        String sql = "DELETE FROM Socio WHERE id_socio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Socio original, Socio cambios) throws SQLException {
        cambios.setIdSocio(original.getIdSocio());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Socio registro) throws SQLException {
        return eliminar(registro.getIdSocio());
    }
}
