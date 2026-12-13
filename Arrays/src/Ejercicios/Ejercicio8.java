package Ejercicios;

public class Ejercicio8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*Dado el siguiente array de números, crear un bloque de código que sume por un lado solo los números pares y 
		 * devuelva el resultado y por otro solo los impares y también pinte el resultado
*/
		int[] numeros = new int[]{1,2,7,3,4,65,23,78,98,34,342,45,57};
		
		//declaramos booleans:
		int a=0;
		int b=0;
		
		//recorremos array
		for(int i=0;i<numeros.length;i++) {
			//si i es par;
			if(numeros[i]%2==0) {
				a+=numeros[i];
			}else {
				b+=numeros[i];
			}
			
		}
		System.out.println("La suma de los pares da: "+a);
		System.out.println("La suma de los impares da: "+b);
	}

}
