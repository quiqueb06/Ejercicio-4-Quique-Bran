package Ejercicio4;

public abstract class Item {
    private String nombre;

    public Item(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public abstract void usar(Jugador jugador);
}