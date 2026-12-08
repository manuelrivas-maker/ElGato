import processing.core.PApplet;

public class JuegoGato extends PApplet {

    // BLOQUE 1: CONFIGURACIÓN Y VARIABLES GLOBALES
    int[][] tablero = new int[3][3];
    int turnoActual = 1;
    int ganador = 0; // 0 = Nadie aún, 1 = Gana X, 2 = Gana O, 3 = Empate
    boolean juegoTerminado = false;
    int tamanoCelda = 200;

    public static void main(String[] args) {
        PApplet.main("JuegoGato");
    }

    @Override
    public void settings() {
        size(600, 660);
    }

    @Override
    public void setup() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = 0;
            }
        }
    }

    // BLOQUE 2: INTERFAZ GRÁFICA
    @Override
    public void draw() {
        background(196, 220, 255);

        // Barra superior de turno
        fill(40, 50, 70);
        noStroke();
        rect(0, 0, 600, 60);

        textAlign(CENTER, CENTER);
        textSize(24);
        if (!juegoTerminado) {
            if (turnoActual == 1) {
                fill(255, 100, 100);
                text("Turno del Jugador: X", 300, 30);
            } else {
                fill(100, 180, 255);
                text("Turno del Jugador: O", 300, 30);
            }
        } else {
            fill(255);
            text("Partida finalizada", 300, 30);
        }

        // Líneas del tablero
        stroke(50);
        strokeWeight(4);
        line(200, 60, 200, 660);
        line(400, 60, 400, 660);
        line(0, 260, 600, 260);
        line(0, 460, 600, 460);

        // Dibujar fichas (X y O) leyendo la matriz
        for (int fila = 0; fila < 3; fila++) {
            for (int col = 0; col < 3; col++) {
                int centroX = col * tamanoCelda + 100;
                int centroY = fila * tamanoCelda + 160;

                if (tablero[fila][col] == 1) {
                    stroke(220, 50, 50);
                    strokeWeight(8);
                    line(centroX - 50, centroY - 50, centroX + 50, centroY + 50);
                    line(centroX + 50, centroY - 50, centroX - 50, centroY + 50);
                } else if (tablero[fila][col] == 2) {
                    noFill();
                    stroke(50, 100, 220);
                    strokeWeight(8);
                    ellipse(centroX, centroY, 110, 110);
                }
            }
        }

        // Cartel de fin de partida (se activa solo cuando juegoTerminado pasa a true en Bloque 5)
        if (juegoTerminado) {
            fill(0, 0, 0, 190);
            noStroke();
            rect(50, 280, 500, 160, 15);

            fill(255);
            textAlign(CENTER, CENTER);
            textSize(32);
            if (ganador == 1) {
                text("¡Gana el Jugador X!", 300, 340);
            } else if (ganador == 2) {
                text("¡Gana el Jugador O!", 300, 340);
            } else {
                text("¡Es un Empate!", 300, 340);
            }
            textSize(18);
            text("Haz clic en cualquier lugar para reiniciar", 300, 395);
        }
    }
    //BLOQUE 3: INTERACCION Y SELECCION DE CASILLA
    @Override
    public void mousePressed() {
        if (juegoTerminado) {
            reiniciarJuego();
            return;
        }

        if (mouseY < 60) {
            return;
        }

        int col = mouseX / tamanoCelda;
        int fila = (mouseY - 60) / tamanoCelda;

        if (fila >= 0 && fila < 3 && col >= 0 && col < 3) {
            if (tablero[fila][col] == 0) {
                procesarTurno(fila, col);
            }
        }
    }
    // BLOQUE 4: CONTROL DE TURNOS Y FLUJO
    public void reiniciarJuego() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = 0;
            }
        }
        turnoActual = 1;
        ganador = 0;
        juegoTerminado = false;
    }

    public void procesarTurno(int fila, int col) {
        tablero[fila][col] = turnoActual;
        verificarEstadoJuego();

        if (!juegoTerminado) {
            if (turnoActual == 1) {
                turnoActual = 2;
            } else {
                turnoActual = 1;
            }
        }
    }

}
