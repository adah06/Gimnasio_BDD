package mx.gym.gimnasio.vistas;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Supplier;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/**
 * Menú principal del sistema del gimnasio
 *
 * @author hilce
 */
public class MenuPrincipal extends JFrame {

    private static final int ANCHO_BOTON = 225;
    private static final int ALTO_BOTON = 34;

    /** Construye la ventana del menú principal. */
    public MenuPrincipal() {
        configurarVentana();
        inicializarComponentes();
    }

    /** Configura el título, tamaño y centrado de la ventana. */
    private void configurarVentana() {
        this.setTitle("Menú Principal - Gimnasio FitZone");
        this.setSize(1010, 470);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(null);
    }

    /** Crea los títulos y los botones de cada tabla, agrupados en 4 columnas. */
    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel("Menú Principal", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 18));
        lblTitulo.setBounds(300, 15, 400, 30);
        this.add(lblTitulo);

        int x = 20;
        agregarSeccion("Socios", x);
        agregarBoton("Socios", x, 0, VentanaSocios::new);
        agregarBoton("Contactos de emergencia", x, 1, VentanaContactosEmergencia::new);
        agregarBoton("Asistencias", x, 2, VentanaAsistencias::new);
        agregarBoton("Inscripciones a sesiones", x, 3, VentanaInscripciones::new);

        x += 245;
        agregarSeccion("Membresías y pagos", x);
        agregarBoton("Catálogo de planes", x, 0, VentanaPlanes::new);
        agregarBoton("Beneficios", x, 1, VentanaBeneficios::new);
        agregarBoton("Beneficios por plan", x, 2, VentanaPlanBeneficios::new);
        agregarBoton("Planes por sucursal", x, 3, VentanaSucursalPlanes::new);
        agregarBoton("Membresías", x, 4, VentanaMembresias::new);
        agregarBoton("Pagos", x, 5, VentanaPagos::new);

        x += 245;
        agregarSeccion("Instalaciones", x);
        agregarBoton("Empresas", x, 0, VentanaEmpresas::new);
        agregarBoton("Sucursales", x, 1, VentanaSucursales::new);
        agregarBoton("Encargados de sucursal", x, 2, VentanaEncargados::new);
        agregarBoton("Máquinas y equipo", x, 3, VentanaMaquinas::new);
        agregarBoton("Disponibilidad de equipo", x, 4, VentanaDisponibilidadEquipo::new);

        x += 245;
        agregarSeccion("Clases y horarios", x);
        agregarBoton("Disciplinas", x, 0, VentanaDisciplinas::new);
        agregarBoton("Instructores", x, 1, VentanaInstructores::new);
        agregarBoton("Disciplinas por instructor", x, 2, VentanaInstructorDisciplinas::new);
        agregarBoton("Clases grupales", x, 3, VentanaClases::new);
        agregarBoton("Sesiones", x, 4, VentanaSesiones::new);
        agregarBoton("Horario semanal", x, 5, VentanaHorariosSemanales::new);
        agregarBoton("Horarios de mayor afluencia", x, 6, VentanaHorariosAfluencia::new);
        agregarBoton("Disponibilidad de instructores", x, 7, VentanaDisponibilidadInstructor::new);
    }

    private void agregarSeccion(String texto, int x) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setFont(new Font("Dialog", Font.BOLD, 14));
        lbl.setBounds(x, 60, ANCHO_BOTON, 25);
        this.add(lbl);
    }

    /**
     * Agrega un botón que abre la ventana de una tabla y cierra el menú.
     *
     * @param renglon posición del botón dentro de su columna (0, 1, 2...)
     * @param ventana crea la ventana de la tabla (por ejemplo VentanaSocios::new)
     */
    private void agregarBoton(String texto, int x, int renglon,
            final Supplier<? extends JFrame> ventana) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Dialog", Font.BOLD, 12));
        btn.setBounds(x, 95 + renglon * (ALTO_BOTON + 8), ANCHO_BOTON, ALTO_BOTON);
        this.add(btn);

        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ventana.get().setVisible(true);
                dispose();
            }
        });
    }
}
