package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.clases.Instructor;
import mx.gym.gimnasio.modelo.beans.instalaciones.Encargado;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.EncargadoDAO;
import mx.gym.gimnasio.modelo.dao.InstructorDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Instructor.
 *
 * @author hilce
 */
public class VentanaInstructores extends VentanaBase<Instructor> {

    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private final EncargadoDAO encargadoDAO = new EncargadoDAO();
    private JTextField txtNombre;
    private JComboBox<Sucursal> cmbSucursal;
    private JComboBox<Encargado> cmbEncargado;

    public VentanaInstructores() {
        super("Instructores", new InstructorDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre completo",
                            "Sucursal base", "Encargado"};
    }

    @Override
    protected Object[] fila(Instructor i) {
        return new Object[]{i.getIdInstructor(), i.getNombreCompleto(),
            i.getNombreSucursalBase(), i.getNombreEncargado()};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre completo:");
        cmbSucursal = agregarCombo("Sucursal base:");
        cmbEncargado = agregarCombo("Encargado:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
        llenarCombo(cmbEncargado, encargadoDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Instructor i) {
        txtNombre.setText(i.getNombreCompleto());
        seleccionarPorId(cmbSucursal, i.getIdSucursalBase(),
                         Sucursal::getIdSucursal);
        seleccionarPorId(cmbEncargado, i.getIdEncargado(),
                         Encargado::getIdEncargado);
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarTexto(txtNombre.getText(),
                                        "Nombre completo", 120),
                Validacion.validarSeleccion(seleccion(cmbSucursal),
                                            "una sucursal base"),
                Validacion.validarSeleccion(seleccion(cmbEncargado),
                                            "un encargado"));
    }

    @Override
    protected Instructor crearDesdeFormulario() {
        Sucursal sucursal = seleccion(cmbSucursal);
        Encargado encargado = seleccion(cmbEncargado);
        Instructor instructor = new Instructor(0, sucursal.getIdSucursal(),
                                               texto(txtNombre));
        instructor.setIdEncargado(encargado.getIdEncargado());
        return instructor;
    }

    @Override
    protected String avisoAlEliminar(Instructor i) {
        return "También se borraran los horarios, su disponibilidad y"
             + "sus disciplinas asignadas.";
    }
}
