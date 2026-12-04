package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.clases.Clase;
import mx.gym.gimnasio.modelo.beans.clases.HorarioSemanal;
import mx.gym.gimnasio.modelo.beans.clases.Instructor;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.ClaseDAO;
import mx.gym.gimnasio.modelo.dao.HorarioSemanalDAO;
import mx.gym.gimnasio.modelo.dao.InstructorDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Horario_Semanal.
 *
 * @author hilce
 */
public class VentanaHorariosSemanales extends VentanaBase<HorarioSemanal> {

    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private final ClaseDAO claseDAO = new ClaseDAO();
    private final InstructorDAO instructorDAO = new InstructorDAO();
    private final Map<Integer, String> clases = new HashMap<>();
    private JComboBox<Sucursal> cmbSucursal;
    private JComboBox<Clase> cmbClase;
    private JComboBox<Instructor> cmbInstructor;
    private JComboBox<String> cmbDia;
    private JTextField txtInicio;
    private JTextField txtFin;

    public VentanaHorariosSemanales() {
        super("Horario semanal", new HorarioSemanalDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Sucursal", "Clase", "Instructor",
                            "Día", "Inicio", "Fin"};
    }

    @Override
    protected Object[] fila(HorarioSemanal h) {
        String clase = h.getIdClase() == null ? null : clases.get(h.getIdClase());
        return new Object[]{h.getIdHorarioSemanal(), h.getNombreSucursal(), clase,
            h.getNombreInstructor(), h.getDiaSemana(), mostrar(h.getHoraInicio()),
            mostrar(h.getHoraFin())};
    }

    @Override
    protected String describir(HorarioSemanal h) {
        return h.toString();
    }

    @Override
    protected void crearCampos() {
        cmbSucursal = agregarCombo("Sucursal:");
        cmbClase = agregarCombo("Clase (opcional):");
        cmbInstructor = agregarCombo("Instructor:");
        cmbDia = agregarOpciones("Día:", false, Dias.TODOS);
        txtInicio = agregarCampoHora("Hora de inicio:");
        txtFin = agregarCampoHora("Hora de fin:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
        List<Clase> lista = claseDAO.obtenerTodos();
        clases.clear();
        for (Clase c : lista) {
            clases.put(c.getIdClase(), c.toString());
        }
        llenarCombo(cmbClase, lista, true);
        llenarCombo(cmbInstructor, instructorDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(HorarioSemanal h) {
        seleccionarPorId(cmbSucursal, h.getIdSucursal(),
                         Sucursal::getIdSucursal);
        seleccionarPorId(cmbClase, h.getIdClase(), Clase::getIdClase);
        seleccionarPorId(cmbInstructor, h.getIdInstructor(),
                         Instructor::getIdInstructor);
        cmbDia.setSelectedItem(h.getDiaSemana());
        txtInicio.setText(mostrar(h.getHoraInicio()));
        txtFin.setText(mostrar(h.getHoraFin()));
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSucursal),
                                            "una sucursal"),
                Validacion.validarSeleccion(seleccion(cmbInstructor),
                                            "un instructor"),
                Validacion.validarSeleccion(cmbDia.getSelectedItem(), "un dia"),
                Validacion.validarHora(txtInicio.getText(), "Hora de inicio"),
                Validacion.validarHora(txtFin.getText(), "Hora de fin"),
                Validacion.validarRangoHoras(txtInicio.getText(),
                                             txtFin.getText()));
    }

    @Override
    protected HorarioSemanal crearDesdeFormulario() {
        Sucursal sucursal = seleccion(cmbSucursal);
        Clase clase = seleccion(cmbClase);
        Instructor instructor = seleccion(cmbInstructor);
        return new HorarioSemanal(0, sucursal.getIdSucursal(),
                clase == null ? null : clase.getIdClase(),
                         instructor.getIdInstructor(),
                opcion(cmbDia), hora(txtInicio), hora(txtFin));
    }

    @Override
    protected String avisoAlEliminar(HorarioSemanal h) {
        return "También se borrara el registro de mayor afluencia"
                + "y la disponibilidad de instructores en ese horario.";
    }
}
