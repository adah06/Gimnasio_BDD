package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import mx.gym.gimnasio.modelo.beans.clases.Disciplina;
import mx.gym.gimnasio.modelo.beans.clases.HorarioSemanal;
import mx.gym.gimnasio.modelo.beans.clases.Instructor;
import mx.gym.gimnasio.modelo.beans.instalaciones.DisponibilidadInstructor;
import mx.gym.gimnasio.modelo.dao.DisciplinaDAO;
import mx.gym.gimnasio.modelo.dao.DisponibilidadInstructorDAO;
import mx.gym.gimnasio.modelo.dao.HorarioSemanalDAO;
import mx.gym.gimnasio.modelo.dao.InstructorDAO;

/**
 * Consulta y modificación de la tabla Disponibilidad_Instructor.
 *
 * @author hilce
 */
public class VentanaDisponibilidadInstructor extends
             VentanaBase<DisponibilidadInstructor> {

    private final InstructorDAO instructorDAO = new InstructorDAO();
    private final DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
    private final HorarioSemanalDAO horarioDAO = new HorarioSemanalDAO();
    private final Map<Integer, String> horarios = new HashMap<>();
    private JComboBox<Instructor> cmbInstructor;
    private JComboBox<Disciplina> cmbDisciplina;
    private JComboBox<HorarioSemanal> cmbHorario;
    private JCheckBox chkDisponible;

    public VentanaDisponibilidadInstructor() {
        super("Disponibilidad de instructores", new DisponibilidadInstructorDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Instructor", "Disciplina",
                            "Horario semanal", "Disponible"};
    }

    @Override
    protected Object[] fila(DisponibilidadInstructor d) {
        return new Object[]{d.getIdDispInstructor(), d.getNombreInstructor(),
            d.getNombreDisciplina(), horarios.get(d.getIdHorarioSemanal()),
            d.isDisponible() ? "Sí" : "No"};
    }

    @Override
    protected void crearCampos() {
        cmbInstructor = agregarCombo("Instructor:");
        cmbDisciplina = agregarCombo("Disciplina:");
        cmbHorario = agregarCombo("Horario semanal:");
        chkDisponible = agregarCasilla("Disponible:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbInstructor, instructorDAO.obtenerTodos(), false);
        llenarCombo(cmbDisciplina, disciplinaDAO.obtenerTodos(), false);
        List<HorarioSemanal> lista = horarioDAO.obtenerTodos();
        horarios.clear();
        for (HorarioSemanal h : lista) {
            horarios.put(h.getIdHorarioSemanal(), h.toString());
        }
        llenarCombo(cmbHorario, lista, false);
    }

    @Override
    protected void llenarFormulario(DisponibilidadInstructor d) {
        seleccionarPorId(cmbInstructor, d.getIdInstructor(),
                         Instructor::getIdInstructor);
        seleccionarPorId(cmbDisciplina, d.getIdDisciplina(),
                         Disciplina::getIdDisciplina);
        seleccionarPorId(cmbHorario, d.getIdHorarioSemanal(),
                         HorarioSemanal::getIdHorarioSemanal);
        chkDisponible.setSelected(d.isDisponible());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbInstructor),
                                            "un instructor"),
                Validacion.validarSeleccion(seleccion(cmbDisciplina),
                                            "una disciplina"),
                Validacion.validarSeleccion(seleccion(cmbHorario),
                                            "un horario semanal"));
    }

    @Override
    protected DisponibilidadInstructor crearDesdeFormulario() {
        Instructor instructor = seleccion(cmbInstructor);
        Disciplina disciplina = seleccion(cmbDisciplina);
        HorarioSemanal horario = seleccion(cmbHorario);
        return new DisponibilidadInstructor(0, instructor.getIdInstructor(),
                disciplina.getIdDisciplina(), horario.getIdHorarioSemanal(),
                chkDisponible.isSelected());
    }
}
