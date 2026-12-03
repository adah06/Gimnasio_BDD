package mx.gym.gimnasio.vistas;

import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.clases.Disciplina;
import mx.gym.gimnasio.modelo.dao.DisciplinaDAO;

/**
 * Consulta y modificación de la tabla Disciplina.
 *
 * @author hilce
 */
public class VentanaDisciplinas extends VentanaBase<Disciplina> {

    private JTextField txtNombre;

    public VentanaDisciplinas() {
        super("Disciplinas", new DisciplinaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre"};
    }

    @Override
    protected Object[] fila(Disciplina d) {
        return new Object[]{d.getIdDisciplina(), d.getNombre()};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre:");
    }

    @Override
    protected void llenarFormulario(Disciplina d) {
        txtNombre.setText(d.getNombre());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.validarTexto(txtNombre.getText(), "Nombre", 60);
    }

    @Override
    protected Disciplina crearDesdeFormulario() {
        return new Disciplina(0, texto(txtNombre));
    }
}
