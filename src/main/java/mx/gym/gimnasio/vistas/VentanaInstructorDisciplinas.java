package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import mx.gym.gimnasio.modelo.beans.clases.Disciplina;
import mx.gym.gimnasio.modelo.beans.clases.Instructor;
import mx.gym.gimnasio.modelo.beans.clases.InstructorDisciplina;
import mx.gym.gimnasio.modelo.dao.DisciplinaDAO;
import mx.gym.gimnasio.modelo.dao.InstructorDAO;
import mx.gym.gimnasio.modelo.dao.InstructorDisciplinaDAO;

/**
 * Consulta y modificación de la tabla Instructor_Disciplina
 *
 * @author hilce
 */
public class VentanaInstructorDisciplinas extends VentanaBase<InstructorDisciplina> {

    private final InstructorDAO instructorDAO = new InstructorDAO();
    private final DisciplinaDAO disciplinaDAO = new DisciplinaDAO();
    private JComboBox<Instructor> cmbInstructor;
    private JComboBox<Disciplina> cmbDisciplina;

    public VentanaInstructorDisciplinas() {
        super("Disciplinas por instructor", new InstructorDisciplinaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID instructor", "Instructor",
                            "ID disciplina", "Disciplina"};
    }

    @Override
    protected Object[] fila(InstructorDisciplina item) {
        return new Object[]{item.getIdInstructor(), item.getNombreInstructor(),
            item.getIdDisciplina(), item.getNombreDisciplina()};
    }

    @Override
    protected String describir(InstructorDisciplina item) {
        return item.getNombreInstructor() + " - " + item.getNombreDisciplina();
    }

    @Override
    protected void crearCampos() {
        cmbInstructor = agregarCombo("Instructor:");
        cmbDisciplina = agregarCombo("Disciplina:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbInstructor, instructorDAO.obtenerTodos(), false);
        llenarCombo(cmbDisciplina, disciplinaDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(InstructorDisciplina item) {
        seleccionarPorId(cmbInstructor, item.getIdInstructor(),
                         Instructor::getIdInstructor);
        seleccionarPorId(cmbDisciplina, item.getIdDisciplina(),
                         Disciplina::getIdDisciplina);
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbInstructor),
                                            "un instructor"),
                Validacion.validarSeleccion(seleccion(cmbDisciplina),
                                            "una disciplina"));
    }

    @Override
    protected InstructorDisciplina crearDesdeFormulario() {
        Instructor instructor = seleccion(cmbInstructor);
        Disciplina disciplina = seleccion(cmbDisciplina);
        return new InstructorDisciplina(instructor.getIdInstructor(),
                                        disciplina.getIdDisciplina());
    }
}
