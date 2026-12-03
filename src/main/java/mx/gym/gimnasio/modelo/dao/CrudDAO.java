package mx.gym.gimnasio.modelo.dao;

import java.sql.SQLException;
import java.util.List;

/**
 * Operaciones que todos los DAOs del gimnasio deben tener: consultar, crear,
 * editar y eliminar registros de una tabla.
 * <p>
 * actualizar y eliminar reciben el registro completo (y no solo un id) para
 * que también funcionen las tablas con llave compuesta, por ejemplo
 * Contacto_Emergencia (id_socio, telefono) o Maquina (id_sucursal,
 * num_inventario).
 *
 * @param <T> bean de la tabla (Socio, Pago, Clase, ...)
 * @author hilce
 */
public interface CrudDAO<T> {

    /** Trae todos los registros de la tabla. */
    List<T> obtenerTodos() throws SQLException;

    /** Inserta un registro nuevo. Regresa true si se guardó. */
    boolean insertar(T nuevo) throws SQLException;

    /**
     * Guarda los cambios de un registro.
     *
     * @param original registro como estaba en la BD (de aquí se toma la llave)
     * @param cambios  registro con los datos nuevos
     * @return true si se modificó
     */
    boolean actualizar(T original, T cambios) throws SQLException;

    /** Elimina el registro. Regresa true si se borró. */
    boolean eliminar(T registro) throws SQLException;
}
