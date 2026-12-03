package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.beans.instalaciones.SucursalCatalogo;
import mx.gym.gimnasio.modelo.beans.membresias.Plan;
import mx.gym.gimnasio.modelo.dao.PlanDAO;
import mx.gym.gimnasio.modelo.dao.SucursalCatalogoDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Sucursal_Catalogo (qué planes ofrece
 * cada sucursal).
 *
 * @author hilce
 */
public class VentanaSucursalPlanes extends VentanaBase<SucursalCatalogo> {

    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private final PlanDAO planDAO = new PlanDAO();
    private JComboBox<Sucursal> cmbSucursal;
    private JComboBox<Plan> cmbPlan;

    public VentanaSucursalPlanes() {
        super("Planes por sucursal", new SucursalCatalogoDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID sucursal", "Sucursal", "ID plan", "Plan"};
    }

    @Override
    protected Object[] fila(SucursalCatalogo sc) {
        return new Object[]{sc.getIdSucursal(), sc.getNombreSucursal(),
            sc.getIdCatalogoPlanes(), sc.getNombrePlan()};
    }

    @Override
    protected String describir(SucursalCatalogo sc) {
        return sc.getNombrePlan() + " en " + sc.getNombreSucursal();
    }

    @Override
    protected void crearCampos() {
        cmbSucursal = agregarCombo("Sucursal:");
        cmbPlan = agregarCombo("Plan:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
        llenarCombo(cmbPlan, planDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(SucursalCatalogo sc) {
        seleccionarPorId(cmbSucursal, sc.getIdSucursal(), Sucursal::getIdSucursal);
        seleccionarPorId(cmbPlan, sc.getIdCatalogoPlanes(), Plan::getIdPlan);
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSucursal), "una sucursal"),
                Validacion.validarSeleccion(seleccion(cmbPlan), "un plan"));
    }

    @Override
    protected SucursalCatalogo crearDesdeFormulario() {
        Sucursal sucursal = seleccion(cmbSucursal);
        Plan plan = seleccion(cmbPlan);
        return new SucursalCatalogo(sucursal.getIdSucursal(), plan.getIdPlan());
    }
}
