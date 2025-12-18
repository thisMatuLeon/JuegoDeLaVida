public class Traductor { //Clase para pasar de Texto (lo que leo en el Archivo) a objetos

    public Estado traducir(char c) {

        if (c == 'X') {
            return new EstadoVivo();
        }

        if (c == 'O') {
            return new EstadoMuerto();
        }

        if (c == 'E') {
            return new EstadoEnfermo();
        }

        if (c == 'L') {
            return new EstadoLatente();
        }

        throw new IllegalArgumentException(
            "Caracter inválido en archivo: " + c
        );
    }
}
