package Ejercicio4;

public class MagoJefe extends EnemigoJefe {
    public MagoJefe(String nombre, int vida, int ataque) {
        super(nombre, vida, ataque);
    }

    @Override
    public void habilidadEspecial(Combatiente objetivo) {
        objetivo.recibirDaño(this.ataque + 20);
    }

    @Override
    public void habilidadExtra(Combatiente objetivo) {
        objetivo.recibirDaño(15);
    }
}