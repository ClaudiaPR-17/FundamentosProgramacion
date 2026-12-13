package Ejercicios;

public class Ejercicio10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Dado la siguiente matriz, crear un bloque de código que me pinte sus componentes de la siguiente 
		 * manera:

			{3 4 5 78} {000 0} {1 1 1 1} {6 6 6 -1}
			
			El array bidimensional es el siguiente: 
		 */
		int[][] numeros = new int[][]{ {3, 4, 5, 78},{0, 0, 0, 0}, {1, 1, 1, 1}, {6, 6, 6, -1} };
		
		for(int fila=0;fila<numeros.length;fila++) {
			for(int col=0;col<numeros.length;col++) {
				System.out.print(numeros[fila][col]+" ");
			}
			System.out.println("");
		}
		
		
	}
	

	
	
}
