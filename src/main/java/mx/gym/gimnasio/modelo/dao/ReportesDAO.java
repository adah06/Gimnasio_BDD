/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;

/**
 *
 * @author hilce
 */
public class ReportesDAO {
    // Reporte 1: Para socios con membresia vencida a la fecha
    public List<Object[]> reporteSociosMembresiaVencida() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT s.id_socio, s.nombre_completo, s.correo_electronico, cp.nombre AS plan, "
                   + "m.fecha_inicio, m.fecha_vencimiento, DATEDIFF(CURDATE(), m.fecha_vencimiento) AS dias_vencida "
                   + "FROM Membresia m "
                   + "INNER JOIN Socio s ON m.id_socio = s.id_socio "
                   + "INNER JOIN Catalogo_Planes cp ON m.id_catalogoPlanes = cp.id_catalogoPlanes "
                   + "WHERE m.estado = 'vencida' OR m.fecha_vencimiento < CURDATE() "
                   + "ORDER BY m.fecha_vencimiento ASC";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                filas.add(new Object[]{
                    rs.getInt("id_socio"),
                    rs.getString("nombre_completo"),
                    rs.getString("correo_electronico"),
                    rs.getString("plan"),
                    rs.getDate("fecha_inicio"),
                    rs.getDate("fecha_vencimiento"),
                    rs.getInt("dias_vencida")
                });
            }
        }
        return filas;
    }

    // Reporte 2: Los ingresos totales por plan de membresia en un periodo
    public List<Object[]> reporteIngresosPorPlan(Date fechaInicio, Date fechaFin) throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT cp.id_catalogoPlanes, cp.nombre AS plan, COUNT(p.id_pago) AS total_pagos, "
                   + "COALESCE(SUM(p.monto), 0) AS ingresos_totales "
                   + "FROM Catalogo_Planes cp "
                   + "LEFT JOIN Membresia m ON cp.id_catalogoPlanes = m.id_catalogoPlanes "
                   + "LEFT JOIN Pago p ON m.id_membresia = p.id_membresia AND p.fecha_pago BETWEEN ? AND ? "
                   + "GROUP BY cp.id_catalogoPlanes, cp.nombre "
                   + "ORDER BY ingresos_totales DESC";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, fechaInicio);
            ps.setDate(2, fechaFin);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getInt("id_catalogoPlanes"),
                        rs.getString("plan"),
                        rs.getInt("total_pagos"),
                        String.format("$%,.2f", rs.getDouble("ingresos_totales"))
                    });
                }
            }
        }
        return filas;
    }

    // Reporte 3: Hay maquinas con mantenimiento vencido (> 90 días) por sucursal
    public List<Object[]> reporteMaquinasMantenimientoVencido() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT s.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS sucursal, "
                   + "m.num_inventario, m.tipo, m.marca, m.estado, m.fecha_ultimo_mantenimiento, "
                   + "COALESCE(DATEDIFF(CURDATE(), m.fecha_ultimo_mantenimiento), DATEDIFF(CURDATE(), m.fecha_adquisicion)) AS dias_sin_mantenimiento "
                   + "FROM Maquina m "
                   + "INNER JOIN Sucursales s ON m.id_sucursal = s.id_sucursal "
                   + "WHERE m.fecha_ultimo_mantenimiento IS NULL "
                   + "   OR DATEDIFF(CURDATE(), m.fecha_ultimo_mantenimiento) > 90 "
                   + "ORDER BY s.id_sucursal, dias_sin_mantenimiento DESC";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Date ult = rs.getDate("fecha_ultimo_mantenimiento");
                filas.add(new Object[]{
                    rs.getInt("id_sucursal"),
                    rs.getString("sucursal"),
                    rs.getInt("num_inventario"),
                    rs.getString("tipo"),
                    rs.getString("marca"),
                    rs.getString("estado"),
                    ult != null ? ult.toString() : "Sin registro",
                    rs.getInt("dias_sin_mantenimiento")
                });
            }
        }
        return filas;
    }

    // Reporte 4: Horarios de mayor afluencia por sucursal
    public List<Object[]> reporteHorariosMayorAfluencia() throws SQLException {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT s.id_sucursal, CONCAT(s.colonia, ', ', s.ciudad) AS sucursal, "
                   + "HOUR(a.hora_ingreso) AS hora_dia, COUNT(a.id_asistencia) AS total_ingresos "
                   + "FROM Asistencia a "
                   + "INNER JOIN Sucursales s ON a.id_sucursal = s.id_sucursal "
                   + "GROUP BY s.id_sucursal, sucursal, HOUR(a.hora_ingreso) "
                   + "ORDER BY s.id_sucursal ASC, total_ingresos DESC, hora_dia ASC";
        try (Connection conn = MySQLConnectionManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int hora = rs.getInt("hora_dia");
                filas.add(new Object[]{
                    rs.getInt("id_sucursal"),
                    rs.getString("sucursal"),
                    String.format("%02d:00 - %02d:59", hora, hora),
                    rs.getInt("total_ingresos")
                });
            }
        }
        return filas;
    }
}
