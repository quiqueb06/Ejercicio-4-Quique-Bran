package Ejercicio4;

import java.util.ArrayList;

public class Batalla {
    private ArrayList<Jugador> jugadores;
    private ArrayList<Enemigo> enemigos;
    private ArrayList<String> historial;

    public Batalla(ArrayList<Jugador> jugadores, ArrayList<Enemigo> enemigos) {
        this.jugadores = jugadores;
        this.enemigos = enemigos;
        this.historial = new ArrayList<>();
    }

    public boolean batallaActiva() {
        return jugadores.stream().anyMatch(Jugador::estaVivo) && enemigos.stream().anyMatch(Enemigo::estaVivo);
    }

    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    public ArrayList<Enemigo> getEnemigos() {
        return enemigos;
    }

    public ArrayList<String> getHistorial() {
        return historial;
    }

    public void registrarAccion(String accion) {
        historial.add(accion);
        if (historial.size() > 3) historial.remove(0);
    }
}