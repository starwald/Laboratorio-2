/**
 * Autor: Santiago Maldonado
 * Fecha: 5/09/2023
 * Descripción: Clase que representa un jugador en un juego de memoria.
 */
public class Jugador {
    private String nombre;
    private int puntuacion;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntuacion = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void incrementarPuntuacion() {
        this.puntuacion++;
    }
}
