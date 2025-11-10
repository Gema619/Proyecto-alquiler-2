package com.gemamaisapanta.sistema.modelos;

/**
 * Coche extiende Vehiculo y añade numPuertas.
 */
public class Coche extends Vehiculo {
    private int numPuertas;

    public Coche() {
        super();
    }

    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) {
        super(placa, marca, modelo, precioDia);
        setNumPuertas(numPuertas);
    }

    public int getNumPuertas() {
        return numPuertas;
    }

    public void setNumPuertas(int numPuertas) {
        if (numPuertas < 1) {
            throw new IllegalArgumentException("El coche debe tener al menos 1 puerta.");
        }
        this.numPuertas = numPuertas;
    }

    @Override
    public String toString() {
        return "Coche | " + super.toString() + String.format(" | Puertas: %d", numPuertas);
    }
}

