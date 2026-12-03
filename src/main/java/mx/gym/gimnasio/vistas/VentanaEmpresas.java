package mx.gym.gimnasio.vistas;

import java.time.Year;
import javax.swing.JTextField;
import mx.gym.gimnasio.modelo.beans.instalaciones.Empresa;
import mx.gym.gimnasio.modelo.dao.EmpresaDAO;

/**
 * Consulta y modificación de la tabla Empresa.
 *
 * @author hilce
 */
public class VentanaEmpresas extends VentanaBase<Empresa> {

    private JTextField txtNombre;
    private JTextField txtAnioInicio;

    public VentanaEmpresas() {
        super("Empresas", new EmpresaDAO());
        inicializar();
    }

    @Override
    protected String[] columnas() {
        return new String[]{"ID", "Nombre", "Año de inicio"};
    }

    @Override
    protected Object[] fila(Empresa e) {
        return new Object[]{e.getIdEmpresa(), e.getNombre(), e.getAnioInicio()};
    }

    @Override
    protected void crearCampos() {
        txtNombre = agregarCampoTexto("Nombre:");
        txtAnioInicio = agregarCampoTexto("Año de inicio:");
    }

    @Override
    protected void llenarFormulario(Empresa e) {
        txtNombre.setText(e.getNombre());
        txtAnioInicio.setText(String.valueOf(e.getAnioInicio()));
    }

    @Override
    protected String validarFormulario() {
        return Validacion.primerError(
                Validacion.validarTexto(txtNombre.getText(), "Nombre", 120),
                Validacion.validarEntero(txtAnioInicio.getText(), "Año de inicio",
                        1900, Year.now().getValue()));
    }

    @Override
    protected Empresa crearDesdeFormulario() {
        return new Empresa(0, texto(txtNombre), entero(txtAnioInicio));
    }
}
