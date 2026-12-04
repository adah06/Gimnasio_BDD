package mx.gym.gimnasio.modelo.dao;

import java.sql.SQLException;
import java.util.List;

/**
 * Interfaz que conecta las operaciones de todos los DAOs: consultar, crear,
 * editar y eliminar registros de una tabla.
 *
 * @author hilce
 */
public interface CruDAOS<T> {

    // Obtiene todos los registros para la tabla.
    List<T> obtenerTodos() throws SQLException;

    // Inserta un registro nuevo
    boolean insertar(T nuevo) throws SQLException;

    
    // Guarda los cambios de un registro.
    boolean actualizar(T original, T cambios) throws SQLException;

    // Elimina datos del registro.
    boolean eliminar(T registro) throws SQLException;
}
