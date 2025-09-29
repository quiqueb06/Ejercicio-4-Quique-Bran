package Ejercicio4;

public class PocionAtaque extends Item {
    public PocionAtaque() {
        super("Poción de Ataque");
    }

    @Override
    public void usar(Jugador jugador) {
        jugador.ataque += 10;
    }
}