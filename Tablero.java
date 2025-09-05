/**
 * Autor: Santiago Maldonado
 * Fecha: 5/09/2023
 * Descripción: Clase que representa el tablero de un juego de memoria.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tablero {
    private Ficha[][] fichas;
    private int tamano;

    public Tablero(int tamano) {
        if (tamano % 2 != 0) {
            throw new IllegalArgumentException("El tamaño del tablero debe ser par.");
        }
        this.tamano = tamano;
        this.fichas = new Ficha[tamano][tamano];
        inicializarTablero();
    }

    private void inicializarTablero() {
        String[] simbolos = {"😀", "😎", "😂", "🥳", "❤️", "🚀", "🌟", "🎉", "💡", "💻", "🧠", "🔥", "🦄", "👑", "🍕", "🍔", "🍓", "🥑"};
        List<String> simbolosParaJuego = new ArrayList<>();
        int numeroPares = (tamano * tamano)/2;
        
        for (int i = 0; i < numeroPares; i++) {
            simbolosParaJuego.add(simbolos[i]);
            simbolosParaJuego.add(simbolos[i]);
        }

        Collections.shuffle(simbolosParaJuego);

        int contador = 0;
        for (int i= 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                fichas[i][j] = new Ficha(simbolosParaJuego.get(contador));
                contador++;
            }
        }
    }

    public String mostrarTablero() { // <-- ESTE ES EL MÉTODO RENOMBRADO
        // StringBuilder es más eficiente para construir strings en un bucle
        StringBuilder sb = new StringBuilder();

        sb.append("  ");
        for (int i = 0; i < tamano; i++) {
            sb.append(i).append(" ");
        }
        sb.append("\n");

        for (int i = 0; i < tamano; i++) {
            sb.append(i).append(" ");
            for (int j = 0; j < tamano; j++) {
                Ficha fichaActual = fichas[i][j];
                if (fichaActual.isEstaVisible() || fichaActual.isEstaEmparejada()) {
                    sb.append(fichaActual.getSimbolo()).append(" ");
                } else {
                    sb.append("[] ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public Ficha getFicha(int fila, int columna) {
        if(fila >= 0 && fila < tamano && columna >= 0 && columna < tamano) {
            return fichas[fila][columna];
        }
        return null;
    }

    public boolean todasEmparejadas() {
        for(int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                if (!fichas[i][j].isEstaEmparejada()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getTamano() {
        return tamano;
    }
}
