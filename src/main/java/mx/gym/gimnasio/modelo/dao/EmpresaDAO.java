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
import mx.gym.gimnasio.modelo.beans.instalaciones.Empresa;

/**
 *
 * @author hilce
 */
public class EmpresaDAO implements CrudDAO<Empresa> {
    public List<Empresa> obtenerTodos() throws SQLException {
        List<Empresa> lista = new ArrayList<>();
        String sql = "SELECT id_empresa, nombre, `año_inicio` FROM Empresa ORDER BY id_empresa";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Empresa(rs.getInt("id_empresa"), rs.getString("nombre"), rs.getInt("año_inicio")));
            }
        }
        return lista;
    }

    public boolean insertar(Empresa e) throws SQLException {
        String sql = "INSERT INTO Empresa (nombre, `año_inicio`) VALUES (?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setInt(2, e.getAnioInicio());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Empresa e) throws SQLException {
        String sql = "UPDATE Empresa SET nombre = ?, `año_inicio` = ? WHERE id_empresa = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setInt(2, e.getAnioInicio());
            ps.setInt(3, e.getIdEmpresa());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idEmpresa) throws SQLException {
        String sql = "DELETE FROM Empresa WHERE id_empresa = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEmpresa);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Empresa original, Empresa cambios) throws SQLException {
        cambios.setIdEmpresa(original.getIdEmpresa());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Empresa registro) throws SQLException {
        return eliminar(registro.getIdEmpresa());
    }
}
