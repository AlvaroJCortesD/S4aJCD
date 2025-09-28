package vehiculos;

import Vehiculos.Vehiculo;

// 4. Subclase Carro
public class Carro extends Vehiculo implements vehiculos.Combustible {

    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    // Sobrescribe el metodo abstracto
    @Override
    public void mover() {
        System.out.println("El carro " + getInfo() + " se desplaza sobre cuatro ruedas.");
    }

    // Implementa el metodo de la interfaz
    @Override
    public void recargar() {
        System.out.println("-> Carro recargando gasolina.");
    }
}