public class EstadoLatente implements Estado {

    private static final char simbolo = 'L';

    @Override
    public Estado CalcularEstadoProximo(int cantidadVivos) {
        // Una celda Latente con exactamente 1 vecino vivo se convierte en Viva
        if (cantidadVivos == 1) {
            return new EstadoVivo();
        }
        // Si no, sigue latente
        return this;
    }
        
    @Override
    public boolean getEstaViva() {
        // Se considera muerta
        return false;
    }

    @Override
    public char getSimbolo() {
        return simbolo;
    }
}
