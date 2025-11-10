package com.gemamaisapanta.sistema.modelos;

import java.util.Objects;

/**
 * Clase base: Vehiculo
 * Validaciones en setters y constructores.
 */
public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;
    private static int contadorVehiculos = 0;

    // Regex simple: letras, números, guión, entre 1 y 10 caracteres.
    private static final String PLACA_REGEX = "^[A-Za-z0-9-]{1,10}$";

    public Vehiculo() {
        contadorVehiculos++;
    }

    public Vehiculo(String placa, String marca, String modelo, double precioDia) {
        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setPrecioDia(precioDia);
        contadorVehiculos++;
    }

    public String getPlaca() {
        return placa;
    }

    /**
     * Valida placa: no nula, no vacía, cumple regex.
     */
    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        }
        String p = placa.trim().toUpperCase();
        if (!p.matches(PLACA_REGEX)) {
            throw new IllegalArgumentException("Formato de placa inválido. Solo letras, números y '-' (1-10 caracteres).");
        }
        this.placa = p;
    }

    public String getMarca() {
        return marca;
    }

    /**
     * Marca: si viene null, se normaliza a cadena vacía; no permitimos que contenga dígitos.
     */
    public void setMarca(String marca) {
        if (marca == null) {
            this.marca = "";
            return;
        }
        String m = marca.trim();
        if (!m.isEmpty() && m.matches(".*\\d.*")) {
            throw new IllegalArgumentException("La marca no puede contener números.");
        }
        this.marca = m;
    }

    public String getModelo() {
        return modelo;
    }

    /**
     * Modelo: no permitimos que sea solo números.
     */
    public void setModelo(String modelo) {
        if (modelo == null) {
            this.modelo = "";
            return;
        }
        String mo = modelo.trim();
        if (!mo.isEmpty() && mo.matches("^\\d+$")) {
            throw new IllegalArgumentException("El modelo no puede ser sólo números.");
        }
        this.modelo = mo;
    }

    public double getPrecioDia() {
        return precioDia;
    }

    /**
     * Precio por día: debe ser mayor que 0.
     */
    public void setPrecioDia(double precioDia) {
        if (precioDia <= 0) {
            throw new IllegalArgumentException("El precio por día debe ser mayor que 0.");
        }
        this.precioDia = precioDia;
    }

    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }

    @Override
    public String toString() {
        return String.format("Placa: %s | Marca: %s | Modelo: %s | Precio/día: %.2f",
                placa, marca, modelo, precioDia);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vehiculo vehiculo = (Vehiculo) o;
        return Objects.equals(placa, vehiculo.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }
}
