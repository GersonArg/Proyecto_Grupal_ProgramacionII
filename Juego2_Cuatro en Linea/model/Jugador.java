package model;

public class Jugador {
    private String nombre;
    private String color; // "R" = rojo, "B" = blanco

    public Jugador(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public String getColor() {
        return color;
    }
}
