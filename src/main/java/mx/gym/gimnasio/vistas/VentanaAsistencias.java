package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.Asistencia;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.beans.socios.Socio;
import mx.gym.gimnasio.modelo.dao.AsistenciaDAO;
import mx.gym.gimnasio.modelo.dao.SocioDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Asistencia (ingresos de socios).
 * El DAO revisa que el socio tenga membresía activa y pagada.
 *
 * @author hilce
 */
public class VentanaAsistencias extends VentanaBase<Asistencia> {

    private final SocioDAO socioDAO = new SocioDAO();
    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private JComboBox<Socio> cmbSocio;
    private JComboBox<Sucursal> cmbSucursal;
    private JTextField txtFecha;
    private JTextField txtHora;

    public VentanaAsistencias() {
        super("Asistencias", new AsistenciaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Socio", "Sucursal", "Fecha de ingreso", "Hora de ingreso"};
    }

    @Override
    protected Object[] fila(Asistencia a) {
        return new Object[]{a.getIdAsistencia(), a.getNombreSocio(), a.getNombreSucursal(),
            a.getFechaIngreso(), mostrar(a.getHoraIngreso())};
    }

    @Override
    protected void crearCampos() {
        cmbSocio = agregarCombo("Socio:");
        cmbSucursal = agregarCombo("Sucursal:");
        txtFecha = agregarCampoFecha("Fecha de ingreso:");
        txtHora = agregarCampoHora("Hora de ingreso:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSocio, socioDAO.obtenerTodos(), false);
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Asistencia a) {
        seleccionarPorId(cmbSocio, a.getIdSocio(), Socio::getIdSocio);
        seleccionarPorId(cmbSucursal, a.getIdSucursal(), Sucursal::getIdSucursal);
        txtFecha.setText(mostrar(a.getFechaIngreso()));
        txtHora.setText(mostrar(a.getHoraIngreso()));
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSocio), "un socio"),
                Validacion.validarSeleccion(seleccion(cmbSucursal), "una sucursal"),
                Validacion.validarFechaNoFutura(txtFecha.getText(), "Fecha de ingreso"),
                Validacion.validarHora(txtHora.getText(), "Hora de ingreso"));
    }

    @Override
    protected Asistencia crearDesdeFormulario() {
        Socio socio = seleccion(cmbSocio);
        Sucursal sucursal = seleccion(cmbSucursal);
        return new Asistencia(0, socio.getIdSocio(), sucursal.getIdSucursal(),
                fecha(txtFecha), hora(txtHora));
    }
}
