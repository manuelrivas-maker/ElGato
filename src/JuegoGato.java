import processing.core.PApplet;

public class JuegoGato extends PApplet {

    // BLOQUE 1: CONFIGURACIÓN Y VARIABLES GLOBALES (Manuel Alejandro Rivas Perdomo)

    int[][] tablero = new int[3][3];
    int turnoActual = 1;
    int tamanoCelda = 200;

    public static void main(String[] args) {
        PApplet.main("JuegoGato");
    }

    @Override
    public void settings() {
        size(600, 600);
    }

    @Override
    public void setup() {
        // Inicializar la matriz en ceros (tablero vacío)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = 0;
            }
        }
    }
}