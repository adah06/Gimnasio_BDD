/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.modelo.beans.instalaciones.Maquina;

/**
 *
 * @author hilce
 */
public class MaquinaDAO implements CrudDAO<Maquina> {
    public List<Maquina> obtenerTodos() throws SQLException {
        List<Maquina> lista = new ArrayList<>();
        String sql = "SELECT m.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS nombre_sucursal, "
                   + "m.num_inventario, m.tipo, m.marca, m.fecha_adquisicion, m.estado, m.fecha_ultimo_mantenimiento "
                   + "FROM Maquina m INNER JOIN Sucursales s ON m.id_sucursal = s.id_sucursal "
                   + "ORDER BY m.id_sucursal, m.num_inventario";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Maquina mq = new Maquina(
                    rs.getInt("id_sucursal"),
                    rs.getInt("num_inventario"),
                    rs.getString("tipo"),
                    rs.getString("marca"),
                    rs.getDate("fecha_adquisicion"),
                    rs.getString("estado"),
                    rs.getDate("fecha_ultimo_mantenimiento")
                );
                mq.setNombreSucursal(rs.getString("nombre_sucursal"));
                lista.add(mq);
            }
        }
        return lista;
    }

    public boolean insertar(Maquina m) throws SQLException {
        String sql = "INSERT INTO Maquina (id_sucursal, num_inventario, tipo, marca, fecha_adquisicion, estado, fecha_ultimo_mantenimiento) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getIdSucursal());
            ps.setInt(2, m.getNumInventario());
            ps.setString(3, m.getTipo());
            ps.setString(4, m.getMarca());
            ps.setDate(5, m.getFechaAdquisicion());
            ps.setString(6, m.getEstado());
            if (m.getFechaUltimoMantenimiento() == null) ps.setNull(7, Types.DATE);
            else ps.setDate(7, m.getFechaUltimoMantenimiento());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Maquina m) throws SQLException {
        String sql = "UPDATE Maquina SET tipo = ?, marca = ?, fecha_adquisicion = ?, estado = ?, fecha_ultimo_mantenimiento = ? WHERE id_sucursal = ? AND num_inventario = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getTipo());
            ps.setString(2, m.getMarca());
            ps.setDate(3, m.getFechaAdquisicion());
            ps.setString(4, m.getEstado());
            if (m.getFechaUltimoMantenimiento() == null) ps.setNull(5, Types.DATE);
            else ps.setDate(5, m.getFechaUltimoMantenimiento());
            ps.setInt(6, m.getIdSucursal());
            ps.setInt(7, m.getNumInventario());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idSucursal, int numInventario) throws SQLException {
        String sql = "DELETE FROM Maquina WHERE id_sucursal = ? AND num_inventario = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ps.setInt(2, numInventario);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO (llave: id_sucursal + num_inventario) -----

    @Override
    public boolean actualizar(Maquina original, Maquina cambios) throws SQLException {
        // la llave no se cambia: el UPDATE usa la sucursal y el número originales
        cambios.setIdSucursal(original.getIdSucursal());
        cambios.setNumInventario(original.getNumInventario());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Maquina registro) throws SQLException {
        return eliminar(registro.getIdSucursal(), registro.getNumInventario());
    }
}
