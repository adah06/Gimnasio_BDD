package mx.gym.gimnasio.vistas;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import mx.gym.gimnasio.modelo.dao.CrudDAO;

/**
 * Ventana base para consultar y modificar una tabla de la BD (basada en la
 * ventana Inventario de ApretonV1).
 * <p>
 * Tiene la lista de registros, el buscador, el panel "Datos del registro" y
 * los botones Agregar, Guardar cambios, Eliminar y Limpiar. Cada tabla hereda
 * de esta clase y solo indica sus columnas y los campos de su formulario; las
 * altas, bajas y cambios se hacen aquí con el DAO de la tabla (CrudDAO).
 * <p>
 * Cada ventana debe llamar a {@code inicializar()} al final de su constructor.
 *
 * @param <T> bean de la tabla (Socio, Pago, Clase, ...)
 * @author hilce
 */
public abstract class VentanaBase<T> extends JFrame {

    /** DAO de la tabla; hace las altas, bajas y cambios. */
    protected final CrudDAO<T> dao;
    private final String titulo;

    /** Todos los registros de la tabla. */
    private List<T> registros = new ArrayList<>();
    /** Registros que se ven en la lista (todos o el resultado de la búsqueda). */
    private List<T> registrosMostrados = new ArrayList<>();
    /** Registro cargado en el formulario (null = se va a capturar uno nuevo). */
    private T registroSeleccionado;

    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JTextField txtBuscar;
    private JLabel lblTotal;
    private JPanel panelDatos;

    /** Campos del formulario (para limpiarlos) y posición del siguiente. */
    private final List<JComponent> campos = new ArrayList<>();
    private int siguienteY = 26;
    private boolean tieneFechasOHoras = false;

    /**
     * @param titulo nombre de la tabla que se muestra en la ventana
     * @param dao    DAO de la tabla
     */
    protected VentanaBase(String titulo, CrudDAO<T> dao) {
        this.titulo = titulo;
        this.dao = dao;
        this.registroSeleccionado = null;
        configurarVentana();
    }

    // =====================================================================
    // Lo que cada tabla debe definir
    // =====================================================================

    /** Encabezados de las columnas de la lista. */
    protected abstract String[] columnas();

    /** Valores de una fila, en el mismo orden que columnas(). */
    protected abstract Object[] fila(T registro);

    /** Crea los campos del formulario con agregarCampoTexto, agregarCombo, etc. */
    protected abstract void crearCampos();

    /** Pasa los datos del registro seleccionado a los campos. */
    protected abstract void llenarFormulario(T registro);

    /**
     * Revisa los campos con los métodos de Validacion.
     *
     * @return el mensaje del primer error, o null si todo está bien
     */
    protected abstract String validarFormulario();

    /**
     * Arma el bean con los datos del formulario (se llama solo si
     * validarFormulario regresó null, así que los datos ya son correctos).
     */
    protected abstract T crearDesdeFormulario();

    /** Llena las listas desplegables de llaves foráneas. Opcional. */
    protected void cargarCatalogos() throws SQLException {
    }

    /**
     * Se llama al seleccionar un registro (true) o al limpiar (false). Sirve
     * para bloquear campos que son llave y no se pueden cambiar. Opcional.
     */
    protected void modoEdicion(boolean editando) {
    }

    /** Texto del registro en la confirmación de borrado. */
    protected String describir(T registro) {
        Object[] f = fila(registro);
        return f.length > 1 ? f[0] + " - " + f[1] : String.valueOf(f[0]);
    }

    /** Aviso de lo que la BD borra en cascada (ON DELETE CASCADE). Opcional. */
    protected String avisoAlEliminar(T registro) {
        return null;
    }

    // =====================================================================
    // Construcción de la ventana
    // =====================================================================

    /** Arma los componentes y carga los datos. Va al final del constructor de cada ventana. */
    protected final void inicializar() {
        inicializarComponentes();
        crearCampos();
        if (tieneFechasOHoras) {
            JLabel lblFormato = new JLabel("Fechas: aaaa-mm-dd   Horas: hh:mm (24 h)");
            lblFormato.setForeground(Color.GRAY);
            lblFormato.setBounds(15, 478, 290, 22);
            panelDatos.add(lblFormato);
        }
        try {
            cargarCatalogos();
        } catch (SQLException e) {
            mostrarErrorBD(e, "cargar las listas");
        }
        recargarTabla();
        limpiarFormulario();
    }

