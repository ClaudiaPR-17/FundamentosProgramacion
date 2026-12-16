package Ejercicios;

import java.util.Scanner;

public class EjerciciosOpcionales {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Ejercicio 1
		Realizar un programa que defina un vector llamado “vector_numeros” de 10 enteros, 
		a continuación lo inicialice con valores aleatorios (del 1 al 10) y posteriormente muestre 
		en pantalla cada elemento del vector junto con su cuadrado y su cubo.
		
		*/
		/*
		System.out.println("------------EJERCICIO 1---------------");
		
		int vector_numeros[]=new int [10];
		
		//vamos a recorrer la array para asignarle números aleatorios:
		for(int i=0;i<vector_numeros.length;i++) {
			//math.random da decimal entre 0.0 y 1.0, lo vamos a multiplicar por 10, transformarlo en int y sumarle 1:
			vector_numeros[i]=(int) (Math.random() * 10+1);
			
			//ahora vamos a mostrar de cada uno su cuadrado y su cubo
			int cuadrado=vector_numeros[i]*vector_numeros[i];
			int cubo=vector_numeros[i]*vector_numeros[i]*vector_numeros[i];
			
			System.out.println("-----------------Casilla "+(i+1)+"="+vector_numeros[i]+"----------------------");
			System.out.println("Cuadrado:"+cuadrado);
			System.out.println("Cubo:"+cubo);
			System.out.println("--------------------------------------------------");
			
			
		}
		
		
		
		/*
		
		Ejercicio 2
		Crear un vector de 5 elementos de cadenas de caracteres, 
		inicializa el vector con datos leídos por el teclado. 
		Copia los elementos del vector en otro vector pero en orden inverso, y muéstralo por la pantalla.*/
		/*
		System.out.println("------------EJERCICIO 2---------------");
		
		String array1[]=new String [5];
	
		String array2[]=new String[5];
		
		for (int i=0;i<array1.length;i++) {
			System.out.println("Usuario, escribe un caracter:");
			array1[i]=lector.next();
		}
		int i=0;
		//almacenamos datos a la inversa en array2:
		for (int a=4;a>=0;a--) {
			array2[a]=array1[i];
			i++;
		}
		
		System.out.println("-------------Array 1-----------------");
		
		for (i=0;i<array1.length;i++) {
			System.out.println(array1[i]);
		}
	
		System.out.println("-------------Array 2-----------------");
		
		for (i=0;i<array2.length;i++) {
			System.out.println(array2[i]);
		}
		
		/*
		 * VERSION OPTIMIZADA/CORRECCION:
		 * 	String[] array1 = new String[5];
			String[] array2 = new String[5];
			
			for (int i = 0; i < array1.length; i++) {
			    System.out.println("Usuario, escribe un caracter:");
			    array1[i] = lector.next();
			}
			
			for (int i = 0; i < array1.length; i++) {
			    array2[i] = array1[array1.length - 1 - i];
			}
			
			System.out.println("-------------Array 1-----------------");
			for (String elem : array1) {
			    System.out.println(elem);
			}
			
			System.out.println("-------------Array 2-----------------");
			for (String elem : array2) {
			    System.out.println(elem);
			}
		 */
	
		
		/*
		
		Ejercicio 3
		Se quiere realizar un programa que lea por teclado las 5 notas obtenidas por un alumno 
		(comprendidas entre 0 y 10). A continuación debe mostrar todas las notas, la nota media,
		 la nota más alta que ha sacado y la menor.
		
		System.out.println("------------EJERCICIO 3---------------");
		
		float notas[]=new float[5];
		float max=notas[0];
		float min=notas[0];
		
		for(int a=0;a<notas.length;a++) {
		        
			System.out.println("Ingrese su nota:");
			notas[a]=lector.nextFloat();
			
			//vamos registrando las maximas y las minimas
			
			if (a == 0) {
		        max = notas[a];
		        min = notas[a];
		    } else {
		        if (notas[a] > max) {
		            max = notas[a];
		        }
		        if (notas[a] < min) {
		            min = notas[a];
		        }
		    }	
		}
		
		for (float elem : notas) {
			System.out.println(elem);
		}
		//calculamos la media:
		float media=(notas[0]+notas[1]+notas[2]+notas[3]+notas[4])/notas.length;
		System.out.println("Media:"+media);
		
		System.out.println("Nota más alta:"+max);
		System.out.println("Nota más baja:"+min);
		
		*/
		
		/*		
		Ejercicio 4
		Programa que declare un vector de diez elementos enteros y pida números para rellenarlo hasta que 
		se llene el vector o se introduzca un número negativo. Entonces se debe imprimir el vector
		 (sólo los elementos introducidos).
		 */
		 
		 System.out.println("------------EJERCICIO 4---------------");
		 
		 
		
		 int enteros[]=new int[10];
		 
		 for(int i=0;i<enteros.length;i++) {
			 System.out.println("Introduzca un número positivo:");
			 enteros[i]=lector.nextInt();
			 
			 //si es negativo el programa para:
			 if(enteros[i]<0) {
				 i=enteros.length;
			 }	 
		 }
		 
		 for (int elem:enteros) {
			 System.out.println(elem);
		 }
		 
		 
		 
		 
		 
		 
		/* 
		Ejercicio 5
		Hacer un programa que inicialice un vector de números con valores aleatorios, y posterior ordene los 
		elementos de menor a mayor.
		
		Ejercicio 6
		Crea un programa que pida un número al usuario un número de mes (por ejemplo, el 4) 
		y diga cuántos días tiene (por ejemplo, 30) y el nombre del mes. Debes usar un vector. 
		Para simplificarlo vamos a suponer que febrero tiene 28 días.
		
		Ejercicio 7
		Programa que declare tres vectores ‘vector1’, ‘vector2’ y ‘vector3’ de cinco enteros cada uno, 
		pida valores para ‘vector1’ y ‘vector2’ y calcule vector3=vector1+vector2.
		
		Ejercicio 8
		Queremos guardar los nombres y la edades de los alumnos de un curso.
		 Realiza un programa que introduzca el nombre y la edad de cada alumno. 
		 El proceso de lectura de datos terminará cuando se introduzca como nombre un asterisco (*) 
		 Al finalizar se mostrará los siguientes datos:
		
			-Todos lo alumnos mayores de edad.
			-Los alumnos mayores (los que tienen más edad)
			
		Ejercicio 9
		Queremos guardar la temperatura mínima y máxima de 5 días.
		 realiza un programa que de la siguiente información:

			-La temperatura media de cada día
			-Los días con menos temperatura
			-Se lee una temperatura por teclado y se muestran los días cuya temperatura máxima coincide con ella. si no existe ningún día se muestra un mensaje de información.
	 */

		
			lector.close();
	}

}
