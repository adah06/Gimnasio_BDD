package mx.gym.gimnasio.vistas;

import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.membresias.Beneficio;
import mx.gym.gimnasio.modelo.dao.BeneficioDAO;

/**
 * Consulta y modificación de la tabla Beneficio.
 *
 * @author hilce
 */
public class VentanaBeneficios extends VentanaBase<Beneficio> {

    private JTextField txtNombre;

    public VentanaBeneficios() {
        super("Beneficios", new BeneficioDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre"};
    }

    @Override
    protected Object[] fila(Beneficio b) {
        return new Object[]{b.getIdBeneficio(), b.getNombre()};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre:");
    }

    @Override
    protected void llenarFormulario(Beneficio b) {
        txtNombre.setText(b.getNombre());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.validarTexto(txtNombre.getText(), "Nombre", 80);
    }

    @Override
    protected Beneficio crearDesdeFormulario() {
        return new Beneficio(0, texto(txtNombre));
    }

    @Override
    protected String avisoAlEliminar(Beneficio b) {
        return "También se quitará de todos los planes que lo incluyen.";
    }
}
