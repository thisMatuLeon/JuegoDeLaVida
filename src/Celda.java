public class Celda {
    //Atributos
    private Estado estadoCeldaActual;
    private Estado estadoCeldaProximo;

    //Constructor
    public Celda (Estado estadoCeldaActual) {
        this.estadoCeldaActual = estadoCeldaActual;
        this.estadoCeldaProximo = estadoCeldaActual; //Al inicio lo pongo como el estado de Celda Actual
    }

    //Metodos
    //Debo saber si la celda esta viva
    public boolean estaViva() {
        return estadoCeldaActual.getEstaViva();
    }

    //Debo calcular el proximo estado de la Celda
    public void proximoEstado(int cantidadVivos) {
        estadoCeldaProximo = estadoCeldaActual.CalcularEstadoProximo(cantidadVivos);
    }

    //Quiero el simbolo de esta celda
    public char getSimbolo() {
        return estadoCeldaActual.getSimbolo();
    }

    //Debo poder actualizar la Celda
    public void actualizarEstado() {
        estadoCeldaActual = estadoCeldaProximo;
    }

    public boolean estaVivaProximo() {
        return estadoCeldaProximo.getEstaViva(); // o .estaViva() según tu interfaz
    }





}
