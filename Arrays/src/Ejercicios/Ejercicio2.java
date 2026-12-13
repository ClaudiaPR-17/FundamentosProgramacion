package Ejercicios;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		 * Crear un bloque de código que lea las componentes de un array de enteros y me pinte cuales con pares, 
		 * cuales impares y cuales con múltiplos de tres. Para este ejercicio utilizar un bucle que recorra el array 
		 * y utilizar el operador %.
		 */
		
		int ent[] = new int [10];
		
		ent[0]=20;
		ent[1]=4;
		ent[2]=57;
		ent[3]=99;
		ent[4]=1;
		ent[5]=54;
		ent[6]=87;
		ent[7]=3;
		ent[8]=709;
		ent[9]=4;
		
		for (int i=0;i<ent.length;i++) {
			if (ent[i]%2==0) {
				System.out.println("La casilla "+i+" contiene "+ent[i]+" y es un número par.");
			}else {
				System.out.println("La casilla "+i+" contiene "+ent[i]+" y es un número impar.");
				}
			if (ent[i]%3==0) {
				System.out.println("La casilla "+i+" contiene "+ent[i]+" y es un número par.");
			}
			
		}
		
	}

}
