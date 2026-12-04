package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.Empresa;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.EmpresaDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Sucursales.
 *
 * @author hilce
 */
public class VentanaSucursales extends VentanaBase<Sucursal> {

    private final EmpresaDAO empresaDAO = new EmpresaDAO();
    private JComboBox<Empresa> cmbEmpresa;
    private JTextField txtCalle;
    private JTextField txtColonia;
    private JTextField txtCiudad;
    private JTextField txtCodigoPostal;
    private JTextField txtTelefono;
    private JTextField txtHorario;

    public VentanaSucursales() {
        super("Sucursales", new SucursalDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Empresa", "Calle", "Colonia", "Ciudad", "C.P.",
            "Teléfono", "Horario de atención"};
    }

    @Override
    protected Object[] fila(Sucursal s) {
        return new Object[]{s.getIdSucursal(), s.getNombreEmpresa(), s.getCalle(),
            s.getColonia(), s.getCiudad(), s.getCodigoPostal(), s.getTelefono(),
            s.getHorarioAtencion()};
    }

    @Override
    protected String describir(Sucursal s) {
        return s.toString();
    }

    @Override
    protected void crearCampos() {
        cmbEmpresa = agregarCombo("Empresa:");
        txtCalle = agregarCampoTexto("Calle:");
        txtColonia = agregarCampoTexto("Colonia:");
        txtCiudad = agregarCampoTexto("Ciudad:");
        txtCodigoPostal = agregarCampoTexto("Código postal:");
        txtTelefono = agregarCampoTexto("Teléfono:");
        txtHorario = agregarCampoTexto("Horario atención:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbEmpresa, empresaDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Sucursal s) {
        seleccionarPorId(cmbEmpresa, s.getIdEmpresa(), Empresa::getIdEmpresa);
        txtCalle.setText(s.getCalle());
        txtColonia.setText(s.getColonia());
        txtCiudad.setText(s.getCiudad());
        txtCodigoPostal.setText(s.getCodigoPostal());
        txtTelefono.setText(s.getTelefono());
        txtHorario.setText(s.getHorarioAtencion());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbEmpresa), "una empresa"),
                Validacion.validarTexto(txtCalle.getText(), "Calle", 100),
                Validacion.validarTexto(txtColonia.getText(), "Colonia", 80),
                Validacion.validarTexto(txtCiudad.getText(), "Ciudad", 80),
                Validacion.validarCodigoPostal(txtCodigoPostal.getText()),
                Validacion.validarTelefono(txtTelefono.getText(), "Teléfono"),
                Validacion.validarTexto(txtHorario.getText(),
                                        "Horario de atención", 100));
    }

    @Override
    protected Sucursal crearDesdeFormulario() {
        Empresa empresa = seleccion(cmbEmpresa);
        return new Sucursal(0, empresa.getIdEmpresa(), texto(txtCalle),
                    texto(txtColonia), texto(txtCiudad), texto(txtCodigoPostal), 
                    texto(txtTelefono), texto(txtHorario));
    }

    @Override
    protected String avisoAlEliminar(Sucursal s) {
        return "También se eliminará al encargado, máquinas, horarios"
                + "(con su afluencia y disponibilidad) y los planes asignados"
                + "a la sucursal.";
    }
}
