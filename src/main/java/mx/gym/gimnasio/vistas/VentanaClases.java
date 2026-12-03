package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.clases.Clase;
import mx.gym.gimnasio.modelo.beans.clases.Disciplina;
import mx.gym.gimnasio.modelo.beans.clases.Instructor;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.ClaseDAO;
import mx.gym.gimnasio.modelo.dao.DisciplinaDAO;
import mx.gym.gimnasio.modelo.dao.InstructorDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Clase (catálogo de clases grupales:
 * disciplina, sucursal, horario, cupo máximo e instructor).
 *
 * @author hilce
 */
public class VentanaClases extends VentanaBase<Clase> {

    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private final DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
    private final InstructorDAO instructorDAO = new InstructorDAO();
    private JComboBox<Disciplina> cmbDisciplina;
    private JComboBox<Sucursal> cmbSucursal;
    private JComboBox<Instructor> cmbInstructor;
    private JComboBox<String> cmbDia;
    private JTextField txtInicio;
    private JTextField txtFin;
    private JTextField txtCupo;

    public VentanaClases() {
        super("Clases grupales", new ClaseDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Disciplina", "Sucursal", "Instructor", "Día", "Inicio",
            "Fin", "Cupo máximo"};
    }

    @Override
    protected Object[] fila(Clase c) {
        return new Object[]{c.getIdClase(), c.getNombreDisciplina(), c.getNombreSucursal(),
            c.getNombreInstructor(), c.getDiaSemana(), mostrar(c.getHoraInicio()),
            mostrar(c.getHoraFin()), c.getCupoMaximo()};
    }

    @Override
    protected String describir(Clase c) {
        return c.toString();
    }

    @Override
    protected void crearCampos() {
        cmbDisciplina = agregarCombo("Disciplina:");
        cmbSucursal = agregarCombo("Sucursal:");
        cmbInstructor = agregarCombo("Instructor:");
        cmbDia = agregarOpciones("Día:", false, Dias.TODOS);
        txtInicio = agregarCampoHora("Hora de inicio:");
        txtFin = agregarCampoHora("Hora de fin:");
        txtCupo = agregarCampoTexto("Cupo máximo:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbDisciplina, disciplinaDAO.obtenerTodos(), false);
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
        llenarCombo(cmbInstructor, instructorDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Clase c) {
        seleccionarPorId(cmbDisciplina, c.getIdDisciplina(), Disciplina::getIdDisciplina);
        seleccionarPorId(cmbSucursal, c.getIdSucursal(), Sucursal::getIdSucursal);
        seleccionarPorId(cmbInstructor, c.getIdInstructor(), Instructor::getIdInstructor);
        cmbDia.setSelectedItem(c.getDiaSemana());
        txtInicio.setText(mostrar(c.getHoraInicio()));
        txtFin.setText(mostrar(c.getHoraFin()));
        txtCupo.setText(String.valueOf(c.getCupoMaximo()));
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbDisciplina), "una disciplina"),
                Validacion.validarSeleccion(seleccion(cmbSucursal), "una sucursal"),
                Validacion.validarSeleccion(seleccion(cmbInstructor), "un instructor"),
                Validacion.validarSeleccion(cmbDia.getSelectedItem(), "un día"),
                Validacion.validarHora(txtInicio.getText(), "Hora de inicio"),
                Validacion.validarHora(txtFin.getText(), "Hora de fin"),
                Validacion.validarRangoHoras(txtInicio.getText(), txtFin.getText()),
                Validacion.validarEntero(txtCupo.getText(), "Cupo máximo", 1, 500));
    }

    @Override
    protected Clase crearDesdeFormulario() {
        Sucursal sucursal = seleccion(cmbSucursal);
        Disciplina disciplina = seleccion(cmbDisciplina);
        Instructor instructor = seleccion(cmbInstructor);
        return new Clase(0, sucursal.getIdSucursal(), disciplina.getIdDisciplina(),
                instructor.getIdInstructor(), opcion(cmbDia), hora(txtInicio), hora(txtFin),
                entero(txtCupo));
    }

    @Override
    protected String avisoAlEliminar(Clase c) {
        return "También se borrarán sus sesiones y las inscripciones a ellas; los horarios "
                + "que la usan quedarán sin clase.";
    }
}
