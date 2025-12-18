import java.io.File;
import java.util.Scanner;

public class CargadorDesdeArchivo {

    private Traductor traductor = new Traductor();

    public Tablero cargar(String ruta) {

        try {
            Scanner sc = new Scanner(new File(ruta));

            // leo filas y columnas
            int filas = sc.nextInt();
            int columnas = sc.nextInt();
            sc.nextLine(); // salto de línea

            // creo el tablero
            Tablero tablero = new Tablero(filas, columnas);
            tablero.inicializarMuertas();

            // leo el tablero
            for (int i = 0; i < filas; i++) {
                String linea = sc.nextLine();

                for (int j = 0; j < columnas; j++) {
                    char c = linea.charAt(j);
                    Estado estado = traductor.traducir(c);
                    tablero.setEstadoEn(i, j, estado);
                }
            }

            sc.close();
            return tablero;

        } catch (Exception e) {
            System.out.println("Error al leer el archivo");
            return null;
        }
    }
}