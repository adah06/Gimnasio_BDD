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
import mx.gym.gimnasio.modelo.beans.membresias.Plan;

/**
 *
 * @author hilce
 */
public class PlanDAO implements CrudDAO<Plan> {
    public List<Plan> obtenerTodos() throws SQLException {
        List<Plan> lista = new ArrayList<>();
        String sql = "SELECT p.id_catalogoPlanes, p.id_plan_base, pb.nombre AS nombre_base, p.nombre, p.duracion_dias, p.precio "
                   + "FROM Catalogo_Planes p LEFT JOIN Catalogo_Planes pb ON p.id_plan_base = pb.id_catalogoPlanes "
                   + "ORDER BY p.id_catalogoPlanes";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Plan p = new Plan(
                    rs.getInt("id_catalogoPlanes"),
                    rs.getString("nombre"),
                    rs.getInt("duracion_dias"),
                    rs.getDouble("precio")
                );
                int base = rs.getInt("id_plan_base");
                p.setIdPlanBase(rs.wasNull() ? null : base);
                p.setNombrePlanBase(rs.getString("nombre_base"));
                lista.add(p);
            }
        }
        return lista;
    }

    public boolean insertar(Plan p) throws SQLException {
        String sql = "INSERT INTO Catalogo_Planes (id_plan_base, nombre, duracion_dias, precio) VALUES (?, ?, ?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (p.getIdPlanBase() == null) ps.setNull(1, Types.INTEGER);
            else ps.setInt(1, p.getIdPlanBase());
            ps.setString(2, p.getNombre());
            ps.setInt(3, p.getDuracionDias());
            ps.setDouble(4, p.getPrecio());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean actualizar(Plan p) throws SQLException {
        String sql = "UPDATE Catalogo_Planes SET id_plan_base = ?, nombre = ?, duracion_dias = ?, precio = ? WHERE id_catalogoPlanes = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (p.getIdPlanBase() == null) ps.setNull(1, Types.INTEGER);
            else ps.setInt(1, p.getIdPlanBase());
            ps.setString(2, p.getNombre());
            ps.setInt(3, p.getDuracionDias());
            ps.setDouble(4, p.getPrecio());
            ps.setInt(5, p.getIdPlan());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idCatalogoPlanes) throws SQLException {
        String sql = "DELETE FROM Catalogo_Planes WHERE id_catalogoPlanes = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCatalogoPlanes);
            return ps.executeUpdate() > 0;
        }
    }

    // ----- Métodos de la interfaz CrudDAO -----

    @Override
    public boolean actualizar(Plan original, Plan cambios) throws SQLException {
        cambios.setIdPlan(original.getIdPlan());
        return actualizar(cambios);
    }

    @Override
    public boolean eliminar(Plan registro) throws SQLException {
        return eliminar(registro.getIdPlan());
    }
}
