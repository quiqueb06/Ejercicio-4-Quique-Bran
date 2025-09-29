package Ejercicio4;

public class PocionVida extends Item {
    public PocionVida() {
        super("Poción de Vida");
    }

    @Override
    public void usar(Jugador jugador) {
        jugador.vida += 30;
    }
}