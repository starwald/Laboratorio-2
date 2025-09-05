/**
 * Autor: Santiago Maldonado
 * Fecha: 5/09/2023
 * Descripción: Clase que representa una ficha en un juego de memoria.
 */
public class Ficha {
    private String simbolo;
    private boolean estaVisible;
    private boolean estaEmparejada;

    public Ficha(String simbolo) {
        this.simbolo = simbolo;
        this.estaVisible = false;
        this.estaEmparejada = false;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public boolean isEstaVisible() {
        return estaVisible;
    }

    public void setEstaVisible(boolean estaVisible) {
        this.estaVisible = estaVisible;
    }

    public boolean isEstaEmparejada() {
        return estaEmparejada;
    }

    public void setEstaEmparejada(boolean estaEmparejada) {
        this.estaEmparejada = estaEmparejada;
    }
}
