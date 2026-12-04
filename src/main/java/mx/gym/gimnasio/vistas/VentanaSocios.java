package mx.gym.gimnasio.vistas;

import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.socios.Socio;
import mx.gym.gimnasio.modelo.dao.SocioDAO;

/**
 * Consulta y modificación de la tabla Socio.
 *
 * @author hilce
 */
public class VentanaSocios extends VentanaBase<Socio> {

    private JTextField txtNombre;
    private JTextField txtNacimiento;
    private JTextField txtCalle;
    private JTextField txtColonia;
    private JTextField txtCiudad;
    private JTextField txtCodigoPostal;
    private JTextField txtCorreo;

    public VentanaSocios() {
        super("Socios", new SocioDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre completo", "Nacimiento", "Calle",
                            "Colonia", "Ciudad", "C.P.", "Correo electrónico"};
    }

    @Override
    protected Object[] fila(Socio s) {
        return new Object[]{s.getIdSocio(), s.getNombreCompleto(), 
            s.getFechaNacimiento(), s.getCalle(), s.getColonia(), s.getCiudad(),
            s.getCodigoPostal(), s.getCorreoElectronico()};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre completo:");
        txtNacimiento = agregarCampoFecha("Nacimiento:");
        txtCalle = agregarCampoTexto("Calle:");
        txtColonia = agregarCampoTexto("Colonia:");
        txtCiudad = agregarCampoTexto("Ciudad:");
        txtCodigoPostal = agregarCampoTexto("Código postal:");
        txtCorreo = agregarCampoTexto("Correo:");
    }

    @Override
    protected void llenarFormulario(Socio s) {
        txtNombre.setText(s.getNombreCompleto());
        txtNacimiento.setText(mostrar(s.getFechaNacimiento()));
        txtCalle.setText(s.getCalle());
        txtColonia.setText(s.getColonia());
        txtCiudad.setText(s.getCiudad());
        txtCodigoPostal.setText(s.getCodigoPostal());
        txtCorreo.setText(s.getCorreoElectronico());
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarTexto(txtNombre.getText(),
                                        "Nombre completo", 120),
                Validacion.validarFechaNoFutura(txtNacimiento.getText(),
                                                "Nacimiento"),
                Validacion.validarTexto(txtCalle.getText(), "Calle", 100),
                Validacion.validarTexto(txtColonia.getText(), "Colonia", 80),
                Validacion.validarTexto(txtCiudad.getText(), "Ciudad", 80),
                Validacion.validarCodigoPostal(txtCodigoPostal.getText()),
                Validacion.validarCorreo(txtCorreo.getText(), "Correo", 120));
    }

    @Override
    protected Socio crearDesdeFormulario() {
        return new Socio(0, texto(txtNombre), fecha(txtNacimiento),
                            texto(txtCalle), texto(txtColonia), texto(txtCiudad),
                            texto(txtCodigoPostal),texto(txtCorreo));
    }

    @Override
    protected String avisoAlEliminar(Socio s) {
        return "También se borrarán sus asistencias, contactos de emergencia e "
                + "inscripciones a sesiones.";
    }
}
