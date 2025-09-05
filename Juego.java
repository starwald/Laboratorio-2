/**
 * Autor: Santiago Maldonado
 * Fecha: 5/09/2023
 * Descripción: Clase que representa el juego de memoria.
 */
public class Juego {
    private Tablero tablero;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugadorActual;

    public Juego(Jugador j1, Jugador j2, int tamanoTablero) {
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.tablero = new Tablero(tamanoTablero);
        this.jugadorActual = j1;
    }

    public boolean realizarJugada(int fila1, int col1, int fila2, int col2) {
        Ficha ficha1 = tablero.getFicha(fila1, col1);
        Ficha ficha2 = tablero.getFicha(fila2, col2);

        ficha1.setEstaVisible(true);
        ficha2.setEstaVisible(true);
        
        if (ficha1.getSimbolo().equals(ficha2.getSimbolo())) {
            ficha1.setEstaEmparejada(true);
            ficha2.setEstaEmparejada(true);
            jugador1.incrementarPuntuacion();
            return true;
        } else {
            ficha1.setEstaVisible(false);
            ficha2.setEstaVisible(false);
            cambiarTurno();
            return false;
        }
    }

    private void cambiarTurno() {
        if (jugadorActual == jugador1) {
            jugadorActual = jugador2;
        } else {
            jugadorActual = jugador1;
        }
    }

    public boolean isJuegoTerminado() {
        return tablero.todasEmparejadas();
    }

    public Jugador getGanador() {
        if (jugador1.getPuntuacion() > jugador2.getPuntuacion()) {
            return jugador1;
        } else if (jugador2.getPuntuacion() > jugador1.getPuntuacion()) {
            return jugador2;
        } else {
            return null;
        }
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugadorActual() {
        return jugadorActual;
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }
}
