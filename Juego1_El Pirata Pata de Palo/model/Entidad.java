package model;

public abstract class Entidad {
	// Se declara una clase abstracta que servirá como base para cualquier entidad del tablero (como el pirata o 
	// el tesoro)

	// Atributos
	protected int fila;               // Representa la posición de la entidad en la fila del tablero
	protected int columna;            // Representa la posición de la entidad en la columna del tablero
	protected char simbolo;           // Símbolo que identifica visualmente a la entidad en el tablero (ej. 'P' 
	// para pirata)

	// Constructor
	public Entidad(int fila, int columna, char simbolo) {
		this.fila = fila;             // Asigna la fila inicial de la entidad
		this.columna = columna;       // Asigna la columna inicial de la entidad
		this.simbolo = simbolo;       // Asigna el símbolo que representa a la entidad
	}

	// Getters necesarios
	public int getFila() {
		return fila;                  // Devuelve la fila actual de la entidad
	}

	public int getColumna() {
		return columna;               // Devuelve la columna actual de la entidad
	}

	public char getSimbolo() {
		return simbolo;               // Devuelve el símbolo de la entidad
	}

	// Función para poner la nueva posición
	public void setPosicion(int fila, int columna) {
		this.fila = fila;             // Establece una nueva fila para la entidad
		this.columna = columna;       // Establece una nueva columna para la entidad
	}
}

