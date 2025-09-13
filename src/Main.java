package org.example;

public class Main {
    public static void main(String[] args) {
        Animal perro = new Perro("Max", 5);
        Animal gato = new Gato("Luna", 3);
        Collar collar = new Collar("rojo", "cuero");

        ConsultorioVeterinario consultorio = new ConsultorioVeterinario();
        Caja caja = new Caja();

        consultorio.atenderAnimal(perro);
        consultorio.atenderAnimal(gato);

        System.out.println("Descripción del collar: " + collar.getDescripcion());

        caja.registrarPago(50000);
        caja.registrarPago(30000);

        System.out.println("Total en caja: $" + caja.getTotal());
    }
}