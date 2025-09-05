/**
 * Autor: Santiago Maldonado
 * Fecha: 5/09/2023
 * Descripción: Clase principal para ejecutar el juego de memoria.
 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private Scanner scanner;
    
    public Main() {
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.ejecutar();
    }

    public void ejecutar() {
        boolean seguirEnPrograma = true;
        System.out.println("¡Bienvenido al juego de memoria!");
        while (seguirEnPrograma) {
            System.out.println("MENÚ PRINCIPAL");
            System.out.println("1. Iniciar nuevo juego");
            System.out.println("2. Salir");
            int opcion = solicitarEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    iniciarNuevaPartida();
                    break;
                case 2:
                    seguirEnPrograma = false;
                    System.out.println("Gracias por jugar. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
        scanner.close();
    }

    private void iniciarNuevaPartida() {
        System.out.print("Ingrese el nombre del Jugador 1: ");
        String nombreJugador1 = scanner.nextLine();
        System.out.print("Ingrese el nombre del Jugador 2: ");
        String nombreJugador2 = scanner.nextLine();

        int tamano = 0;
        boolean tamanoValido = false;
        while(!tamanoValido) {
            tamano = solicitarEntero("Tamaño del tablero (ej. 4 para 4x4): ");
            if (tamano % 2 == 0 && tamano > 0) {
                tamanoValido = true;
            } else {
                System.out.println("El tamaño del tablero debe ser un número par positivo.");   
            }
        }

        Jugador jugador1 = new Jugador(nombreJugador1);
        Jugador jugador2 = new Jugador(nombreJugador2);
        Juego juego = new Juego(jugador1, jugador2, tamano);

        cicloDeJuego(juego);
        mostrarResultados(juego);
    }

    private void cicloDeJuego(Juego juego) {
        while(!juego.isJuegoTerminado()) {
            Tablero tablero = juego.getTablero();
            System.out.println("\n--- Turno de: " + juego.getJugadorActual().getNombre() + " ---");
            System.out.println(tablero.mostrarTablero());

            int[] coords1 = solicitarCoordenadas(juego, 1);
            int[] coords2 = solicitarCoordenadas(juego, 2, coords1);

            Ficha f1 = tablero.getFicha(coords1[0], coords1[1]);
            Ficha f2 = tablero.getFicha(coords2[0], coords2[1]);

            f1.setEstaVisible(true);
            f2.setEstaVisible(true);
            System.out.println(tablero.mostrarTablero());

            try { Thread.sleep(2000); } catch (InterruptedException e) {}

            boolean fuePar = juego.realizarJugada(coords1[0], coords1[1], coords2[0], coords2[1]);

            if (fuePar) {
                System.out.println("¡Excelente! Encontraste un par. Sigues jugando.");
            } else {
                System.out.println("No coinciden. El turno pasa al siguiente jugador.");
            }
             try { Thread.sleep(1500); } catch (InterruptedException e) {}
        }
    }

    private int[] solicitarCoordenadas(Juego juego, int numeroFicha) {
        return solicitarCoordenadas(juego, numeroFicha, null);
    }

    private int[] solicitarCoordenadas(Juego juego, int numeroFicha, int[] primeraCoordenada) {
        int tamano = juego.getTablero().getTamano();
        int[] coords = new int[2];
        boolean coordsValidas = false;
        
        while (!coordsValidas) {
            System.out.println("-> Elige la ficha #" + numeroFicha);
            coords[0] = solicitarEntero("   Fila: ");
            coords[1] = solicitarEntero("   Columna: ");

            if (coords[0] < 0 || coords[0] >= tamano || coords[1] < 0 || coords[1] >= tamano) {
                System.out.println("Error: Coordenadas fuera del tablero. Intenta de nuevo.");
                continue;
            }

            if (primeraCoordenada != null && coords[0] == primeraCoordenada[0] && coords[1] == primeraCoordenada[1]) {
                System.out.println("Error: No puedes seleccionar la misma casilla dos veces. Intenta de nuevo.");
                continue;
            }

            if (juego.getTablero().getFicha(coords[0], coords[1]).isEstaEmparejada()) {
                System.out.println("Error: Esa ficha ya fue emparejada. Elige otra.");
                continue;
            }
            
            coordsValidas = true;
        }
        return coords;
    }

    private void mostrarResultados(Juego juego) {
        System.out.println("\n--- ¡JUEGO TERMINADO! ---");
        System.out.println("Puntuación final:");
        System.out.println(juego.getJugador1().getNombre() + ": " + juego.getJugador1().getPuntuacion() + " pares.");
        System.out.println(juego.getJugador2().getNombre() + ": " + juego.getJugador2().getPuntuacion() + " pares.");

        Jugador ganador = juego.getGanador();
        if (ganador != null) {
            System.out.println("\n¡El ganador es " + ganador.getNombre() + "!");
        } else {
            System.out.println("\n¡Ha sido un empate!");
        }
    }

    private int solicitarEntero(String mensaje) {
        int numero = -1;
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                System.out.print(mensaje);
                numero = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes ingresar un número entero.");
                scanner.next();
            }
        }
        return numero;
    }
}
