package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.Maquina;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.MaquinaDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Maquina.
 *
 * @author hilce
 */
public class VentanaMaquinas extends VentanaBase<Maquina> {

    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private JComboBox<Sucursal> cmbSucursal;
    private JTextField txtNumInventario;
    private JTextField txtTipo;
    private JTextField txtMarca;
    private JTextField txtAdquisicion;
    private JComboBox<String> cmbEstado;
    private JTextField txtUltimoMantenimiento;

    public VentanaMaquinas() {
        super("Máquinas y equipo", new MaquinaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"Sucursal", "Núm. inventario", "Tipo",
                    "Marca", "Adquisición", "Estado", "Último mantenimiento"};
    }

    @Override
    protected Object[] fila(Maquina m) {
        return new Object[]{m.getNombreSucursal(), m.getNumInventario(),
            m.getTipo(), m.getMarca(), m.getFechaAdquisicion(), m.getEstado(),
            m.getFechaUltimoMantenimiento()};
    }

    @Override
    protected String describir(Maquina m) {
        return m.getTipo() + " " + m.getMarca() + " (inventario " +
               m.getNumInventario() + ", " + m.getNombreSucursal() + ")";
    }

    @Override
    protected void crearCampos() {
        cmbSucursal = agregarCombo("Sucursal:");
        txtNumInventario = agregarCampoTexto("Núm. inventario:");
        txtTipo = agregarCampoTexto("Tipo:");
        txtMarca = agregarCampoTexto("Marca:");
        txtAdquisicion = agregarCampoFecha("Adquisición:");
        cmbEstado = agregarOpciones("Estado:", false, "operativo",
                                    "mantenimiento", "fuera");
        txtUltimoMantenimiento = agregarCampoFecha("Últ. mantenimiento:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
    }

    @Override
    protected void modoEdicion(boolean editando) {
        cmbSucursal.setEnabled(!editando);
        txtNumInventario.setEditable(!editando);
    }

    @Override
    protected void llenarFormulario(Maquina m) {
        seleccionarPorId(cmbSucursal, m.getIdSucursal(),
                         Sucursal::getIdSucursal);
        txtNumInventario.setText(String.valueOf(m.getNumInventario()));
        txtTipo.setText(m.getTipo());
        txtMarca.setText(m.getMarca());
        txtAdquisicion.setText(mostrar(m.getFechaAdquisicion()));
        cmbEstado.setSelectedItem(m.getEstado());
        txtUltimoMantenimiento.setText(mostrar(m.getFechaUltimoMantenimiento()));
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSucursal),
                                            "una sucursal"),
                Validacion.validarEntero(txtNumInventario.getText(),
                                         "Num. inventario", 1, Integer.MAX_VALUE),
                Validacion.validarTexto(txtTipo.getText(), "Tipo", 60),
                Validacion.validarTexto(txtMarca.getText(), "Marca", 60),
                Validacion.validarFecha(txtAdquisicion.getText(),"Adquisición"),
                Validacion.validarSeleccion(cmbEstado.getSelectedItem(),
                                            "un estado"),
                Validacion.validarFechaOpcional(txtUltimoMantenimiento.getText(),
                                                "Ult. mantenimiento"),
                Validacion.validarFechaNoAnterior(txtUltimoMantenimiento.getText(),
                        txtAdquisicion.getText(), "El ultimo mantenimiento"
                       + "no puede ser anterior a la fecha de adquisición."));
    }

    @Override
    protected Maquina crearDesdeFormulario() {
        Sucursal sucursal = seleccion(cmbSucursal);
        return new Maquina(sucursal.getIdSucursal(), entero(txtNumInventario),
                texto(txtTipo), texto(txtMarca), fecha(txtAdquisicion),
                opcion(cmbEstado), fechaONula(txtUltimoMantenimiento));
    }

    @Override
    protected String avisoAlEliminar(Maquina m) {
        return "También se borrará la disponibilidad de equipo.";
    }
}
