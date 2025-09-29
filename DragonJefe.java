package Ejercicio4;

public class DragonJefe extends EnemigoJefe {
    public DragonJefe(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
    }

    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDaño(this.ataque + 25);
    }

    @Override
    public void habilidadExtra(Combatiente objetivo) {
        if (objetivo instanceof Jugador) {
            ((Jugador)objetivo).ataque -= 5;
        }
    }
}