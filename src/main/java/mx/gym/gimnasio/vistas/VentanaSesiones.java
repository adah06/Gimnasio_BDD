package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.clases.Clase;
import mx.gym.gimnasio.modelo.beans.clases.Sesion;
import mx.gym.gimnasio.modelo.dao.ClaseDAO;
import mx.gym.gimnasio.modelo.dao.SesionDAO;

/**
 * Consulta y modificación de la tabla Sesion (cada fecha en que se imparte
 * una clase).
 *
 * @author hilce
 */
public class VentanaSesiones extends VentanaBase<Sesion> {

    private final ClaseDAO claseDAO = new ClaseDAO();
    private JComboBox<Clase> cmbClase;
    private JTextField txtFecha;

    public VentanaSesiones() {
        super("Sesiones", new SesionDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Clase", "Fecha"};
    }

    @Override
    protected Object[] fila(Sesion s) {
        return new Object[]{s.getIdSesion(), s.getDescripcionClase(), s.getFechaSesion()};
    }

    @Override
    protected String describir(Sesion s) {
        return s + " (" + s.getDescripcionClase() + ")";
    }

    @Override
    protected void crearCampos() {
        cmbClase = agregarCombo("Clase:");
        txtFecha = agregarCampoFecha("Fecha:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbClase, claseDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Sesion s) {
        seleccionarPorId(cmbClase, s.getIdClase(), Clase::getIdClase);
        txtFecha.setText(mostrar(s.getFechaSesion()));
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbClase), "una clase"),
                Validacion.validarFecha(txtFecha.getText(), "Fecha"));
    }

    @Override
    protected Sesion crearDesdeFormulario() {
        Clase clase = seleccion(cmbClase);
        return new Sesion(0, clase.getIdClase(), fecha(txtFecha));
    }

    @Override
    protected String avisoAlEliminar(Sesion s) {
        return "También se borrarán las inscripciones a esta sesión.";
    }
}
