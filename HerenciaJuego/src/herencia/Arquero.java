package herencia;

public class Arquero extends Personaje {
    private int flechas;

    public Arquero(String nombre, double x, double y) {
        super(nombre, 500, 15, 100.0, x, y);
        this.flechas = 20;
    }

    @Override
    public boolean ataca(Personaje adversario) {
        double distancia = this.distancia(adversario);
        if (flechas > 0 && distancia <= 100) {
            adversario.recibeDanio(15);
            flechas--;
            return true;
        } else if (distancia <= 5) {
            adversario.recibeDanio(5);
            return true;
        }
        return false;
    }

    public void recuperarFlechas(int cantidad) {
        this.flechas += cantidad;
    }
}
