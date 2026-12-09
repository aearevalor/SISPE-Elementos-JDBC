package com.sispe.elementos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestor centralizado de conexiones JDBC hacia la base de datos MySQL del sistema SISPE.
 *
 * @author Anderson Estivens Arévalo Rodríguez
 * @version 1.0.0
 */
public class ConexionDB {

    private static final String CONTROLADOR_JDBC = "com.mysql.cj.jdbc.Driver";
    private static final String URL_BD = "jdbc:mysql://localhost:3306/sispe_jdbc?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO_BD = "root";
    private static final String PASSWORD_BD = "misionTic2022";

    static {
        try {
            Class.forName(CONTROLADOR_JDBC);
        } catch (ClassNotFoundException e) {
            System.err.println("Error crítico: No se encontró el controlador JDBC en el classpath.");
            e.printStackTrace();
        }
    }

    /**
     * Obtiene una nueva instancia de conexión activa hacia la base de datos MySQL.
     *
     * @return Connection objeto de conexión activo.
     * @throws SQLException si ocurre un error durante el enlace con el motor de base de datos.
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_BD, USUARIO_BD, PASSWORD_BD);
    }
}

