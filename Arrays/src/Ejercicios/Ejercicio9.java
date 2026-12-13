package Ejercicios;

public class Ejercicio9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * Dado los dos siguientes arrays, crear un bloque de código que me sume las Componentes de ambos arrays de la siguiente manera:

			Array1 12
			0 5
			Array2 34
			5 8
			
			Resultado Resultado (1+3)(2+4) —> 4 6 (0+5) (5+8) 5 13
			Los arrays son los siguientes:
		 */
		
		int[][] matriz1 = new int[][]{ {1,2}, {0,5} };

		int[][] matriz2 = new int[][]{ {3,4}, {5,8} };
		int suma;
		
		//recorremos la fila 1:
		/*for (int fila1=0;fila1<matriz1.length;fila1++) {
			//recorremos la fila 2:
			for(int fila2=0;fila2<matriz2.length;fila2++) {
				//ahora sumamos las columnas del mismo modo:
				for (int col1=0;col1<matriz1.length;col1++) {
					//recorremos la columna 2:
					for(int col2=0;col2<matriz2.length;col2++) {
						//ahora lo sumamos todo:
						suma=matriz1[fila1][col1]+matriz2[fila2][col2];
						System.out.println(suma);	
					}
					
				}
			}
		
		}*/
		
		//recorremos las matrices primero:
		for (int filas=0;filas<2;filas++) {
			for(int col=0;col<2;col++) {
				suma=matriz1[filas][col]+matriz2[filas][col];
				System.out.print(suma+" ");
			}
			System.out.println("");
		}
		
		
		
	}

}
