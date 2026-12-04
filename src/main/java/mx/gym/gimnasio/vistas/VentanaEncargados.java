package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.Encargado;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.EncargadoDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Encargado.
 *
 * @author hilce
 */
public class VentanaEncargados extends VentanaBase<Encargado> {

    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private JTextField txtNombre;
    private JComboBox<Sucursal> cmbSucursal;
    private JTextField txtContacto;

    public VentanaEncargados() {
        super("Encargados de sucursal", new EncargadoDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre completo", "Sucursal",
                            "Datos de contacto"};
    }

    @Override
    protected Object[] fila(Encargado e) {
        return new Object[]{e.getIdEncargado(), e.getNombreCompleto(),
                            e.getNombreSucursal(), e.getDatosContacto()};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre completo:");
        cmbSucursal = agregarCombo("Sucursal:");
        txtContacto = agregarCampoTexto("Datos de contacto:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Encargado e) {
        txtNombre.setText(e.getNombreCompleto());
        seleccionarPorId(cmbSucursal, e.getIdSucursal(), Sucursal::getIdSucursal);
        txtContacto.setText(e.getDatosContacto());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarTexto(txtNombre.getText(),
                                        "Nombre completo", 120),
                Validacion.validarSeleccion(seleccion(cmbSucursal),
                                            "una sucursal"),
                Validacion.validarTexto(txtContacto.getText(),
                                        "Datos de contacto", 120));
    }

    @Override
    protected Encargado crearDesdeFormulario() {
        Sucursal sucursal = seleccion(cmbSucursal);
        return new Encargado(0, sucursal.getIdSucursal(), texto(txtNombre),
                             texto(txtContacto));
    }
}
