package mx.gym.gimnasio.vistas;

import java.sql.SQLException;
import javax.swing.JComboBox;
import mx.gym.gimnasio.modelo.beans.clases.InscripcionSesion;
import mx.gym.gimnasio.modelo.beans.clases.Sesion;
import mx.gym.gimnasio.modelo.beans.socios.Socio;
import mx.gym.gimnasio.modelo.dao.InscripcionSesionDAO;
import mx.gym.gimnasio.modelo.dao.SesionDAO;
import mx.gym.gimnasio.modelo.dao.SocioDAO;

/**
 * Consulta y modificación de la tabla Inscripcion_Sesion.
 *
 * @author hilce
 */
public class VentanaInscripciones extends VentanaBase<InscripcionSesion> {

    private final SocioDAO socioDAO = new SocioDAO();
    private final SesionDAO sesionDAO = new SesionDAO();
    private JComboBox<Socio> cmbSocio;
    private JComboBox<Sesion> cmbSesion;

    public VentanaInscripciones() {
        super("Inscripciones a sesiones", new InscripcionSesionDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID socio", "Socio", "ID sesión", "Sesión",
                            "Fecha de inscripción"};
    }

    @Override
    protected Object[] fila(InscripcionSesion i) {
        return new Object[]{i.getIdSocio(), i.getNombreSocio(), i.getIdSesion(),
            i.getDescripcionSesion(), i.getFechaInscripcion()};
    }

    @Override
    protected String describir(InscripcionSesion i) {
        return i.getNombreSocio() + " en " + i.getDescripcionSesion();
    }

    @Override
    protected void crearCampos() {
        cmbSocio = agregarCombo("Socio:");
        cmbSesion = agregarCombo("Sesión:", (Sesion s) -> s + " - " +
                                 s.getDescripcionClase());
    }

    @Override
    protected void cargarCatalogos() throws SQLException {
        llenarCombo(cmbSocio, socioDAO.obtenerTodos(), false);
        llenarCombo(cmbSesion, sesionDAO.obtenerTodos(), false);
    }

    @Override
    protected void llenarFormulario(InscripcionSesion i) {
        seleccionarPorId(cmbSocio, i.getIdSocio(), Socio::getIdSocio);
        seleccionarPorId(cmbSesion, i.getIdSesion(), Sesion::getIdSesion);
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarSeleccion(seleccion(cmbSocio), "un socio"),
                Validacion.validarSeleccion(seleccion(cmbSesion), "una sesión"));
    }

    @Override
    protected InscripcionSesion crearDesdeFormulario() {
        Socio socio = seleccion(cmbSocio);
        Sesion sesion = seleccion(cmbSesion);
        return new InscripcionSesion(socio.getIdSocio(),
                                     sesion.getIdSesion(), null);
    }
}
