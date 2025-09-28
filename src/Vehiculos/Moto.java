package Vehiculos;

import Vehiculos.Vehiculo;

// 4. Subclase Moto
public class Moto extends Vehiculo {

    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    // Sobrescribe el metodo abstracto
    @Override
    public void mover() {
        System.out.println("La moto " + getInfo() + " acelera rápidamente.");
    }
}