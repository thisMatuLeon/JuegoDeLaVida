//Librerias
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        //Inicializo el Scanner 
        Scanner sc = new Scanner(System.in);

        /* //Codigo para cargar de manera manual
        //Lo primero que hay que hacer es crear la MATRIZ, lo creo el usuario por teclado
        System.out.println("Ingrese la cantidad de filas de la Matriz: ");
        int filas = sc.nextInt();

        System.out.println("Ingrese la cantidad de columnas de la Matriz: ");
        int columnas = sc.nextInt();

        Tablero tablero = new Tablero(filas, columnas);

        //Inicializo todos los estados de la Matriz en un estadoMuerto 
        tablero.inicializarMuertas();
        
        //El usuario escribe por teclado la cantidad de Celdas con un estadoVivo
        System.out.println("Ingrese la cantidad de Celdas vivas que quiere cargar: ");
        int cantCeldasVivas = sc.nextInt();

        //Hago que cargue las posiciones 
        while(cantCeldasVivas != 0) {
            System.out.println("Ingrese la fila: ");
            int filaV = sc.nextInt();
            System.out.println("Ingrese la columna: ");
            int columnaV = sc.nextInt();
            tablero.cargarCeldaViva(filaV,columnaV);

            cantCeldasVivas--;
        }
        */

        System.out.println("1) Cargar desde archivo");
        System.out.println("2) Cargar aleatorio");
        System.out.print("Opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine(); // limpiar el Enter

        Tablero tablero;

        if (opcion == 1) {
            System.out.print("Ruta del archivo: ");
            String ruta = sc.nextLine();

            CargadorDesdeArchivo cargador = new CargadorDesdeArchivo();
            tablero = cargador.cargar(ruta);

            if (tablero == null) {
                System.out.println("No se pudo cargar el tablero");
                sc.close();
                return;
            }

        } else {
            System.out.print("Ingrese filas: ");
            int filas = sc.nextInt();

            System.out.print("Ingrese columnas: ");
            int columnas = sc.nextInt();

            tablero = new Tablero(filas, columnas);
            tablero.inicializarAleatorio();
        }



        //Ahora debo cargar las generaciones
        System.out.print("Ingrese la cantidad de Generaciones: ");
        int generaciones = sc.nextInt();

        for (int g = 1; g <= generaciones; g++) {
            System.out.println("Generación " + g);
            tablero.mostrar();

            boolean huboCambios = tablero.siguienteGeneracion();

            if (!huboCambios) {
                System.out.println("No hubo cambios. Se corta antes.");
                break;
            }
        }

        sc.close();
    }
}
