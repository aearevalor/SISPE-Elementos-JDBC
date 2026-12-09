package com.sispe.elementos.dao;

import com.sispe.elementos.config.ConexionDB;
import com.sispe.elementos.model.Elemento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) que gestiona las operaciones de persistencia para Elemento.
 *
 * @author Anderson Estivens Arévalo Rodríguez
 * @version 1.0.0
 */
public class ElementoDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO elementos (codigo_inventario, nombre_elemento, categoria, sede_crea, estado) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_CONSULTAR_TODOS =
            "SELECT id_elemento, codigo_inventario, nombre_elemento, categoria, sede_crea, estado, fecha_registro FROM elementos ORDER BY id_elemento ASC";

    private static final String SQL_BUSCAR_POR_CODIGO =
            "SELECT id_elemento, codigo_inventario, nombre_elemento, categoria, sede_crea, estado, fecha_registro FROM elementos WHERE codigo_inventario = ?";

    private static final String SQL_ACTUALIZAR_ESTADO =
            "UPDATE elementos SET estado = ? WHERE codigo_inventario = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM elementos WHERE codigo_inventario = ?";

    /**
     * Inserta un nuevo registro de elemento en la base de datos.
     *
     * @param elemento objeto con los atributos del nuevo bien artístico.
     * @return true si la inserción fue exitosa, false de lo contrario.
     */
    public boolean insertarElemento(Elemento elemento) {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR)) {

            ps.setString(1, elemento.getCodigoInventario());
            ps.setString(2, elemento.getNombreElemento());
            ps.setString(3, elemento.getCategoria());
            ps.setString(4, elemento.getSedeCrea());
            ps.setString(5, elemento.getEstado());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error JDBC al insertar elemento: " + e.getMessage());
            return false;
        }
    }

    /**
     * Recupera todos los elementos almacenados en la tabla elementos.
     *
     * @return List de objetos Elemento.
     */
    public List<Elemento> consultarTodos() {
        List<Elemento> lista = new ArrayList<>();
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_CONSULTAR_TODOS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearResultSetAElemento(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error JDBC al consultar elementos: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Busca un elemento por su identificador de inventario único institucional.
     *
     * @param codigoInventario código único asignado al elemento.
     * @return Elemento encontrado o null si no existe.
     */
    public Elemento buscarPorCodigo(String codigoInventario) {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_POR_CODIGO)) {

            ps.setString(1, codigoInventario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearResultSetAElemento(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error JDBC al buscar elemento por código: " + e.getMessage());
        }
        return null;
    }

    /**
     * Actualiza el estado operativo de un elemento inventariado.
     *
     * @param codigoInventario código único del elemento.
     * @param nuevoEstado nuevo estado ('Disponible', 'Prestado', 'Mantenimiento', 'Baja').
     * @return true si se actualizó el registro, false en caso contrario.
     */
    public boolean actualizarEstadoElemento(String codigoInventario, String nuevoEstado) {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR_ESTADO)) {

            ps.setString(1, nuevoEstado);
            ps.setString(2, codigoInventario);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error JDBC al actualizar estado del elemento: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina físicamente un elemento de la base de datos mediante su código.
     *
     * @param codigoInventario identificador de inventario a suprimir.
     * @return true si la eliminación fue efectiva, false si no se encontró o falló.
     */
    public boolean eliminarElemento(String codigoInventario) {
        try (Connection con = ConexionDB.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {

            ps.setString(1, codigoInventario);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error JDBC al eliminar elemento: " + e.getMessage());
            return false;
        }
    }

    private Elemento mapearResultSetAElemento(ResultSet rs) throws SQLException {
        return new Elemento(
                rs.getInt("id_elemento"),
                rs.getString("codigo_inventario"),
                rs.getString("nombre_elemento"),
                rs.getString("categoria"),
                rs.getString("sede_crea"),
                rs.getString("estado"),
                rs.getTimestamp("fecha_registro")
        );
    }
}

