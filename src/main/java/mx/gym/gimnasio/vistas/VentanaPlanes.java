package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.membresias.Plan;
import mx.gym.gimnasio.modelo.dao.PlanDAO;

/**
 * Consulta y modificación de la tabla Catalogo_Planes.
 * Un plan puede derivar de un plan base (opcional).
 *
 * @author hilce
 */
public class VentanaPlanes extends VentanaBase<Plan> {

    private final PlanDAO planDAO = new PlanDAO();
    private JTextField txtNombre;
    private JComboBox<Plan> cmbPlanBase;
    private JTextField txtDuracion;
    private JTextField txtPrecio;

    public VentanaPlanes() {
        super("Catálogo de planes", new PlanDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre", "Plan base",
                            "Duración (días)", "Precio"};
    }

    @Override
    protected Object[] fila(Plan p) {
        return new Object[]{p.getIdPlan(), p.getNombre(), p.getNombrePlanBase(),
            p.getDuracionDias(), String.format("$%,.2f", p.getPrecio())};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre:");
        cmbPlanBase = agregarCombo("Plan base:");
        txtDuracion = agregarCampoTexto("Duración (días):");
        txtPrecio = agregarCampoTexto("Precio ($):");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbPlanBase, planDAO.obtenerTodos(), true);
    }

    /** Al recargar también se actualiza la lista de planes base. */
    @Override
    public void recargarTabla() {
        super.recargarTabla();
        try {
            cargarCatalogos();
        } catch (SQLException e) {
            mostrarErrorBD(e, "cargar los planes base");
        }
    }

    @Override
    protected void llenarFormulario(Plan p) {
        txtNombre.setText(p.getNombre());
        seleccionarPorId(cmbPlanBase, p.getIdPlanBase(), Plan::getIdPlan);
        txtDuracion.setText(String.valueOf(p.getDuracionDias()));
        txtPrecio.setText(String.format("%.2f", p.getPrecio()));
    }

    @Override
    protected String validarFormulario() {
        Plan base = seleccion(cmbPlanBase);
        Plan editando = getRegistroSeleccionado();
        if (base != null && editando != null && base.getIdPlan() == 
                                        editando.getIdPlan()) {
            return "Un plan no puede ser su propio plan base.";
        }
        return Validacion.primerError(
                Validacion.validarTexto(txtNombre.getText(), "Nombre", 60),
                Validacion.validarEntero(txtDuracion.getText(),
                                         "Duración (días)", 1, 3650),
                Validacion.validarMonto(txtPrecio.getText(), "Precio", true));
    }

    @Override
    protected Plan crearDesdeFormulario() {
        Plan plan = new Plan(0, texto(txtNombre), entero(txtDuracion),
                                      decimal(txtPrecio));
        Plan base = seleccion(cmbPlanBase);
        plan.setIdPlanBase(base == null ? null : base.getIdPlan());
        return plan;
    }

    @Override
    protected String avisoAlEliminar(Plan p) {
        return "También se le eliminaran sus beneficios y las sucursales "
                + "que lo ofrecen.; Los planes que lo usan como base quedarán "
                + "sin plan base.";
    }
}
