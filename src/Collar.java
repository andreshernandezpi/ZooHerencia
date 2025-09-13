package org.example;

public class Collar {
    private String color;
    private String material;

    public Collar(String color, String material) {
        this.color = color;
        this.material = material;
    }

    public String getDescripcion() {
        return "Collar de color " + color + " hecho de " + material;
    }
}