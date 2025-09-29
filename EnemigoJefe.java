package Ejercicio4;

public abstract class EnemigoJefe extends Enemigo {
    public EnemigoJefe(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
    }

    public abstract void habilidadExtra(Combatiente objetivo);
}