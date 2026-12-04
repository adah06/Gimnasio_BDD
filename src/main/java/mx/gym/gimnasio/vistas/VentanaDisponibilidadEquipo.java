package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.DisponibilidadEquipo;
import mx.gym.gimnasio.modelo.beans.instalaciones.Maquina;
import mx.gym.gimnasio.modelo.dao.DisponibilidadEquipoDAO;
import mx.gym.gimnasio.modelo.dao.MaquinaDAO;

/**
 * Consulta y modificación de la tabla Disponibilidad_Equipo.
 *
 * @author hilce
 */
public class VentanaDisponibilidadEquipo extends VentanaBase<DisponibilidadEquipo> {

    private final MaquinaDAO maquinaDAO = new MaquinaDAO();
    private JComboBox<Maquina> cmbMaquina;
    private JComboBox<String> cmbDia;
    private JTextField txtInicio;
    private JTextField txtFin;
    private JTextField txtTotal;
    private JTextField txtOcupada;

    public VentanaDisponibilidadEquipo() {
        super("Disponibilidad de equipo", new DisponibilidadEquipoDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Sucursal", "Núm. inventario",
                            "Día", "Inicio", "Fin",
            "Cantidad total", "Cantidad ocupada"};
    }

    @Override
    protected Object[] fila(DisponibilidadEquipo d) {
        return new Object[]{d.getIdDispEquipo(), d.getNombreSucursal(),
            d.getNumInventario(), d.getDiaSemana(), mostrar(d.getHoraInicio()),
            mostrar(d.getHoraFin()), d.getCantidadTotal(), d.getCantidadOcupada()};
    }

    @Override
    protected String describir(DisponibilidadEquipo d) {
        return "#" + d.getIdDispEquipo() + " - equipo " + d.getNumInventario() + " ("
                + d.getDiaSemana() + " " + mostrar(d.getHoraInicio()) + ")";
    }

    @Override
    protected void crearCampos() {
        cmbMaquina = agregarCombo("Maquina:", (Maquina m) -> m.getNombreSucursal()
                + " - #" + m.getNumInventario() + " " + m.getTipo());
        cmbDia = agregarOpciones("Dia:", false, Dias.TODOS);
        txtInicio = agregarCampoHora("Hora de inicio:");
        txtFin = agregarCampoHora("Hora de fin:");
        txtTotal = agregarCampoTexto("Cantidad total:");
        txtOcupada = agregarCampoTexto("Cantidad ocupada:");
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbMaquina, maquinaDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(DisponibilidadEquipo d) {
        cmbMaquina.setSelectedIndex(-1);
        for (int i = 0; i < cmbMaquina.getItemCount(); i++) {
            Maquina m = cmbMaquina.getItemAt(i);
            if (m.getIdSucursal() == d.getIdSucursal()
                    && m.getNumInventario() == d.getNumInventario()) {
                cmbMaquina.setSelectedIndex(i);
                break;
            }
        }
        cmbDia.setSelectedItem(d.getDiaSemana());
        txtInicio.setText(mostrar(d.getHoraInicio()));
        txtFin.setText(mostrar(d.getHoraFin()));
        txtTotal.setText(String.valueOf(d.getCantidadTotal()));
        txtOcupada.setText(String.valueOf(d.getCantidadOcupada()));
    }

    @Override
    protected String validarFormulario() {
        String error = Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbMaquina), "una maquina"),
                Validacion.validarSeleccion(cmbDia.getSelectedItem(), "un dia"),
                Validacion.validarHora(txtInicio.getText(), "Hora de inicio"),
                Validacion.validarHora(txtFin.getText(), "Hora de fin"),
                Validacion.validarRangoHoras(txtInicio.getText(), txtFin.getText()),
                Validacion.validarEntero(txtTotal.getText(),
                                        "Cantidad total", 0, 10000),
                Validacion.validarEntero(txtOcupada.getText(),
                                        "Cantidad ocupada", 0, 10000));
        if (error == null && entero(txtOcupada) > entero(txtTotal)) {
            error = "La cantidad ocupada no puede ser mayor que"
                  + "la cantidad total.";
        }
        return error;
    }

    @Override
    protected DisponibilidadEquipo crearDesdeFormulario() {
        Maquina maquina = seleccion(cmbMaquina);
        return new DisponibilidadEquipo(0, maquina.getIdSucursal(),
                 maquina.getNumInventario(),
                opcion(cmbDia), hora(txtInicio), hora(txtFin), entero(txtTotal),
                entero(txtOcupada));
    }
}
