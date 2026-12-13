package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida el año actual y un año cualquiera y que escriba cuántos años han pasado desde ese año o 
		 * cuántos años faltan para llegar a ese año.

			Ejemplo de salida:

			COMPARADOR DE AÑOS
			¿En qué año estamos?: 2019
			Escriba un año cualquiera: 2024
			Para llegar al año 2020 faltan 5 años.
			COMPARADOR DE AÑOS
			¿En qué año estamos?: 2019
			Escriba un año cualquiera: 1997
			Desde el año 1997 han pasado 22 años.
			COMPARADOR DE AÑOS
			¿En qué año estamos?: 2019
			Escriba un año cualquiera: 2019
			¡Son el mismo año!
			
			Mejore el programa anterior haciendo que cuando la diferencia sea exactamente un año, escriba la frase en singular
		 */
		
		System.out.println("---------COMPARADOR DE AÑOS----------");
		System.out.println("¿En qué año estamos?");
		int fechaActual=lector.nextInt();
		System.out.println("Escriba un año cualquiera:");
		int fechaRandom=lector.nextInt();
		int diferencia;
		
		//si faltan años para llegar a ese año 
		if (fechaActual<fechaRandom) {
			diferencia=fechaRandom-fechaActual;
			if (diferencia==1) {
				System.out.println("Para llegar al año "+fechaRandom+" falta "+diferencia+" año.");
			}else {
				System.out.println("Para llegar al año "+fechaRandom+" faltan "+diferencia+" años.");
			}
			
		}else if(fechaActual>fechaRandom){//si han pasado años desde ese año 
			diferencia=fechaActual-fechaRandom;
			if (diferencia==1) {
				System.out.println("Desde el año "+fechaRandom+" ha pasado "+diferencia+" año.");
			}else {
				System.out.println("Desde el año "+fechaRandom+" han pasado "+diferencia+" años.");
			}
			
		}else {//si estamos en el mismo año (no hay diferencia)
			System.out.println("¡Son el mismo año!");
		}
		
				
		lector.close();
		
	}

}
