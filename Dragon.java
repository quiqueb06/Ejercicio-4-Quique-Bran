package Ejercicio4;

public class Dragon extends Enemigo {
    public Dragon(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
    }

    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDaño(this.ataque + 12);
    }
}