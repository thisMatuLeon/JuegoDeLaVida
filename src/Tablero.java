//Librerias
import java.util.Random; 

public class Tablero {
    //Atributos
    private int filas;
    private int columnas;
    private Celda[][] matriz;

    //Constructor
    public Tablero(int f, int c) {
        this.filas = f;
        this.columnas = c;
        this.matriz = new Celda[filas][columnas]; //La matriz es creada por el USUARIO
    }

    //Metodos
    //Al inicio todas las Celdas van a estar vacias (por defecto en NULL), las inicializo todas en un estado MUERTO 
    public void inicializarMuertas() {
        for (int i=0; i<filas ;i++){ //fila
            for (int j=0; j<columnas; j++) { //columna 
                matriz [i][j] = new Celda(new EstadoMuerto());
            }
        }
    }

    //Metodo para marcar las Celdas Vivas
    public void cargarCeldaViva(int filaViva, int columnaViva) {
        filaViva--; //Porque me estoy pasando de la dimension de la Matriz
        columnaViva--;

        //Para que no escriba valores fuera del Rango
        if((filaViva>=0 && filaViva<filas) && (columnaViva>=0 && columnaViva<columnas)){
            matriz[filaViva][columnaViva] = new Celda(new EstadoVivo());
        } else {
            System.out.println("Ingrese un valor valido");
        }
    }

    //Metodo para mostrar el Tablero 
    public void mostrar() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j].getSimbolo() + " ");
            }
            System.out.println(); // salto de línea después de cada fila
        }
    }

    //Metodo para contarVecinosVivos
    private int contarVecinosVivos(int fila, int columna) {
        int vivos = 0; //Es necesario porque voy a recorrer hasta 8 posiciones 

        //Ahora debo recorrer las 8 posiciones de al rededor 
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = columna - 1; j <= columna + 1; j++) {
                //Si es la posicion que le pase, no tiene que contar 
                if (i == fila && j == columna) {
                    continue; //No hago nada, ya que no cuento mi misma posicion 
                }
                //Tengo que tener en cuenta que algunas posiciones pueden estar afuera del tablero, como los bordes
                if (i >= 0 && i < filas && j >= 0 && j < columnas) {
                    //Si esta celda esta, hay que verificar que este viva
                    if (matriz[i][j].estaViva()) {
                        vivos++;
                    }
                }
            }
        }
        return vivos;
    }


    public boolean siguienteGeneracion() {
        boolean huboCambios = false;

        // 1) Calculo próximo estado para TODAS (sin actualizar todavía)
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                int vecinos = contarVecinosVivos(i, j);

                boolean antes = matriz[i][j].estaViva();   // estado actual
                matriz[i][j].proximoEstado(vecinos);       // calcula y guarda el próximo
                boolean despues = matriz[i][j].estaVivaProximo();

                if (antes != despues) {
                    huboCambios = true;
                }
            }
        }

        // 2) Ahora sí: actualizo el MISMO tablero (todas juntas)
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j].actualizarEstado();
            }
        }

        return huboCambios;
    }

    //Para cargar por Archivo 
    public void setEstadoEn(int fila, int columna, Estado estado) { //Pone cada celda en el estado que yo le digo 
        if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
            matriz[fila][columna] = new Celda(estado);
        }
    }

    //Para cargar de manera RANDOM
    public void inicializarAleatorio() {
        Random rand = new Random(); // Crear una instancia
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                // Generar un entero entre 0 (inclusivo) y 3 (exclusivo)
                int numeroAleatorio = rand.nextInt(3);
                if (numeroAleatorio == 0) {
                    matriz[i][j] = new Celda(new EstadoVivo());
                } else if (numeroAleatorio == 1){
                    matriz[i][j] = new Celda(new EstadoMuerto());
                } else if (numeroAleatorio == 2){
                    matriz[i][j] = new Celda(new EstadoLatente());
                }       
            }
        }
    }
    
}

