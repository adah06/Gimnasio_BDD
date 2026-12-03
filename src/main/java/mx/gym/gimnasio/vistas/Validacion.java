package mx.gym.gimnasio.vistas;

import java.math.BigDecimal;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 * Validación de los datos que el usuario escribe en los formularios
 * (adaptada de la clase Validacion de ApretonV1).
 * <p>
 * Cada método regresa el mensaje de error, o null si el dato es correcto.
 *
 * @author hilce
 */
public class Validacion {

    /** Monto máximo para precios y pagos (DECIMAL(10,2) en la BD). */
    public static final BigDecimal MONTO_MAX = new BigDecimal("99999999.99");

    private Validacion() {
        // solo métodos estáticos, no se crean objetos
    }

    // Textos

    /** Texto obligatorio con un largo máximo (el del VARCHAR de la BD). */
    public static String validarTexto(String texto, String campo, int max) {
        if (estaVacio(texto)) {
            return "El campo " + campo + " es obligatorio.";
        }
        if (texto.trim().length() > max) {
            return "El campo " + campo + " puede tener máximo " + max + " caracteres.";
        }
        return null;
    }

    /** Texto opcional: solo revisa el largo máximo si se escribió algo. */
    public static String validarTextoOpcional(String texto, String campo, int max) {
        if (estaVacio(texto)) {
            return null;
        }
        return validarTexto(texto, campo, max);
    }

    public static String validarCorreo(String correo, String campo, int max) {
        String error = validarTexto(correo, campo, max);
        if (error != null) {
            return error;
        }
        if (!correo.trim().matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            return "El campo " + campo + " no es un correo válido "
                    + "(ejemplo: nombre@correo.com).";
        }
        return null;
    }

    public static String validarCodigoPostal(String codigoPostal) {
        if (estaVacio(codigoPostal)) {
            return "El código postal es obligatorio.";
        }
        if (!codigoPostal.trim().matches("\\d{5}")) {
            return "El código postal debe tener 5 dígitos.";
        }
        return null;
    }

    public static String validarTelefono(String telefono, String campo) {
        if (estaVacio(telefono)) {
            return "El campo " + campo + " es obligatorio.";
        }
        if (!telefono.trim().matches("\\d{10}")) {
            return "El campo " + campo + " debe tener 10 dígitos, sin espacios.";
        }
        return null;
    }

    // Números

    /** Número entero obligatorio dentro de un rango (como validarStockActual). */
    public static String validarEntero(String texto, String campo, int min, int max) {
        if (estaVacio(texto)) {
            return "El campo " + campo + " es obligatorio.";
        }
        int valor;
        try {
            valor = Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return "El campo " + campo + " debe ser un número entero.";
        }
        if (valor < min || valor > max) {
            return "El campo " + campo + " debe estar entre " + min + " y " + max + ".";
        }
        return null;
    }

    /** Entero opcional: solo se valida si se escribió algo. */
    public static String validarEnteroOpcional(String texto, String campo, int min, int max) {
        if (estaVacio(texto)) {
            return null;
        }
        return validarEntero(texto, campo, min, max);
    }

    /**
     * Precio o monto (como validarPrecioCompra de ApretonV1).
     *
     * @param permitirCero true si el valor puede ser 0 (precio de un plan);
     *                     false si debe ser mayor a 0 (monto de un pago)
     */
    public static String validarMonto(String texto, String campo, boolean permitirCero) {
        if (estaVacio(texto)) {
            return "El campo " + campo + " es obligatorio.";
        }
        BigDecimal valor;
        try {
            valor = new BigDecimal(texto.trim());
        } catch (NumberFormatException e) {
            return "El campo " + campo + " debe ser un número (ejemplo 499.50).";
        }
        if (permitirCero ? valor.signum() < 0 : valor.signum() <= 0) {
            return "El campo " + campo + (permitirCero ? " no puede ser negativo."
                    : " debe ser mayor a 0.");
        }
        if (valor.compareTo(MONTO_MAX) > 0) {
            return "El campo " + campo + " no puede ser mayor a " + MONTO_MAX + ".";
        }
        if (valor.scale() > 2) {
            return "El campo " + campo + " puede tener máximo 2 decimales.";
        }
        return null;
    }

    // Fechas y horas

    /** Fecha obligatoria con formato aaaa-mm-dd. */
    public static String validarFecha(String texto, String campo) {
        if (estaVacio(texto)) {
            return "El campo " + campo + " es obligatorio.";
        }
        try {
            LocalDate.parse(texto.trim());
        } catch (DateTimeParseException e) {
            return "El campo " + campo + " debe tener el formato aaaa-mm-dd "
                    + "(ejemplo: 2026-12-03).";
        }
        return null;
    }

    public static String validarFechaOpcional(String texto, String campo) {
        if (estaVacio(texto)) {
            return null;
        }
        return validarFecha(texto, campo);
    }

    /** La fecha no puede ser posterior a hoy (nacimiento, asistencia). */
    public static String validarFechaNoFutura(String texto, String campo) {
        String error = validarFecha(texto, campo);
        if (error != null) {
            return error;
        }
        if (LocalDate.parse(texto.trim()).isAfter(LocalDate.now())) {
            return "El campo " + campo + " no puede ser una fecha futura.";
        }
        return null;
    }

    /**
     * Revisa que una fecha no sea anterior a otra. Si alguna está vacía o mal
     * escrita no hace nada (eso ya lo reporta validarFecha).
     */
    public static String validarFechaNoAnterior(String fecha, String referencia,
            String mensaje) {
        if (validarFecha(fecha, "") != null || validarFecha(referencia, "") != null) {
            return null;
        }
        if (LocalDate.parse(fecha.trim()).isBefore(LocalDate.parse(referencia.trim()))) {
            return mensaje;
        }
        return null;
    }

    /** Hora obligatoria con formato hh:mm en 24 horas. */
    public static String validarHora(String texto, String campo) {
        if (estaVacio(texto)) {
            return "El campo " + campo + " es obligatorio.";
        }
        if (convertirHora(texto) == null) {
            return "El campo " + campo + " debe tener el formato hh:mm en 24 horas "
                    + "(ejemplo: 07:30).";
        }
        return null;
    }

    /** Revisa que la hora de fin sea después de la de inicio. */
    public static String validarRangoHoras(String inicio, String fin) {
        Time hInicio = convertirHora(inicio);
        Time hFin = convertirHora(fin);
        if (hInicio != null && hFin != null && !hFin.after(hInicio)) {
            return "La hora de fin debe ser posterior a la hora de inicio.";
        }
        return null;
    }

    // Listas desplegables

    public static String validarSeleccion(Object seleccionado, String campo) {
        if (seleccionado == null) {
            return "Selecciona " + campo + ".";
        }
        return null;
    }

    // Apoyo

    /**
     * Regresa el primer error de la lista, o null si todos los datos son
     * correctos. Sirve para validar un formulario completo en una sola línea.
     */
    public static String primerError(String... errores) {
        for (String error : errores) {
            if (error != null) {
                return error;
            }
        }
        return null;
    }

    /** Convierte "7:30" o "07:30" a Time; regresa null si no es una hora válida. */
    public static Time convertirHora(String texto) {
        if (estaVacio(texto)) {
            return null;
        }
        String t = texto.trim();
        if (t.matches("\\d:\\d{2}(:\\d{2})?")) {
            t = "0" + t;
        }
        try {
            return Time.valueOf(LocalTime.parse(t));
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // Método para verificar si un campo está vacío.

    public static boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
