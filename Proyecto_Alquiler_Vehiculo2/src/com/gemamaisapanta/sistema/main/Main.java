package com.gemamaisapanta.sistema.main;

import com.gemamaisapanta.sistema.excepciones.DatosInvalidosException;
import com.gemamaisapanta.sistema.modelos.Coche;
import com.gemamaisapanta.sistema.modelos.Motocicleta;
import com.gemamaisapanta.sistema.modelos.Vehiculo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Main con validaciones robustas:
 * - Validación de placa (formato y existencia en inventario)
 * - Validación de número de días (entero positivo)
 * - Validación de formato en marca/modelo si fuera necesario
 * - Reintentos hasta entrada válida
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Vehiculo> inventario = new ArrayList<>();

        // Crear inventario inicial con validaciones internas (constructores ya validan)
        try {
            agregarSiNoExiste(inventario, new Coche("ABC123", "Toyota", "Corolla", 30.0, 4));
            agregarSiNoExiste(inventario, new Coche("DEF456", "Hyundai", "Accent", 28.0, 4));
            agregarSiNoExiste(inventario, new Motocicleta("MOTO1", "Honda", "CBR", 20.0, 250));
        } catch (IllegalArgumentException e) {
            System.err.println("Error creando inventario inicial: " + e.getMessage());
            scanner.close();
            return;
        }

        System.out.println("----- INVENTARIO -----");
        for (Vehiculo v : inventario) System.out.println(v);
        System.out.println("----------------------");

        // Pedir placa (reintentar hasta que sea válida y exista en inventario)
        String placa;
        while (true) {
            System.out.print("Ingrese la placa del vehículo a alquilar: ");
            placa = scanner.nextLine().trim().toUpperCase();
            if (placa.isEmpty()) {
                System.out.println("La placa no puede estar vacía. Intente nuevamente.");
                continue;
            }
            // formato básico: letras/números/guion, 1-10 chars (igual que Vehiculo)
            if (!placa.matches("^[A-Za-z0-9-]{1,10}$")) {
                System.out.println("Formato de placa inválido. Use sólo letras, números o '-' (1-10 caracteres).");
                continue;
            }
            // existe en inventario?
            if (buscarPorPlaca(inventario, placa) == null) {
                System.out.println("No existe un vehículo con esa placa en el inventario. Verifique y vuelva a intentar.");
                continue;
            }
            break; // placa válida y existe
        }

        // Pedir días (reintentar hasta entero positivo)
        int dias = 0;
        while (true) {
            System.out.print("Ingrese número de días de alquiler: ");
            String diasStr = scanner.nextLine().trim();
            if (diasStr.isEmpty()) {
                System.out.println("Debe ingresar el número de días. Intente nuevamente.");
                continue;
            }
            try {
                dias = Integer.parseInt(diasStr);
            } catch (NumberFormatException nfe) {
                System.out.println("Formato inválido: debe ingresar un número entero. Ej: 3");
                continue;
            }
            if (dias <= 0) {
                System.out.println("El número de días debe ser mayor que 0. Intente nuevamente.");
                continue;
            }
            break;
        }

        // Obtener vehículo y calcular total
        try {
            Vehiculo seleccionado = buscarPorPlaca(inventario, placa);
            // por seguridad, comprobamos null (aunque ya comprobamos existencia)
            if (seleccionado == null) {
                throw new DatosInvalidosException("Vehículo no encontrado al calcular el total (error inesperado).");
            }
            double total = seleccionado.getPrecioDia() * dias;
            System.out.println("Vehículo seleccionado: " + seleccionado);
            System.out.printf("Total a pagar por %d día(s): %.2f%n", dias, total);
        } catch (DatosInvalidosException die) {
            System.err.println("Error: " + die.getMessage());
        } catch (IllegalArgumentException iae) {
            System.err.println("Error de validación interna: " + iae.getMessage());
        } finally {
            scanner.close();
        }

        System.out.println("Cantidad de vehículos instanciados: " + Vehiculo.getContadorVehiculos());
    }

    /**
     * Busca vehículo por placa (case-insensitive).
     */
    private static Vehiculo buscarPorPlaca(List<Vehiculo> lista, String placa) {
        if (placa == null) return null;
        for (Vehiculo v : lista) {
            if (placa.equalsIgnoreCase(v.getPlaca())) return v;
        }
        return null;
    }

    /**
     * Agrega un vehículo a la lista solo si su placa no existe ya (evita duplicados).
     */
    private static void agregarSiNoExiste(List<Vehiculo> lista, Vehiculo vehiculo) {
        if (buscarPorPlaca(lista, vehiculo.getPlaca()) != null) {
            throw new IllegalArgumentException("Ya existe un vehículo con placa: " + vehiculo.getPlaca());
        }
        lista.add(vehiculo);
    }
}
