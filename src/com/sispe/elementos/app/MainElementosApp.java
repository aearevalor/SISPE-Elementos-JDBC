package com.sispe.elementos.app;

import com.sispe.elementos.dao.ElementoDAO;
import com.sispe.elementos.model.Elemento;

import java.util.List;
import java.util.Scanner;

/**
 * Aplicación de consola interactiva para la gestión de elementos en el sistema SISPE.
 *
 * @author Anderson Estivens Arévalo Rodríguez
 * @version 1.0.0
 */
public class MainElementosApp {

    private static final ElementoDAO elementoDAO = new ElementoDAO();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1:
                    registrarNuevoElemento();
                    break;
                case 2:
                    listarElementosInventario();
                    break;
                case 3:
                    buscarElementoPorCodigo();
                    break;
                case 4:
                    actualizarEstadoDeElemento();
                    break;
                case 5:
                    eliminarElementoInventario();
                    break;
                case 6:
                    System.out.println("\n[SISPE] Finalizando sesión del módulo de elementos. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n[ALERTA] Opción no válida. Ingrese un valor entre 1 y 6.");
            }
        } while (opcion != 6);
        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n=======================================================");
        System.out.println("  SISTEMA SISPE - GESTIÓN DE ELEMENTOS (GERENCIA CREA) ");
        System.out.println("=======================================================");
        System.out.println("1. Registrar nuevo elemento");
        System.out.println("2. Consultar catálogo de elementos");
        System.out.println("3. Buscar elemento por código de inventario");
        System.out.println("4. Actualizar estado operativo de un elemento");
        System.out.println("5. Eliminar elemento del sistema");
        System.out.println("6. Salir de la aplicación");
        System.out.println("=======================================================");
    }

    private static void registrarNuevoElemento() {
        System.out.println("\n--- REGISTRO DE NUEVO ELEMENTO ARTÍSTICO ---");
        System.out.print("Ingrese código de inventario (ej. CREA-CAS-003): ");
        String codigo = scanner.nextLine().trim();

        Elemento existente = elementoDAO.buscarPorCodigo(codigo);
        if (existente != null) {
            System.out.println("[ERROR] Ya existe un registro asignado al código " + codigo);
            return;
        }

        System.out.print("Ingrese nombre del elemento: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Ingrese categoría (Audiovisual, Sonido, Música, Danza, etc.): ");
        String categoria = scanner.nextLine().trim();

        System.out.print("Ingrese Sede Crea (ej. Crea Castilla, Crea Villas del Dorado): ");
        String sede = scanner.nextLine().trim();

        System.out.println("Seleccione el estado inicial del bien:");
        System.out.println("1. Disponible | 2. Prestado | 3. Mantenimiento | 4. Baja");
        int opcEstado = leerEntero("Estado [1-4]: ");
        String estado = mapearOpcionAEstado(opcEstado);

        Elemento nuevo = new Elemento(codigo, nombre, categoria, sede, estado);
        boolean exito = elementoDAO.insertarElemento(nuevo);
        if (exito) {
            System.out.println("[ÉXITO] Elemento registrado satisfactoriamente en SISPE.");
        } else {
            System.out.println("[ERROR] No se pudo consolidar el registro en la base de datos.");
        }
    }

    private static void listarElementosInventario() {
        System.out.println("\n--- CATÁLOGO GENERAL DE ELEMENTOS SISPE ---");
        List<Elemento> lista = elementoDAO.consultarTodos();
        if (lista.isEmpty()) {
            System.out.println("No hay elementos registrados en el inventario.");
            return;
        }
        imprimirEncabezadoTabla();
        for (Elemento el : lista) {
            System.out.println(el);
        }
        imprimirLineaSeparadora();
        System.out.println("Total de elementos inventariados: " + lista.size());
    }

    private static void buscarElementoPorCodigo() {
        System.out.println("\n--- CONSULTA ESPECÍFICA DE ELEMENTO ---");
        System.out.print("Ingrese el código de inventario a localizar: ");
        String codigo = scanner.nextLine().trim();

        Elemento el = elementoDAO.buscarPorCodigo(codigo);
        if (el != null) {
            imprimirEncabezadoTabla();
            System.out.println(el);
            imprimirLineaSeparadora();
        } else {
            System.out.println("[INFO] No se encontró ningún elemento asociado al código: " + codigo);
        }
    }

    private static void actualizarEstadoDeElemento() {
        System.out.println("\n--- ACTUALIZACIÓN DE ESTADO OPERATIVO ---");
        System.out.print("Ingrese el código del elemento a actualizar: ");
        String codigo = scanner.nextLine().trim();

        Elemento actual = elementoDAO.buscarPorCodigo(codigo);
        if (actual == null) {
            System.out.println("[ERROR] El elemento no existe en la base de datos.");
            return;
        }

        System.out.println("Elemento identificado: " + actual.getNombreElemento() + " | Estado actual: " + actual.getEstado());
        System.out.println("Seleccione el nuevo estado:");
        System.out.println("1. Disponible | 2. Prestado | 3. Mantenimiento | 4. Baja");
        int opcEstado = leerEntero("Nuevo estado [1-4]: ");
        String nuevoEstado = mapearOpcionAEstado(opcEstado);

        boolean exito = elementoDAO.actualizarEstadoElemento(codigo, nuevoEstado);
        if (exito) {
            System.out.println("[ÉXITO] Estado actualizado a: " + nuevoEstado);
        } else {
            System.out.println("[ERROR] No se pudo ejecutar la actualización del estado.");
        }
    }

    private static void eliminarElementoInventario() {
        System.out.println("\n--- ELIMINACIÓN DE ELEMENTO DEL INVENTARIO ---");
        System.out.print("Ingrese el código de inventario del elemento a eliminar: ");
        String codigo = scanner.nextLine().trim();

        Elemento el = elementoDAO.buscarPorCodigo(codigo);
        if (el == null) {
            System.out.println("[ERROR] No se encontró ningún elemento con el código " + codigo);
            return;
        }

        System.out.print("¿Confirma la eliminación física de '" + el.getNombreElemento() + "'? (S/N): ");
        String confirmacion = scanner.nextLine().trim();

        if (confirmacion.equalsIgnoreCase("S")) {
            boolean exito = elementoDAO.eliminarElemento(codigo);
            if (exito) {
                System.out.println("[ÉXITO] Elemento eliminado correctamente de la base de datos SISPE.");
            } else {
                System.out.println("[ERROR] Falló la operación de eliminación.");
            }
        } else {
            System.out.println("[INFO] Operación de eliminación cancelada por el usuario.");
        }
    }

    private static String mapearOpcionAEstado(int opc) {
        switch (opc) {
            case 2: return "Prestado";
            case 3: return "Mantenimiento";
            case 4: return "Baja";
            default: return "Disponible";
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String entrada = scanner.nextLine().trim();
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("[ALERTA] Entrada inválida. Ingrese un valor numérico entero.");
            }
        }
    }

    private static void imprimirEncabezadoTabla() {
        imprimirLineaSeparadora();
        System.out.printf("| %-4s | %-14s | %-32s | %-14s | %-22s | %-13s | %-19s |\n",
                "ID", "CÓDIGO", "NOMBRE ELEMENTO", "CATEGORÍA", "SEDE CREA", "ESTADO", "FECHA REGISTRO");
        imprimirLineaSeparadora();
    }

    private static void imprimirLineaSeparadora() {
        System.out.println("+------+----------------+----------------------------------+----------------+------------------------+---------------+---------------------+");
    }
}
