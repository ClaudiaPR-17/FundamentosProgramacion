package EjerciciosOpcionales;

import java.util.Scanner;

public class Ejercicio04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lector = new Scanner(System.in);
		
		/*
		 * Escriba un programa que pida la cantidad de números positivos que se tienen que escribir 
		 *y a continuación pida números hasta que se haya escrito la cantidad de números positivos indicada.
		 */
		
		int cont;
		int num;
		int numNeg=0;
		int numPos=0;
		int contVueltas=0;
		
		System.out.println("Escriba la cantidad de números positivos a escribir:");
		cont=lector.nextInt();
		
		while  (cont<=0) {
			System.out.println("El número tiene que ser mayor que 0.");
			System.out.println("Escriba la cantidad de números positivos a escribir:");
			cont=lector.nextInt();	
		}
		
		//mientras este entre 0 y cont:
		while (cont>0) {
			System.out.println("Escriba un número:");
			num=lector.nextInt();
			
			//si el número es positivo:
			if (num<0) {
				numNeg++;
				cont++;
				
			} else {
				numPos++;
			}
			contVueltas++;
			cont--;
		}

		System.out.println("Ha escrito un total de "+contVueltas+" números.");
		//si hay numeros negativos:
		if (numNeg>0) {
			if (numNeg==1) {
				System.out.println(numNeg+" de ellos negativo y "+numPos+" positivos.");
			}else if(numNeg==1&&numPos==1) {
				System.out.println(numNeg+" de ellos negativo y "+numPos+" positivo.");
			}else if(numNeg==1&&numPos==0) {
				System.out.println(numNeg+" de ellos negativo.");
			}else if(numPos==0) {
				System.out.println(numNeg+" de ellos negativos.");
			}else {
				System.out.println(numNeg+" de ellos negativos y "+numPos+" positivos.");
			}	
		}else {
			System.out.println("Todos positivos");
		}
		lector.close();
	}

}