    /** Configura las propiedades generales del JFrame. */
    private void configurarVentana() {
        this.setTitle(titulo + " - Gimnasio FitZone");
        this.setSize(1120, 670);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(null);
    }

    /** Crea, posiciona y asigna los eventos a los componentes comunes. */
    private void inicializarComponentes() {
        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Dialog", Font.BOLD, 16));
        lblTitulo.setBounds(310, 15, 450, 30);
        this.add(lblTitulo);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(990, 15, 100, 28);
        this.add(btnRegresar);

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("Dialog", Font.BOLD, 12));
        lblBuscar.setBounds(20, 58, 50, 25);
        this.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(70, 58, 220, 25);
        this.add(txtBuscar);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(300, 58, 100, 26);
        this.add(btnBuscar);

        JButton btnMostrarTodo = new JButton("Mostrar todo");
        btnMostrarTodo.setBounds(410, 58, 130, 26);
        this.add(btnMostrarTodo);

        modeloTabla = new DefaultTableModel(columnas(), 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.setRowHeight(22);

        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBounds(20, 95, 735, 473);
        this.add(scrollTabla);

        panelDatos = new JPanel();
        panelDatos.setLayout(null);
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos del registro"));
        panelDatos.setBounds(770, 55, 320, 513);
        this.add(panelDatos);

        lblTotal = new JLabel();
        lblTotal.setBounds(20, 585, 210, 30);
        this.add(lblTotal);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(243, 585, 105, 30);
        this.add(btnAgregar);

        JButton btnGuardarCambios = new JButton("Guardar cambios");
        btnGuardarCambios.setBounds(360, 585, 145, 30);
        this.add(btnGuardarCambios);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(517, 585, 105, 30);
        this.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(634, 585, 105, 30);
        this.add(btnLimpiar);

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarRegistroSeleccionado();
            }
        });

        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                regresarAlMenu();
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscar();
            }
        });

        txtBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscar();
            }
        });

        btnMostrarTodo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtBuscar.setText("");
                llenarTabla(registros);
            }
        });

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarRegistro();
            }
        });

        btnGuardarCambios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarCambios();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarRegistro();
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });
    }

    // =====================================================================
    // Campos del formulario (se usan en crearCampos)
    // =====================================================================

    /** Pone la etiqueta y el campo en el siguiente renglón del panel. */
    private void agregarCampo(String etiqueta, JComponent campo) {
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Dialog", Font.BOLD, 12));
        lbl.setBounds(15, siguienteY, 125, 24);
        panelDatos.add(lbl);

        campo.setBounds(140, siguienteY, 165, 24);
        panelDatos.add(campo);

        campos.add(campo);
        siguienteY += 30;
    }

    protected JTextField agregarCampoTexto(String etiqueta) {
        JTextField txt = new JTextField();
        agregarCampo(etiqueta, txt);
        return txt;
    }

    protected JTextField agregarCampoFecha(String etiqueta) {
        JTextField txt = agregarCampoTexto(etiqueta);
        txt.setToolTipText("Formato aaaa-mm-dd, por ejemplo 2026-12-03");
        tieneFechasOHoras = true;
        return txt;
    }

    protected JTextField agregarCampoHora(String etiqueta) {
        JTextField txt = agregarCampoTexto(etiqueta);
        txt.setToolTipText("Formato hh:mm en 24 horas, por ejemplo 18:30");
        tieneFechasOHoras = true;
        return txt;
    }

    protected JCheckBox agregarCasilla(String etiqueta) {
        JCheckBox chk = new JCheckBox();
        agregarCampo(etiqueta, chk);
        return chk;
    }

    /** Lista de opciones fijas; si es editable también se puede escribir. */
    protected JComboBox<String> agregarOpciones(String etiqueta, boolean editable,
            String... opciones) {
        JComboBox<String> cmb = new JComboBox<String>(opciones);
        cmb.setEditable(editable);
        cmb.setSelectedIndex(-1);
        agregarCampo(etiqueta, cmb);
        return cmb;
    }

    /** Lista desplegable para una llave foránea; muestra el toString() del bean. */
    protected <E> JComboBox<E> agregarCombo(String etiqueta) {
        return agregarCombo(etiqueta, new Function<E, String>() {
            @Override
            public String apply(E e) {
                return String.valueOf(e);
            }
        });
    }

    /** Lista desplegable con un texto propio para cada elemento. */
    protected <E> JComboBox<E> agregarCombo(String etiqueta, final Function<E, String> texto) {
        final JComboBox<E> cmb = new JComboBox<E>();
        cmb.setRenderer(new DefaultListCellRenderer() {
            @Override
            @SuppressWarnings("unchecked")
            public Component getListCellRendererComponent(JList<?> list,
                    Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index,
                        isSelected, cellHasFocus);
                if (value == null) {
                    // null = opción "(ninguno)" en llaves que aceptan NULL
                    setText(index == -1 && cmb.getSelectedIndex() == -1 ? " " : "(ninguno)");
                } else {
                    setText(texto.apply((E) value));
                }
                return this;
            }
        });
        agregarCampo(etiqueta, cmb);
        return cmb;
    }

    /**
     * Llena una lista desplegable.
     *
     * @param conNinguno agrega "(ninguno)" al inicio, para llaves que aceptan NULL
     */
    protected <E> void llenarCombo(JComboBox<E> cmb, List<E> elementos, boolean conNinguno) {
        cmb.removeAllItems();
        if (conNinguno) {
            cmb.addItem(null);
        }
        for (E e : elementos) {
            cmb.addItem(e);
        }
        cmb.setSelectedIndex(-1);
    }

    /** Selecciona el elemento que tenga ese id (null = "(ninguno)"). */
    protected <E> void seleccionarPorId(JComboBox<E> cmb, Integer id, ToIntFunction<E> idDe) {
        for (int i = 0; i < cmb.getItemCount(); i++) {
            E e = cmb.getItemAt(i);
            if ((e == null && id == null)
                    || (e != null && id != null && idDe.applyAsInt(e) == id)) {
                cmb.setSelectedIndex(i);
                return;
            }
        }
        cmb.setSelectedIndex(-1);
    }

    // =====================================================================
    // Lectura de campos (para crearDesdeFormulario)
    // =====================================================================

    protected static String texto(JTextField txt) {
        return txt.getText().trim();
    }

    /** Texto o null si está vacío (columnas que aceptan NULL). */
    protected static String textoONulo(JTextField txt) {
        return Validacion.estaVacio(txt.getText()) ? null : texto(txt);
    }

    protected static int entero(JTextField txt) {
        return Integer.parseInt(texto(txt));
    }

    protected static Integer enteroONulo(JTextField txt) {
        return Validacion.estaVacio(txt.getText()) ? null : entero(txt);
    }

    protected static double decimal(JTextField txt) {
        return Double.parseDouble(texto(txt));
    }

    protected static Date fecha(JTextField txt) {
        return Date.valueOf(texto(txt));
    }

    protected static Date fechaONula(JTextField txt) {
        return Validacion.estaVacio(txt.getText()) ? null : fecha(txt);
    }

    protected static Time hora(JTextField txt) {
        return Validacion.convertirHora(txt.getText());
    }

    /** Texto de una lista de opciones (si es editable, lo que se escribió). */
    protected static String opcion(JComboBox<String> cmb) {
        Object valor = cmb.isEditable() ? cmb.getEditor().getItem() : cmb.getSelectedItem();
        return valor == null ? "" : valor.toString().trim();
    }

    /** Elemento seleccionado de una lista desplegable (null si no hay). */
    @SuppressWarnings("unchecked")
    protected static <E> E seleccion(JComboBox<E> cmb) {
        return (E) cmb.getSelectedItem();
    }

    // Para mostrar valores en el formulario

    protected static String mostrar(Date fecha) {
        return fecha == null ? "" : fecha.toString();
    }

    protected static String mostrar(Time hora) {
        return hora == null ? "" : hora.toString().substring(0, 5);
    }

    protected static String mostrar(Number numero) {
        return numero == null ? "" : numero.toString();
    }

    // =====================================================================
    // Lista de registros
    // =====================================================================

    /** Vuelve a consultar la tabla en la BD y la muestra. */
    public void recargarTabla() {
        try {
            registros = dao.obtenerTodos();
        } catch (SQLException e) {
            registros = new ArrayList<>();
            mostrarErrorBD(e, "consultar los registros");
        }
        llenarTabla(registros);
    }

    /** Muestra una lista de registros en la tabla. */
    public void llenarTabla(List<T> lista) {
        modeloTabla.setRowCount(0);
        registrosMostrados = new ArrayList<>(lista);
        for (T registro : lista) {
            Object[] valores = fila(registro);
            for (int i = 0; i < valores.length; i++) {
                if (valores[i] == null) {
                    valores[i] = ""; // los NULL se ven vacíos
                }
            }
            modeloTabla.addRow(valores);
        }
        lblTotal.setText(lista.size() + " registro(s)");
    }

    /** Busca el texto en todas las columnas de la lista. */
    private void buscar() {
        String buscado = txtBuscar.getText().trim().toLowerCase();
        if (buscado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriba un texto para buscar.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        List<T> resultado = new ArrayList<>();
        for (T registro : registros) {
            for (Object valor : fila(registro)) {
                if (valor != null && valor.toString().toLowerCase().contains(buscado)) {
                    resultado.add(registro);
                    break;
                }
            }
        }
        if (resultado.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No se encontraron registros con \"" + txtBuscar.getText().trim() + "\".",
                    "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        llenarTabla(resultado);
    }

    /** Carga en el formulario el registro de la fila seleccionada. */
    private void cargarRegistroSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }
        registroSeleccionado = registrosMostrados.get(fila);
        llenarFormulario(registroSeleccionado);
        modoEdicion(true);
    }

    /** Registro que se está editando (null si se captura uno nuevo). */
    protected T getRegistroSeleccionado() {
        return registroSeleccionado;
    }

    /** Deja el formulario vacío para capturar un registro nuevo. */
    public void limpiarFormulario() {
        registroSeleccionado = null;
        tabla.clearSelection();
        for (JComponent campo : campos) {
            if (campo instanceof JTextField) {
                ((JTextField) campo).setText("");
            } else if (campo instanceof JComboBox) {
                JComboBox<?> cmb = (JComboBox<?>) campo;
                cmb.setSelectedIndex(-1);
                if (cmb.isEditable()) {
                    cmb.getEditor().setItem("");
                }
            } else if (campo instanceof JCheckBox) {
                ((JCheckBox) campo).setSelected(false);
            }
        }
        modoEdicion(false);
    }

    // =====================================================================
    // Altas, cambios y bajas (adaptados de Inventario de ApretonV1)
    // =====================================================================

    /** Valida el formulario y registra un nuevo registro en la BD. */
    private void agregarRegistro() {
        if (registroSeleccionado != null) {
            JOptionPane.showMessageDialog(this,
                    "Presione Limpiar antes de registrar uno nuevo.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String error = validarFormulario();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Dato inválido",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        T nuevo = crearDesdeFormulario();
        try {
            if (dao.insertar(nuevo)) {
                recargarTabla();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this, "Registro agregado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo guardar el registro en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            mostrarErrorBD(e, "agregar");
        }
    }

    /** Valida las modificaciones del registro seleccionado y las guarda en la BD. */
    private void guardarCambios() {
        if (registroSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un registro de la tabla para editar.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String error = validarFormulario();
        if (error != null) {
            JOptionPane.showMessageDialog(this, error, "Dato inválido",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        T cambios = crearDesdeFormulario();
        try {
            if (dao.actualizar(registroSeleccionado, cambios)) {
                recargarTabla();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this, "Cambios guardados correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al actualizar el registro en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            mostrarErrorBD(e, "guardar los cambios");
        }
    }

    /** Pide confirmación y elimina el registro seleccionado de la BD. */
    private void eliminarRegistro() {
        if (registroSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un registro de la tabla para eliminar.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String aviso = avisoAlEliminar(registroSeleccionado);
        int confirmar = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el registro \"" + describir(registroSeleccionado) + "\"?"
                + (aviso == null ? "" : "\n\nAtención: " + aviso),
                "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirmar != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (dao.eliminar(registroSeleccionado)) {
                recargarTabla();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this, "Registro eliminado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo eliminar el registro de la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            mostrarErrorBD(e, "eliminar");
        }
    }

    /** Cierra esta ventana y regresa al menú principal. */
    private void regresarAlMenu() {
        MenuPrincipal menu = new MenuPrincipal();
        menu.setVisible(true);
        this.dispose();
    }

    // =====================================================================
    // Mensajes de error de la BD
    // =====================================================================

    /**
     * Mensajes para las restricciones UNIQUE y CHECK de la BD Gimnasio. MySQL
     * pone el nombre de la restricción en el error, así que se busca ahí.
     */
    private static final String[][] RESTRICCIONES = {
        {"uq_socio_correo", "Ya hay un socio registrado con ese correo electrónico."},
        {"uq_encargado_sucursal", "Esa sucursal ya tiene un encargado (solo se permite uno por sucursal)."},
        {"uq_afluencia_horario", "Ese horario semanal ya tiene un registro de mayor afluencia."},
        {"uq_catalogo_nombre", "Ya existe un plan con ese nombre."},
        {"uq_disciplina_nombre", "Ya existe una disciplina con ese nombre."},
        {"uq_beneficio_nombre", "Ya existe un beneficio con ese nombre."},
        {"ck_clase_horas", "La hora de fin debe ser posterior a la hora de inicio."},
        {"ck_horario_horas", "La hora de fin debe ser posterior a la hora de inicio."},
        {"ck_dispeq_horas", "La hora de fin debe ser posterior a la hora de inicio."},
        {"ck_dispeq_ocupada", "La cantidad ocupada debe estar entre 0 y la cantidad total."},
        {"ck_membresia_fechas", "El vencimiento no puede ser anterior a la fecha de inicio."},
        {"ck_pago_monto", "El monto debe ser mayor que 0."},
        {"ck_clase_cupo", "El cupo máximo debe ser mayor que 0."},
        {"ck_catalogo_duracion", "La duración del plan debe ser mayor que 0."},
        {"ck_catalogo_precio", "El precio no puede ser negativo."},
        {"ck_afluencia_promedio", "Las asistencias promedio no pueden ser negativas."},
    };

    /** Muestra un error de la BD con un mensaje entendible. */
    protected void mostrarErrorBD(SQLException e, String accion) {
        String msg = e.getMessage() == null ? "" : e.getMessage();
        String estado = e.getSQLState() == null ? "" : e.getSQLState();
        String texto = null;

        if (msg.startsWith("Regla de negocio:")) {
            // reglas que revisan los DAOs (membresía vigente, cupo, contactos...)
            texto = msg.substring("Regla de negocio:".length()).trim();
        }
        for (int i = 0; texto == null && i < RESTRICCIONES.length; i++) {
            if (msg.contains(RESTRICCIONES[i][0])) {
                texto = RESTRICCIONES[i][1];
            }
        }
        if (texto == null && estado.startsWith("08")) {
            texto = "No hay conexión con la base de datos. Revise que MySQL esté "
                    + "encendido y los datos de MySQLConnectionManager.";
        }
        if (texto == null) {
            switch (e.getErrorCode()) {
                case 1451:
                    texto = "No se puede " + accion + " porque hay otros registros "
                            + "que dependen de este (por ejemplo pagos, membresías o "
                            + "clases). Elimine o cambie primero esos registros.";
                    break;
                case 1452:
                    texto = "El registro relacionado que eligió no existe.";
                    break;
                case 1062:
                    texto = "Ya existe un registro con esos mismos datos.";
                    break;
                case 1406:
                    texto = "Algún dato es demasiado largo para la base de datos.";
                    break;
                default:
                    texto = "Error de base de datos.";
            }
            texto += "\n\nDetalle: " + msg;
        }
        JOptionPane.showMessageDialog(this, texto, "No se pudo " + accion,
                JOptionPane.ERROR_MESSAGE);
    }
}
