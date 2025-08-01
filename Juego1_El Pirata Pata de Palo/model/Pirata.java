package model;

import java.util.Random; // Importa la clase Random, que se usará para generar direcciones aleatorias para el 
// movimiento del pirata

public class Pirata extends Entidad { // Declara la clase Pirata que hereda de la clase Entidad

    private Random random = new Random(); // Crea una instance de Random para generar numeros aleatorios

    public Pirata(int fila, int columna) { // Constructor del pirata que recibe su posición inicial (fila y columna)
        super(fila, columna, 'P'); // Llama al constructor de la super clase entiddad con la posición y el símbolo 'P' 
        // que representa al pirata
    }

    // Método para que el pirata se mueva aleatoriamente
    public int[] direccionAleatoria() { // Este método determina una dirección aleatoria para moverse
        int dir = random.nextInt(4); // Genera un número aleatorio entre 0 y 3 inclusive

        switch (dir) { // Evalúa el número generado para devolver una dirección
            case 0: return new int[]{-1, 0}; // Norte: una fila menos, misma columna
            case 1: return new int[]{1, 0};  // Sur: una fila más, misma columna
            case 2: return new int[]{0, 1};  // Este: misma fila, una columna más
            case 3: return new int[]{0, -1}; // Oeste: misma fila, una columna menos
            default: return new int[]{0, 0}; // Caso por defecto (no debería ocurrir), no se mueve
        }
    }
}