package com.gemamaisapanta.sistema.modelos;

/**
 * Motocicleta extiende Vehiculo y añade cilindrada.
 */
public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta() {
        super();
    }

    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) {
        super(placa, marca, modelo, precioDia);
        setCilindrada(cilindrada);
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("La cilindrada debe ser mayor que 0.");
        }
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return "Motocicleta | " + super.toString() + String.format(" | Cilindrada: %dcc", cilindrada);
    }
}
