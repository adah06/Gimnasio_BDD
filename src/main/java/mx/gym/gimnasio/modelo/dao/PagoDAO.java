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
import mx.gym.gimnasio.modelo.beans.membresias.Pago;

/**
 *
 * @author hilce
 */
public class PagoDAO implements CrudDAO<Pago> {
    public List<Pago> obtenerTodos() throws SQLException {
        List<Pago> lista = new ArrayList<>();
        String sql = "SELECT p.id_pago, p.id_socio, s.nombre_completo AS nombre_socio, p.id_membresia, "
                   + "p.id_empresa, e.nombre AS nombre_empresa, p.fecha_pago, p.monto, p.metodo_pago, p.periodo_cubierto "
                   + "FROM Pago p "
                   + "INNER JOIN Socio s ON p.id_socio = s.id_socio "
                   + "INNER JOIN Empresa e ON p.id_empresa = e.id_empresa ORDER BY p.id_pago";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Pago p = new Pago(
                    rs.getInt("id_pago"),
                    rs.getInt("id_socio"),
                    rs.getInt("id_membresia"),
                    rs.getDate("fecha_pago"),
                    rs.getDouble("monto"),
                    rs.getString("metodo_pago"),
                    rs.getString("periodo_cubierto")
                );
                p.setIdEmpresa(rs.getInt("id_empresa"));
                p.setNombreSocio(rs.getString("nombre_socio"));
                p.setNombreEmpresa(rs.getString("nombre_empresa"));
                lista.add(p);
            }
        }
        return lista;
    }

    public boolean insertar(Pago p) throws SQLException {
        String sql = "INSERT INTO Pago (id_socio, id_membresia, id_empresa, fecha_pago, monto, metodo_pago, periodo_cubierto) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdSocio());
            ps.setInt(2, p.getIdMembresia());
            ps.setInt(3, p.getIdEmpresa());
            ps.setDate(4, p.getFechaPago());
            ps.setDouble(5, p.getMonto());
            ps.setString(6, p.getMetodoPago());
            ps.setString(7, p.getPeriodoCubierto());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Pago p) throws SQLException {
        String sql = "UPDATE Pago SET id_socio = ?, id_membresia = ?, id_empresa = ?, fecha_pago = ?, monto = ?, metodo_pago = ?, periodo_cubierto = ? WHERE id_pago = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getIdSocio());
            ps.setInt(2, p.getIdMembresia());
            ps.setInt(3, p.getIdEmpresa());
            ps.setDate(4, p.getFechaPago());
            ps.setDouble(5, p.getMonto());
            ps.setString(6, p.getMetodoPago());
            ps.setString(7, p.getPeriodoCubierto());
            ps.setInt(8, p.getIdPago());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idPago) throws SQLException {
        String sql = "DELETE FROM Pago WHERE id_pago = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPago);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Pago original, Pago cambios) throws SQLException {
        cambios.setIdPago(original.getIdPago());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Pago registro) throws SQLException {
        return eliminar(registro.getIdPago());
    }
}
