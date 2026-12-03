package mx.gym.gimnasio.vistas;

import java.sql.Date;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.membresias.Membresia;
import mx.gym.gimnasio.modelo.beans.membresias.Plan;
import mx.gym.gimnasio.modelo.beans.socios.Socio;
import mx.gym.gimnasio.modelo.dao.MembresiaDAO;
import mx.gym.gimnasio.modelo.dao.PlanDAO;
import mx.gym.gimnasio.modelo.dao.SocioDAO;

/**
 * Consulta y modificación de la tabla Membresia.
 * Si el vencimiento se deja vacío se calcula con la duración del plan.
 * El DAO revisa que un socio no tenga dos membresías activas.
 *
 * @author hilce
 */
public class VentanaMembresias extends VentanaBase<Membresia> {

    private final SocioDAO socioDAO = new SocioDAO();
    private final PlanDAO planDAO = new PlanDAO();
    private JComboBox<Socio> cmbSocio;
    private JComboBox<Plan> cmbPlan;
    private JTextField txtInicio;
    private JTextField txtVencimiento;
    private JComboBox<String> cmbEstado;

    public VentanaMembresias() {
        super("Membresías", new MembresiaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Socio", "Plan", "Inicio", "Vencimiento", "Estado"};
    }

    @Override
    protected Object[] fila(Membresia m) {
        return new Object[]{m.getIdMembresia(), m.getNombreSocio(), m.getNombrePlan(),
            m.getFechaInicio(), m.getFechaVencimiento(), m.getEstado()};
    }

    @Override
    protected String describir(Membresia m) {
        return m + " de " + m.getNombreSocio();
    }

    @Override
    protected void crearCampos() {
        cmbSocio = agregarCombo("Socio:");
        cmbPlan = agregarCombo("Plan:");
        txtInicio = agregarCampoFecha("Inicio:");
        txtVencimiento = agregarCampoFecha("Vencimiento:");
        txtVencimiento.setToolTipText("Si lo deja vacío se calcula con la duración del plan");
        cmbEstado = agregarOpciones("Estado:", false, "activa", "vencida", "congelada",
                "cancelada");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSocio, socioDAO.obtenerTodos(), false);
        llenarCombo(cmbPlan, planDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(Membresia m) {
        seleccionarPorId(cmbSocio, m.getIdSocio(), Socio::getIdSocio);
        seleccionarPorId(cmbPlan, m.getIdPlan(), Plan::getIdPlan);
        txtInicio.setText(mostrar(m.getFechaInicio()));
        txtVencimiento.setText(mostrar(m.getFechaVencimiento()));
        cmbEstado.setSelectedItem(m.getEstado());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSocio), "un socio"),
                Validacion.validarSeleccion(seleccion(cmbPlan), "un plan"),
                Validacion.validarFecha(txtInicio.getText(), "Inicio"),
                Validacion.validarFechaOpcional(txtVencimiento.getText(), "Vencimiento"),
                Validacion.validarFechaNoAnterior(txtVencimiento.getText(), txtInicio.getText(),
                        "El vencimiento no puede ser anterior a la fecha de inicio."),
                Validacion.validarSeleccion(cmbEstado.getSelectedItem(), "un estado"));
    }

    @Override
    protected Membresia crearDesdeFormulario() {
        Socio socio = seleccion(cmbSocio);
        Plan plan = seleccion(cmbPlan);
        Date inicio = fecha(txtInicio);
        Date vencimiento = fechaONula(txtVencimiento);
        if (vencimiento == null) {
            vencimiento = Date.valueOf(inicio.toLocalDate().plusDays(plan.getDuracionDias()));
        }
        return new Membresia(0, socio.getIdSocio(), plan.getIdPlan(), inicio, vencimiento,
                opcion(cmbEstado));
    }
}
