public class EstadoEnfermo implements Estado {

    private static final char simbolo = 'E';

    @Override
    public Estado CalcularEstadoProximo(int cantidadVivos) {
        // Una celda enferma en la siguiente generación muere sí o sí
        return new EstadoMuerto();
    }

    @Override
    public boolean getEstaViva() {
        // Se considera viva
        return true;
    }

    @Override
    public char getSimbolo() {
        return simbolo;
    }
}
