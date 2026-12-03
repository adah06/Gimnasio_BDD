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
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;

/**
 *
 * @author hilce
 */
public class SucursalDAO implements CrudDAO<Sucursal> {
    public List<Sucursal> obtenerTodos() throws SQLException {
        List<Sucursal> lista = new ArrayList<>();
        String sql = "SELECT s.id_sucursal, s.id_empresa, e.nombre AS nombre_empresa, s.calle, s.colonia, "
                   + "s.ciudad, s.codigo_postal, s.telefono, s.horario_atencion "
                   + "FROM Sucursales s INNER JOIN Empresa e ON s.id_empresa = e.id_empresa ORDER BY s.id_sucursal";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sucursal s = new Sucursal();
                s.setIdSucursal(rs.getInt("id_sucursal"));
                s.setIdEmpresa(rs.getInt("id_empresa"));
                s.setNombreEmpresa(rs.getString("nombre_empresa"));
                s.setCalle(rs.getString("calle"));
                s.setColonia(rs.getString("colonia"));
                s.setCiudad(rs.getString("ciudad"));
                s.setCodigoPostal(rs.getString("codigo_postal"));
                s.setTelefono(rs.getString("telefono"));
                s.setHorarioAtencion(rs.getString("horario_atencion"));
                lista.add(s);
            }
        }
        return lista;
    }

    public boolean insertar(Sucursal s) throws SQLException {
        String sql = "INSERT INTO Sucursales (id_empresa, calle, colonia, ciudad, codigo_postal, telefono, horario_atencion) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getIdEmpresa());
            ps.setString(2, s.getCalle());
            ps.setString(3, s.getColonia());
            ps.setString(4, s.getCiudad());
            ps.setString(5, s.getCodigoPostal());
            ps.setString(6, s.getTelefono());
            ps.setString(7, s.getHorarioAtencion());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Sucursal s) throws SQLException {
        String sql = "UPDATE Sucursales SET id_empresa = ?, calle = ?, colonia = ?, ciudad = ?, codigo_postal = ?, telefono = ?, horario_atencion = ? WHERE id_sucursal = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getIdEmpresa());
            ps.setString(2, s.getCalle());
            ps.setString(3, s.getColonia());
            ps.setString(4, s.getCiudad());
            ps.setString(5, s.getCodigoPostal());
            ps.setString(6, s.getTelefono());
            ps.setString(7, s.getHorarioAtencion());
            ps.setInt(8, s.getIdSucursal());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idSucursal) throws SQLException {
        String sql = "DELETE FROM Sucursales WHERE id_sucursal = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSucursal);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Sucursal original, Sucursal cambios) throws SQLException {
        cambios.setIdSucursal(original.getIdSucursal());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Sucursal registro) throws SQLException {
        return eliminar(registro.getIdSucursal());
    }
}
