package mx.gym.gimnasio.vistas;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.clases.HorarioMayorAfluencia;
import mx.gym.gimnasio.modelo.beans.clases.HorarioSemanal;
import mx.gym.gimnasio.modelo.beans.instalaciones.Sucursal;
import mx.gym.gimnasio.modelo.dao.HorarioMayorAfluenciaDAO;
import mx.gym.gimnasio.modelo.dao.HorarioSemanalDAO;
import mx.gym.gimnasio.modelo.dao.SucursalDAO;

/**
 * Consulta y modificación de la tabla Horario_MayorAfluencia.
 *
 * @author hilce
 */
public class VentanaHorariosAfluencia extends VentanaBase<HorarioMayorAfluencia> {

    private final HorarioSemanalDAO horarioDAO = new HorarioSemanalDAO();
    private final SucursalDAO sucursalDAO = new SucursalDAO();
    private final Map<Integer, String> horarios = new HashMap<>();
    private JComboBox<HorarioSemanal> cmbHorario;
    private JComboBox<Sucursal> cmbSucursal;
    private JTextField txtFecha;
    private JComboBox<String> cmbNivel;
    private JTextField txtAsistencias;
    private JTextField txtObservaciones;

    public VentanaHorariosAfluencia() {
        super("Horarios de mayor afluencia", new HorarioMayorAfluenciaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Horario semanal", "Sucursal", "Fecha",
            "Nivel", "Asistencias promedio", "Observaciones"};
    }

    @Override
    protected Object[] fila(HorarioMayorAfluencia a) {
        return new Object[]{a.getIdMayorAfluencia(),
            horarios.get(a.getIdHorarioSemanal()), a.getNombreSucursal(),
            a.getFecha(), a.getNivelAfluencia(), a.getAsistenciasPromedio(),
            a.getObservaciones()};
    }

    @Override
    protected void crearCampos() {
        cmbHorario = agregarCombo("Horario semanal:",
                (HorarioSemanal h) -> h + " - " + h.getNombreSucursal());
        cmbSucursal = agregarCombo("Sucursal:");
        txtFecha = agregarCampoFecha("Fecha:");
        cmbNivel = agregarOpciones("Nivel:", true, "bajo", "medio", "alto");
        txtAsistencias = agregarCampoTexto("Asist. promedio:");
        txtObservaciones = agregarCampoTexto("Observaciones:");

        cmbHorario.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                HorarioSemanal h = seleccion(cmbHorario);
                if (h != null) {
                    seleccionarPorId(cmbSucursal, h.getIdSucursal(),
                                     Sucursal::getIdSucursal);
                }
            }
        });
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        List<HorarioSemanal> lista = horarioDAO.obtenerTodos();
        horarios.clear();
        for (HorarioSemanal h : lista) {
            horarios.put(h.getIdHorarioSemanal(), h.toString());
        }
        llenarCombo(cmbHorario, lista, false);
        llenarCombo(cmbSucursal, sucursalDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(HorarioMayorAfluencia a) {
        seleccionarPorId(cmbHorario, a.getIdHorarioSemanal(),
                         HorarioSemanal::getIdHorarioSemanal);
        seleccionarPorId(cmbSucursal, a.getIdSucursal(),
                         Sucursal::getIdSucursal);
        txtFecha.setText(mostrar(a.getFecha()));
        cmbNivel.setSelectedItem(a.getNivelAfluencia());
        txtAsistencias.setText(mostrar(a.getAsistenciasPromedio()));
        txtObservaciones.setText(a.getObservaciones() ==
                                 null ? "" : a.getObservaciones());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbHorario),
                                            "un horario semanal"),
                Validacion.validarSeleccion(seleccion(cmbSucursal),
                                            "una sucursal"),
                Validacion.validarFecha(txtFecha.getText(), "Fecha"),
                Validacion.validarTexto(opcion(cmbNivel), "Nivel", 30),
                Validacion.validarEnteroOpcional(txtAsistencias.getText(),
                        "Asistencias promedio", 0, 100000),
                Validacion.validarTextoOpcional(txtObservaciones.getText(),
                                                "Observaciones", 150));
    }

    @Override
    protected HorarioMayorAfluencia crearDesdeFormulario() {
        HorarioSemanal horario = seleccion(cmbHorario);
        Sucursal sucursal = seleccion(cmbSucursal);
        return new HorarioMayorAfluencia(0, horario.getIdHorarioSemanal(),
                sucursal.getIdSucursal(), fecha(txtFecha), opcion(cmbNivel),
                enteroONulo(txtAsistencias), textoONulo(txtObservaciones));
    }
}
