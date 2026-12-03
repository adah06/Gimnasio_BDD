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
import mx.gym.gimnasio.modelo.beans.instalaciones.SucursalCatalogo;

/**
 *
 * @author hilce
 */
public class SucursalCatalogoDAO implements CrudDAO<SucursalCatalogo> {
    public List<SucursalCatalogo> obtenerTodos() throws SQLException {
        List<SucursalCatalogo> lista = new ArrayList<>();
        String sql = "SELECT sc.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS nombre_sucursal, "
                   + "sc.id_catalogoPlanes, p.nombre AS nombre_plan "
                   + "FROM Sucursal_Catalogo sc "
                   + "INNER JOIN Sucursales s ON sc.id_sucursal = s.id_sucursal "
                   + "INNER JOIN Catalogo_Planes p ON sc.id_catalogoPlanes = p.id_catalogoPlanes "
                   + "ORDER BY s.id_sucursal, p.nombre";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                SucursalCatalogo item = new SucursalCatalogo(rs.getInt
        ("id_sucursal"), rs.getInt("id_catalogoPlanes"));
                item.setNombreSucursal(rs.getString("nombre_sucursal"));
                item.setNombrePlan(rs.getString("nombre_plan"));
                lista.add(item);
            }
        }
        return lista;
    }

    public boolean insertar(SucursalCatalogo sc) throws SQLException {
        String sql = "INSERT INTO Sucursal_Catalogo (id_sucursal, id_catalogoPlanes) VALUES (?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sc.getIdSucursal());
            ps.setInt(2, sc.getIdCatalogoPlanes());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idSucursal, int idCatalogoPlanes) throws SQLException {
        String sql = "DELETE FROM Sucursal_Catalogo WHERE id_sucursal = ? AND id_catalogoPlanes = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            ps.setInt(2, idCatalogoPlanes);
            return ps.executeUpdate() > 0;
        }
    }

    /** Cambia la sucursal o el plan de una relación (llave compuesta). */
    @Override
    public boolean actualizar(SucursalCatalogo original, SucursalCatalogo nuevo) throws SQLException {
        String sql = "UPDATE Sucursal_Catalogo SET id_sucursal = ?, id_catalogoPlanes = ? WHERE id_sucursal = ? AND id_catalogoPlanes = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevo.getIdSucursal());
            ps.setInt(2, nuevo.getIdCatalogoPlanes());
            ps.setInt(3, original.getIdSucursal());
            ps.setInt(4, original.getIdCatalogoPlanes());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(SucursalCatalogo registro) throws SQLException {
        return eliminar(registro.getIdSucursal(), registro.getIdCatalogoPlanes());
    }
}
