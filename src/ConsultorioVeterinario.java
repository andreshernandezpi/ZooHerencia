package org.example;

public class ConsultorioVeterinario {
    public void atenderAnimal(Animal animal) {
        System.out.println("Atendiendo a " + animal.getNombre() + " de " + animal.getEdad() + " años.");
        animal.hacerSonido();
    }
}
