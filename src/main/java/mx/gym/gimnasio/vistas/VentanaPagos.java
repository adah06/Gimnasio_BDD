package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.Empresa;
import mx.gym.gimnasio.modelo.beans.membresias.Membresia;
import mx.gym.gimnasio.modelo.beans.membresias.Pago;
import mx.gym.gimnasio.modelo.beans.socios.Socio;
import mx.gym.gimnasio.modelo.dao.EmpresaDAO;
import mx.gym.gimnasio.modelo.dao.MembresiaDAO;
import mx.gym.gimnasio.modelo.dao.PagoDAO;
import mx.gym.gimnasio.modelo.dao.SocioDAO;

/**
 * Consulta y modificación de la tabla Pago.
 * Revisa que la membresía elegida sea del socio elegido. Si el periodo
 * cubierto se deja vacío se llena con las fechas de la membresía.
 *
 * @author hilce
 */
public class VentanaPagos extends VentanaBase<Pago> {

    private final SocioDAO socioDAO = new SocioDAO();
    private final MembresiaDAO membresiaDAO = new MembresiaDAO();
    private final EmpresaDAO empresaDAO = new EmpresaDAO();
    private JComboBox<Socio> cmbSocio;
    private JComboBox<Membresia> cmbMembresia;
    private JComboBox<Empresa> cmbEmpresa;
    private JTextField txtFecha;
    private JTextField txtMonto;
    private JComboBox<String> cmbMetodo;
    private JTextField txtPeriodo;

    public VentanaPagos() {
        super("Pagos", new PagoDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Socio", "Membresía", "Empresa", "Fecha", "Monto",
            "Método", "Periodo cubierto"};
    }

    @Override
    protected Object[] fila(Pago p) {
        return new Object[]{p.getIdPago(), p.getNombreSocio(), p.getIdMembresia(),
            p.getNombreEmpresa(), p.getFechaPago(), String.format("$%,.2f", p.getMonto()),
            p.getMetodoPago(), p.getPeriodoCubierto()};
    }

    @Override
    protected String describir(Pago p) {
        return "Pago #" + p.getIdPago() + " de " + p.getNombreSocio() + " por "
                + String.format("$%,.2f", p.getMonto());
    }

    @Override
    protected void crearCampos() {
        cmbSocio = agregarCombo("Socio:");
        cmbMembresia = agregarCombo("Membresía:",
                (Membresia m) -> m + " - " + m.getNombreSocio());
        cmbEmpresa = agregarCombo("Empresa:");
        txtFecha = agregarCampoFecha("Fecha de pago:");
        txtMonto = agregarCampoTexto("Monto ($):");
        cmbMetodo = agregarOpciones("Método de pago:", true, "Efectivo", "Tarjeta de débito",
                "Tarjeta de crédito", "Transferencia");
        txtPeriodo = agregarCampoTexto("Periodo cubierto:");
        txtPeriodo.setToolTipText("Si lo deja vacío se llena con las fechas de la membresía");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSocio, socioDAO.obtenerTodos(), false);
        llenarCombo(cmbMembresia, membresiaDAO.obtenerTodos(), false);
        llenarCombo(cmbEmpresa, empresaDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Pago p) {
        seleccionarPorId(cmbSocio, p.getIdSocio(), Socio::getIdSocio);
        seleccionarPorId(cmbMembresia, p.getIdMembresia(), Membresia::getIdMembresia);
        seleccionarPorId(cmbEmpresa, p.getIdEmpresa(), Empresa::getIdEmpresa);
        txtFecha.setText(mostrar(p.getFechaPago()));
        txtMonto.setText(String.format("%.2f", p.getMonto()));
        cmbMetodo.setSelectedItem(p.getMetodoPago());
        txtPeriodo.setText(p.getPeriodoCubierto());
    }

    @Override
    protected String validarFormulario() {
        String error = Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSocio), "un socio"),
                Validacion.validarSeleccion(seleccion(cmbMembresia), "una membresía"),
                Validacion.validarSeleccion(seleccion(cmbEmpresa), "una empresa"),
                Validacion.validarFecha(txtFecha.getText(), "Fecha de pago"),
                Validacion.validarMonto(txtMonto.getText(), "Monto", false),
                Validacion.validarTexto(opcion(cmbMetodo), "Método de pago", 40),
                Validacion.validarTextoOpcional(txtPeriodo.getText(), "Periodo cubierto", 60));
        if (error != null) {
            return error;
        }
        Socio socio = seleccion(cmbSocio);
        Membresia membresia = seleccion(cmbMembresia);
        if (membresia.getIdSocio() != socio.getIdSocio()) {
            return "La membresía elegida no pertenece al socio "
                    + socio.getNombreCompleto() + ".";
        }
        return null;
    }

    @Override
    protected Pago crearDesdeFormulario() {
        Socio socio = seleccion(cmbSocio);
        Membresia membresia = seleccion(cmbMembresia);
        Empresa empresa = seleccion(cmbEmpresa);
        // Mismo formato que los datos de la BD: "2026-11-22 a 2026-12-22"
        String periodo = textoONulo(txtPeriodo);
        if (periodo == null) {
            periodo = membresia.getFechaInicio() + " a " + membresia.getFechaVencimiento();
        }
        Pago pago = new Pago(0, socio.getIdSocio(), membresia.getIdMembresia(),
                fecha(txtFecha), decimal(txtMonto), opcion(cmbMetodo), periodo);
        pago.setIdEmpresa(empresa.getIdEmpresa());
        return pago;
    }
}
