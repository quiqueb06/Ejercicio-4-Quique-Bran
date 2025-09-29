package Ejercicio4;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Jugador jugador = new Jugador("Heroe", 100, 20, "Mago");
        jugador.getItems().add(new PocionVida());
        jugador.getItems().add(new PocionAtaque());

        ArrayList<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(new Mago("Mago enemigo", 60, 15));
        enemigos.add(new Dragon("Dragón enemigo", 80, 18));
        enemigos.add(new MagoJefe("Mago Jefe", 120, 25));
        enemigos.add(new DragonJefe("Dragón Jefe", 150, 30));

        ArrayList<Jugador> jugadores = new ArrayList<>();
        jugadores.add(jugador);

        Batalla batalla = new Batalla(jugadores, enemigos);
        Scanner sc = new Scanner(System.in);

        while (batalla.batallaActiva()) {
            for (Jugador j : batalla.getJugadores()) {
                if (!j.estaVivo()) continue;
                System.out.println("\nTurno de " + j.getNombre());
                System.out.println("1. Atacar\n2. Usar Item\n3. Saltar turno");
                int opcion = sc.nextInt();
                if (opcion == 1) {
                    Enemigo objetivo = batalla.getEnemigos().stream().filter(Enemigo::estaVivo).findFirst().orElse(null);
                    if (objetivo != null) {
                        j.atacar(objetivo);
                        batalla.registrarAccion(j.getNombre() + " atacó a " + objetivo.getNombre());
                    }
                } else if (opcion == 2 && !j.getItems().isEmpty()) {
                    Item item = j.getItems().get(0);
                    j.usarItem(item);
                    batalla.registrarAccion(j.getNombre() + " usó " + item.getNombre());
                } else {
                    batalla.registrarAccion(j.getNombre() + " saltó turno");
                }
            }
            for (Enemigo e : batalla.getEnemigos()) {
                if (!e.estaVivo()) continue;
                Jugador objetivo = batalla.getJugadores().stream().filter(Jugador::estaVivo).findFirst().orElse(null);
                if (objetivo != null) {
                    e.atacar(objetivo);
                    batalla.registrarAccion(e.getNombre() + " atacó a " + objetivo.getNombre());
                }
            }
            System.out.println("\nEstado actual:");
            for (Jugador j : batalla.getJugadores()) {
                System.out.println(j.getNombre() + " (Vida: " + j.getVida() + ", Ataque: " + j.getAtaque() + ")");
            }
            for (Enemigo e : batalla.getEnemigos()) {
                System.out.println(e.getNombre() + " (Vida: " + e.getVida() + ", Ataque: " + e.getAtaque() + ")");
            }
            System.out.println("Últimas acciones:");
            for (String accion : batalla.getHistorial()) {
                System.out.println(accion);
            }
        }
        System.out.println("\n¡La batalla ha terminado!");
        if (batalla.getJugadores().stream().anyMatch(Jugador::estaVivo)) {
            System.out.println("¡Ganaste!");
        } else {
            System.out.println("¡Perdiste!");
        }
    }
}