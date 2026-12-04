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
import mx.gym.gimnasio.modelo.beans.membresias.PlanBeneficio;

/**
 *
 * @author hilce
 */
public class PlanBeneficioDAO implements CruDAOS<PlanBeneficio> {
    public List<PlanBeneficio> obtenerTodos() throws SQLException {
        List<PlanBeneficio> lista = new ArrayList<>();
        String sql = "SELECT pb.id_catalogoPlanes, p.nombre AS nombre_plan, pb.id_beneficio, b.nombre AS nombre_beneficio "
                   + "FROM Plan_Beneficio pb "
                   + "INNER JOIN Catalogo_Planes p ON pb.id_catalogoPlanes = p.id_catalogoPlanes "
                   + "INNER JOIN Beneficio b ON pb.id_beneficio = b.id_beneficio ORDER BY p.nombre, b.nombre";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PlanBeneficio pb = new PlanBeneficio(rs.getInt("id_catalogoPlanes"), rs.getInt("id_beneficio"));
                pb.setNombrePlan(rs.getString("nombre_plan"));
                pb.setNombreBeneficio(rs.getString("nombre_beneficio"));
                lista.add(pb);
            }
        }
        return lista;
    }

    public boolean insertar(PlanBeneficio pb) throws SQLException {
        String sql = "INSERT INTO Plan_Beneficio (id_catalogoPlanes, id_beneficio) VALUES (?, ?)";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pb.getIdPlan());
            ps.setInt(2, pb.getIdBeneficio());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idCatalogoPlanes, int idBeneficio) throws SQLException {
        String sql = "DELETE FROM Plan_Beneficio WHERE id_catalogoPlanes = ? AND id_beneficio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCatalogoPlanes);
            ps.setInt(2, idBeneficio);
            return ps.executeUpdate() > 0;
        }
    }

    /** Cambia el plan o el beneficio de una relación (llave compuesta). */
    @Override
    public boolean actualizar(PlanBeneficio original, PlanBeneficio nuevo) throws SQLException {
        String sql = "UPDATE Plan_Beneficio SET id_catalogoPlanes = ?, id_beneficio = ? WHERE id_catalogoPlanes = ? AND id_beneficio = ?";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nuevo.getIdPlan());
            ps.setInt(2, nuevo.getIdBeneficio());
            ps.setInt(3, original.getIdPlan());
            ps.setInt(4, original.getIdBeneficio());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(PlanBeneficio registro) throws SQLException {
        return eliminar(registro.getIdPlan(), registro.getIdBeneficio());
    }
}
