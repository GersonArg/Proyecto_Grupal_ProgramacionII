package model; // Define el paquete donde se encuentra la clase Tablero

import java.util.Random; // Importa la clase Random para generar posiciones aleatorias

public class Tablero { // Define la clase Tablero, que representa el mapa del juego con el pirata, el tesoro, agua 
	// y puentes

	// Definimos la matriz en este caso será de 8x8
	public static final int N = 8; // Constante que define el tamaño del tablero

	// Matriz de tipo char para representar los símbolos (agua, puente, pirata, tesoro, etc.)
	private char[][] matriz;

	// Objetos que estarán dentro de la matriz
	private Pirata pirata;
	private Tesoro tesoro;

	// Constructor
	public Tablero() {
		matriz = new char[N][N]; 
		// Crea una matriz de 8x8
		inicializar(); // Llama al método para llenar el tablero con contenido inicial
	}

	// Método inicializar para llenar la matriz
	public void inicializar () {
		// Colocar el agua en los bordes
		// Recorrer la matriz
		for(int i = 0; i < N; i++) { // Recorre filas
			for(int j = 0; j < N; j++) { // Recorre columnas
				if(i == 0 || j == 0 || i == N-1 || j == N-1) { // Si es un borde
					matriz[i][j] = 'A'; // Poner agua en los bordes
				} else {
					matriz[i][j] = '.'; // Poner punto en las casillas libres del interior
				}
			}
		}

		// Puentes en las esquinas
		matriz[0][0] = 'B'; // Coloca un puente en la esquina superior izquierda
		matriz[N-1][N-1] = 'B'; // Coloca otro puente en la esquina inferior derecha

		// Tesoro y pirata en una casilla aleatoria
		Random rand = new Random(); // Generador aleatorio

		// Pirata
		int filaP, colP;

		do {
			// Generar números aleatorios entre 1 y 6 (evita bordes)
			filaP = rand.nextInt(N - 2) + 1;
			colP = rand.nextInt(N - 2) + 1;
		} while(matriz[filaP][colP] != '.'); // Repetir si la casilla no está libre

		// Crear un pirata y ubicarlo en esa posición
		pirata = new Pirata(filaP, colP); // Crea el objeto pirata con la posición aleatoria
		matriz[filaP][colP] = pirata.getSimbolo(); // Coloca el símbolo del pirata ('P') en la matriz

		// Tesoro
		int filaT, colT;
		do {
			filaT = rand.nextInt(N - 2) + 1; // Generar fila aleatoria (evitando bordes)
			colT = rand.nextInt(N - 2) + 1; // Generar columna aleatoria
		} while((filaT == filaP && colT == colP)); // Repetir si coincide con la posición del pirata

		tesoro = new Tesoro(filaT, colT); // Crea el objeto tesoro con la posición generada
		matriz[filaT][colT] = tesoro.getSimbolo(); // Coloca el símbolo del tesoro ('T') en la matriz
	}

	// Retornar la matriz llena
	public char[][] getMatriz() {
		return matriz; // Devuelve el estado actual del tablero (la matriz)
	}

	public Pirata getPirata() {
		return pirata; // Devuelve el objeto pirata para que pueda moverse o consultarse
	}

	public Tesoro getTesoro() {
		return tesoro; // Devuelve el objeto tesoro para verificar si el pirata lo encuentra
	}

	// Método para mover al pirata
	public void moverPirata(int nuevaFila, int nuevaCol) {
		// Obtener la posición actual del pirata y ponerla como libre
		matriz[pirata.getFila()][pirata.getColumna()] = '.'; // Borra la posición actual del pirata

		pirata.setPosicion(nuevaFila, nuevaCol); // Actualiza la posición interna del pirata

		matriz[nuevaFila][nuevaCol] = pirata.getSimbolo(); // Coloca el símbolo del pirata en la nueva posición
	}

	public boolean estaEnRango(int fila, int col) {
		// Verifica que la posición esté dentro del rango del tablero
		return fila >= 0 && fila < N && col >= 0 && col < N;
	}

	public char getContenido(int fila, int col) {
		// Devuelve el contenido de una celda específica del tablero
		return matriz[fila][col];
	}

	public boolean posicionValida(int fila, int col) {
		// Verifica si una posición está dentro de los límites de la matriz
		return fila >= 0 && fila < matriz.length && col >= 0 && col < matriz[0].length;
	}

	// Cambia manualmente cualquier casilla del tablero
	public void setContenido(int fila, int col, char valor) {
		matriz[fila][col] = valor; // Asigna un nuevo valor a la casilla indicada
	}

}
