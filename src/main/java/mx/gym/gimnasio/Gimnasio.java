/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.gym.gimnasio;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import mx.gym.gimnasio.modelo.MySQLConnectionManager;
import mx.gym.gimnasio.vistas.MenuPrincipal;

/**
 * Punto de entrada del sistema FitZone.
 *
 * @author hilce
 */
public class Gimnasio {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Los datos de conexión están en MySQLConnectionManager.
            if (!MySQLConnectionManager.probarConexion()) {
                JOptionPane.showMessageDialog(null,
                        "No se pudo conectar a la base de datos.\n"
                        + "Revisa que MySQL esté encendido y los datos de MySQLConnectionManager.",
                        "Sin conexión", JOptionPane.WARNING_MESSAGE);
            }
            new MenuPrincipal().setVisible(true);
        });
    }
}
