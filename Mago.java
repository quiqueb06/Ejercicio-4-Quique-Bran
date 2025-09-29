package Ejercicio4;

public class Mago extends Enemigo {
    public Mago(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
    }

    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDaño(this.ataque + 10);
    }
}