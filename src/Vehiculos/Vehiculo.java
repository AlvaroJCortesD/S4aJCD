package Vehiculos;

// 2. Clase Abstracta Vehiculo
public abstract class Vehiculo {
    protected String marca;
    protected String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    // Metodo abstracto
    public abstract void mover();

    // Getter para polimorfismo en el main
    public String getInfo() {
        return marca + " " + modelo;
    }
}