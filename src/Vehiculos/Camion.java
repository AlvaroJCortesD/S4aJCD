package Vehiculos;

import Vehiculos.Vehiculo;

// 4. Subclase Camion
public class Camion extends Vehiculo implements vehiculos.Combustible {

    public Camion(String marca, String modelo) {
        super(marca, modelo);
    }

    // Sobrescribe el metodo abstracto
    @Override
    public void mover() {
        System.out.println("El camión " + getInfo() + " avanza lentamente con su carga pesada.");
    }

    // Implementa el metodo de la interfaz
    @Override
    public void recargar() {
        System.out.println("-> Camión recargando diesel.");
    }
}