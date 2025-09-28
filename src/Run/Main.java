package Run;

import Vehiculos.*;

public class Main {

    public static void main(String[] args) {
        System.out.println(" DEMOSTRACIÓN DE HERENCIA Y POLIMORFISMO ");

        // 1. Crear un arreglo de tipo Vehiculo (la clase abstracta)
        Vehiculo[] flota = new Vehiculo[4];

        // 2. Llenar el arreglo con subclases (esto es polimorfismo)
        flota[0] = new vehiculos.Carro("Toyota", "Corolla");
        flota[1] = new Vehiculos.Moto("Honda", "CBR600");
        flota[2] = new Vehiculos.Camion("Volvo", "FH16");
        flota[3] = new vehiculos.Carro("Tesla", "Model S");

        System.out.println("\n 1. Demostración del método abstracto/polimórfico mover() ");

        // 3. Iterar e invocar el metodo mover() polimórficamente
        // La JVM sabe qué metodo mover() llamar en tiempo de ejecución.
        for (Vehiculo v : flota) {
            v.mover();
        }

        System.out.println("\n 2. Demostración de la Interfaz Combustible ");

        // 4. Demostrar la interfaz Combustible 
        // Solo los objetos que implementan Combustible pueden ser tratados como tal.
        for (Vehiculo v : flota) {

            // Usamos 'instanceof' para verificar el tipo y evitar errores.
            if (v instanceof vehiculos.Combustible) {
                // Downcasting: Tratamos al Vehiculo como Combustible para usar recargar()
                vehiculos.Combustible c = (vehiculos.Combustible) v;
                c.recargar();

                // También podemos hacer un downcasting a Carro o Camion
                if (v instanceof vehiculos.Carro) {
                    System.out.println("  -> Es un carro, ¡es un vehículo ligero!");
                }
            } else {
                System.out.println(v.getInfo() + " no implementa Combustible o no requiere recarga.");
            }
        }

        System.out.println("\n--- FIN DE LA DEMOSTRACIÓN ---");
    }
}