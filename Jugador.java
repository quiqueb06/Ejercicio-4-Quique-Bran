package Ejercicio4;

import java.util.ArrayList;

public class Jugador extends Combatiente {
    private String rol;
    private ArrayList<Item> items;

    public Jugador(String nombre, int vida, int ataque, String rol) {
        super(nombre, vida, ataque);
        this.rol = rol;
        this.items = new ArrayList<>();
    }

    public String getRol() { return rol; }
    public ArrayList<Item> getItems() { return items; }

    public void usarItem(Item item) {
        item.usar(this);
        items.remove(item);
    }

    @Override
    public void atacar(Combatiente objetivo) {
        objetivo.recibirDaño(this.ataque);
    }
}