public interface Estado {
    
    //Metodos
    Estado CalcularEstadoProximo(int cantidadVivos);

    boolean getEstaViva();

    char getSimbolo();
}
