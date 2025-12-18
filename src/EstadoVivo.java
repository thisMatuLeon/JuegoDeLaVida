// Librerías
import java.util.Random; //Ya se que no se podian modificar los estados anteriores, pero no encontre otra solucion 

public class EstadoVivo implements Estado {

    // Atributos
    private static final char simbolo = 'X';
    private static final Random r = new Random();
    private static final double probEnfermarse = 0.25;

    // Métodos
    @Override
    public Estado CalcularEstadoProximo(int cantidadVivos) {

        // 0) Probabilidad de enfermarse (25%)
        if (r.nextDouble() < probEnfermarse) {
            return new EstadoEnfermo();
        }

        // 1) Una célula viva con menos de 2 vecinos muere
        if (cantidadVivos < 2) {
            return new EstadoMuerto();
        }

        // 2) Una célula viva con 2 o 3 vecinos sobrevive
        if (cantidadVivos == 2 || cantidadVivos == 3) {
            return this;
        }

        // 3) Más de 3 vecinos -> muere
        return new EstadoMuerto();
    }

    @Override
    public boolean getEstaViva() {
        return true;
    }

    @Override
    public char getSimbolo() {
        return simbolo;
    }
}