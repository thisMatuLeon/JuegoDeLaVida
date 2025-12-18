# Juego de la Vida - Java

## Cómo ejecutar
1. Ejecutar `Main.java`.
2. Elegir:
   - 1) Cargar desde archivo
   - 2) Cargar aleatorio
3. Si se carga desde archivo, ingresar la ruta del archivo semilla.

## Formato de archivos semilla
- Primera línea: filas y columnas.
- Luego una línea por fila.
- Símbolos:
  - X = Viva
  - O = Muerta
  - L = Latente
  - E = Enferma

## Diseño
- Tablero: maneja la grilla y las generaciones.
- Celda: delega el comportamiento a su Estado.
- Estados: contienen las reglas del juego.
- Traductor: convierte caracteres del archivo en Estados.
- CargadorDesdeArchivo: lee el archivo y crea el tablero.
- Main: interfaz por consola.
