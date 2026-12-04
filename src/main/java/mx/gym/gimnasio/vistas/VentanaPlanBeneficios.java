package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import mx.gym.gimnasio.modelo.beans.membresias.Beneficio;
import mx.gym.gimnasio.modelo.beans.membresias.Plan;
import mx.gym.gimnasio.modelo.beans.membresias.PlanBeneficio;
import mx.gym.gimnasio.modelo.dao.BeneficioDAO;
import mx.gym.gimnasio.modelo.dao.PlanBeneficioDAO;
import mx.gym.gimnasio.modelo.dao.PlanDAO;

/**
 * Consulta y modificación de la tabla Plan_Beneficio.
 *
 * @author hilce
 */
public class VentanaPlanBeneficios extends VentanaBase<PlanBeneficio> {

    private final PlanDAO planDAO = new PlanDAO();
    private final BeneficioDAO beneficioDAO = new BeneficioDAO();
    private JComboBox<Plan> cmbPlan;
    private JComboBox<Beneficio> cmbBeneficio;

    public VentanaPlanBeneficios() {
        super("Beneficios por plan", new PlanBeneficioDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID plan", "Plan", "ID beneficio", "Beneficio"};
    }

    @Override
    protected Object[] fila(PlanBeneficio pb) {
        return new Object[]{pb.getIdPlan(), pb.getNombrePlan(),
                            pb.getIdBeneficio(), pb.getNombreBeneficio()};
    }

    @Override
    protected String describir(PlanBeneficio pb) {
        return pb.getNombreBeneficio() + " del plan " + pb.getNombrePlan();
    }

    @Override
    protected void crearCampos() {
        cmbPlan = agregarCombo("Plan:");
        cmbBeneficio = agregarCombo("Beneficio:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbPlan, planDAO.obtenerTodos(), false);
        llenarCombo(cmbBeneficio, beneficioDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(PlanBeneficio pb) {
        seleccionarPorId(cmbPlan, pb.getIdPlan(), Plan::getIdPlan);
        seleccionarPorId(cmbBeneficio, pb.getIdBeneficio(),
                         Beneficio::getIdBeneficio);
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbPlan), "un plan"),
                Validacion.validarSeleccion(seleccion(cmbBeneficio),
                                            "un beneficio"));
    }

    @Override
    protected PlanBeneficio crearDesdeFormulario() {
        Plan plan = seleccion(cmbPlan);
        Beneficio beneficio = seleccion(cmbBeneficio);
        return new PlanBeneficio(plan.getIdPlan(), beneficio.getIdBeneficio());
    }
}
