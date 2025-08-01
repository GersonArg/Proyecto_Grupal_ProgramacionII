package model;

public class Juego {
    private Tablero tablero;
    private Jugador jugador1, jugador2, actual;

    public Juego(Jugador j1, Jugador j2) {
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.tablero = new Tablero();
        this.actual = j1;
    }

    public boolean jugarTurno(int columna) {
        if (tablero.colocarFicha(columna, actual.getColor())) {
            return true;
        }
        return false;
    }

    public boolean hayGanador() {
        return tablero.verificarGanador(actual.getColor());
    }

    public boolean tableroLleno() {
        return tablero.estaLlena();
    }

    public void cambiarTurno() {
        actual = (actual == jugador1) ? jugador2 : jugador1;
    }

    public Jugador getJugadorActual() {
        return actual;
    }

    public Tablero getTablero() {
        return tablero;
    }
    
    public void reiniciar() {
        tablero.reiniciar();
        actual = jugador1;
    }
}
