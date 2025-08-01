package model;

import java.util.Random;

public class Movimiento { // Define la clase Movimiento, encargada de manejar los movimientos del pirata

	    private Tablero tablero; // Atributo que guarda una referencia al objeto Tablero, para consultar o modificar el estado del tablero
	    private Pirata pirata;   // Atributo que guarda una referencia al objeto Pirata, para moverlo en el tablero
	    private Tesoro tesoro;   // Atributo que guarda una referencia al objeto Tesoro, para verificar si el pirata lo encuentra
	    private Random random = new Random(); // Objeto para generar números aleatorios (no se usa aquí directamente)

	    public Movimiento(Tablero tablero) { // Constructor de la clase Movimiento, recibe el tablero como parámetro
	        this.tablero = tablero; // Asigna el tablero recibido al atributo de la clase
	        this.pirata = tablero.getPirata(); // Obtiene el pirata desde el tablero y lo guarda para manipularlo
	        this.tesoro = tablero.getTesoro(); // Obtiene el tesoro desde el tablero y lo guarda para validación
	    }

	    /**
	     * Mueve al pirata en una dirección aleatoria.
	     * @return "agua" si se ahoga, "tesoro" si gana, "ok" si sigue vivo
	     */
	    public String mover() { // Método que ejecuta un solo movimiento del pirata
	        int[] direccion = pirata.direccionAleatoria(); // Obtiene una dirección aleatoria (Norte, Sur, Este, Oeste) como desplazamiento en fila y columna

	        int nuevaFila = pirata.getFila() + direccion[0]; // Calcula la nueva fila sumando el desplazamiento vertical
	        int nuevaCol = pirata.getColumna() + direccion[1]; // Calcula la nueva columna sumando el desplazamiento horizontal

	        // Verificar si está dentro del tablero
	        if (!tablero.estaEnRango(nuevaFila, nuevaCol)) { // Si la nueva posición está fuera del rango válido
	            return "agua"; // El pirata se sale del mapa y se ahoga
	        }

	        char contenido = tablero.getContenido(nuevaFila, nuevaCol); // Obtiene el contenido de la casilla destino (puede ser agua, tesoro, o espacio libre)

	        // Guardar la posicion anterior
	        int filaAnterior = pirata.getFila(); // Guarda la fila actual del pirata antes de moverlo
	        int colAnterior = pirata.getColumna(); // Guarda la columna actual del pirata antes de moverlo

	        // Actualizar la posicion del pirata
	        pirata.setPosicion(nuevaFila, nuevaCol); // Cambia internamente la posición del pirata

	        // Poner la fila anterior como libre 
	        tablero.setContenido(filaAnterior, colAnterior, '.'); // Marca la posición anterior del pirata como espacio libre en el tablero

	        // Mover al pirata en el tablero 
	        tablero.moverPirata(nuevaFila, nuevaCol); // Actualiza la posición del pirata en el objeto visual del tablero

	        if (contenido == 'A') { // Si la casilla destino era agua
	            return "agua"; // El pirata se ahoga
	        } else if (contenido == 'T') { // Si la casilla destino es el tesoro
	            pirata.setPosicion(nuevaFila, nuevaCol); // Se asegura de que el pirata esté en la nueva posición
	            tablero.moverPirata(nuevaFila, nuevaCol); // Actualiza el tablero con la posición ganadora
	            return "tesoro"; // El pirata encontró el tesoro y gana
	        } else { // Si es una casilla libre (por ejemplo, '.')
	            pirata.setPosicion(nuevaFila, nuevaCol); // Actualiza posición del pirata
	            tablero.moverPirata(nuevaFila, nuevaCol); // Refleja el movimiento en el tablero
	            return "ok"; // El pirata sigue jugando
	        }
	    }
	}


