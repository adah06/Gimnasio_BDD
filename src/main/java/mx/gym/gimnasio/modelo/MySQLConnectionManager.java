/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.gym.gimnasio.modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author hilce
 */
public class MySQLConnectionManager {
    private static String host = "localhost";
    private static String puerto = "3306";
    private static String baseDatos = "Gimnasio";
    private static String usuario = "root";
    private static String password = "mysql";
    
    public static void configurarConexion(String host, String puerto,
                        String baseDatos, String usuario, String password) {
        MySQLConnectionManager.host = host;
        MySQLConnectionManager.puerto = puerto;
        MySQLConnectionManager.baseDatos = baseDatos;
        MySQLConnectionManager.usuario = usuario;
        MySQLConnectionManager.password = password;
    }
    

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://" + host + ":" + puerto + "/" + baseDatos
      + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Mexico_City";
        return DriverManager.getConnection(url, usuario, password);
    }
    
    public static boolean probarConexion() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException ex) {
            System.err.println("Error de conexión: " + ex.getMessage());
            return false;
        }
    }
    
}
