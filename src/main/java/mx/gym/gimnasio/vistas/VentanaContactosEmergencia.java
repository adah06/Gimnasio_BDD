package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.socios.ContactoEmergencia;
import mx.gym.gimnasio.modelo.beans.socios.Socio;
import mx.gym.gimnasio.modelo.dao.ContactoEmergenciaDAO;
import mx.gym.gimnasio.modelo.dao.SocioDAO;

/**
 * Consulta y modificación de la tabla Contacto_Emergencia.
 * La llave es (socio, teléfono); al editar no se puede cambiar el socio.
 *
 * @author hilce
 */
public class VentanaContactosEmergencia extends VentanaBase<ContactoEmergencia> {

    private final SocioDAO socioDAO = new SocioDAO();
    private final Map<Integer, String> nombresSocios = new HashMap<>();
    private JComboBox<Socio> cmbSocio;
    private JTextField txtTelefono;
    private JTextField txtNombre;

    public VentanaContactosEmergencia() {
        super("Contactos de emergencia", new ContactoEmergenciaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID socio", "Socio", "Teléfono", "Nombre del contacto"};
    }

    @Override
    protected Object[] fila(ContactoEmergencia c) {
        return new Object[]{c.getIdSocio(), nombresSocios.get(c.getIdSocio()),
            c.getTelefono(), c.getNombre()};
    }

    @Override
    protected String describir(ContactoEmergencia c) {
        return c + " del socio " + nombresSocios.get(c.getIdSocio());
    }

    @Override
    protected void crearCampos() {
        cmbSocio = agregarCombo("Socio:");
        txtTelefono = agregarCampoTexto("Teléfono:");
        txtNombre = agregarCampoTexto("Nombre:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        List<Socio> socios = socioDAO.obtenerTodos();
        nombresSocios.clear();
        for (Socio s : socios) {
            nombresSocios.put(s.getIdSocio(), s.getNombreCompleto());
        }
        llenarCombo(cmbSocio, socios, false);
    }

    @Override
    protected void modoEdicion(boolean editando) {
        cmbSocio.setEnabled(!editando);
    }

    @Override
    protected void llenarFormulario(ContactoEmergencia c) {
        seleccionarPorId(cmbSocio, c.getIdSocio(), Socio::getIdSocio);
        txtTelefono.setText(c.getTelefono());
        txtNombre.setText(c.getNombre());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSocio), "un socio"),
                Validacion.validarTelefono(txtTelefono.getText(), "Teléfono"),
                Validacion.validarTexto(txtNombre.getText(), "Nombre", 120));
    }

    @Override
    protected ContactoEmergencia crearDesdeFormulario() {
        Socio socio = seleccion(cmbSocio);
        return new ContactoEmergencia(socio.getIdSocio(), texto(txtTelefono), texto(txtNombre));
    }
}
