public class EstadoMuerto implements Estado { 
    //Atributos
    private static final char simbolo = 'O';  

    //Metodos
    public Estado CalcularEstadoProximo(int cantidadVivos) {
        //Aca pongo las reglas de una celda muerta

        // 1) Una celda muerta con 3 vecinos vivos se convierte en una celda viva en la siguiente generacion
        if (cantidadVivos == 3) {
            return new EstadoVivo();
        }
        return this;
    }

    public boolean getEstaViva() {
        return false;
    }

    public char getSimbolo() {
        return simbolo;
    }

}
