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
import mx.gym.gimnasio.modelo.beans.socios.ContactoEmergencia;

/**
 *
 * @author hilce
 */
public class ContactoEmergenciaDAO implements CruDAOS<ContactoEmergencia> {
    public List<ContactoEmergencia> obtenerTodos() throws SQLException {
        List<ContactoEmergencia> lista = new ArrayList<>();
        String sql = "SELECT id_socio, telefono, nombre FROM"
                   + "Contacto_Emergencia ORDER BY id_socio, nombre";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new ContactoEmergencia(
                    rs.getInt("id_socio"),
                    rs.getString("telefono"),
                    rs.getString("nombre")
                ));
            }
        }
        return lista;
    }

    public List<ContactoEmergencia> obtenerPorSocio(int idSocio) throws SQLException {
        List<ContactoEmergencia> lista = new ArrayList<>();
        String sql = "SELECT id_socio, telefono, nombre FROM"
                   + "Contacto_Emergencia WHERE id_socio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new ContactoEmergencia(
                        rs.getInt("id_socio"),
                        rs.getString("telefono"),
                        rs.getString("nombre")
                    ));
                }
            }
        }
        return lista;
    }

    public int contarContactosSocio(int idSocio) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Contacto_Emergencia WHERE id_socio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }

    public boolean insertar(ContactoEmergencia c) throws SQLException {
        if (contarContactosSocio(c.getIdSocio()) >= 3) {
            throw new SQLException("Regla de negocio: Un socio no puede"
                                 + "tener mas de 3 contactos de emergencia.");
        }
        String sql = "INSERT INTO Contacto_Emergencia"
                   + "(id_socio, telefono, nombre) VALUES (?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getIdSocio());
            ps.setString(2, c.getTelefono());
            ps.setString(3, c.getNombre());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(int idSocio, String telefonoOriginal,
                              ContactoEmergencia nuevo) throws SQLException {
        String sql = "UPDATE Contacto_Emergencia SET telefono = ?,"
                   + "nombre = ? WHERE id_socio = ? AND telefono = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevo.getTelefono());
            ps.setString(2, nuevo.getNombre());
            ps.setInt(3, idSocio);
            ps.setString(4, telefonoOriginal);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idSocio, String telefono) throws SQLException {
        if (contarContactosSocio(idSocio) <= 1) {
            throw new SQLException("Regla de negocio: Todo socio debe"
                            + "conservar al menos 1 contacto de emergencia.");
        }
        String sql = "DELETE FROM Contacto_Emergencia WHERE id_socio = ? AND"
                   + "telefono = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);
            ps.setString(2, telefono);
            return ps.executeUpdate() > 0;
        }
    }

     // Métodos para (CRUD) DAOs

    @Override
    public boolean actualizar(ContactoEmergencia original,
                              ContactoEmergencia cambios) throws SQLException {
        return actualizar(original.getIdSocio(), original.getTelefono(), cambios);
    }

    @Override
    public boolean eliminar(ContactoEmergencia registro) throws SQLException {
        return eliminar(registro.getIdSocio(), registro.getTelefono());
    }
}
