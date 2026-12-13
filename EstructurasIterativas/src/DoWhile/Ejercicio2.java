package DoWhile;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner(System.in);
		
		//Resolver la serie de Fibonacci con do-while
		//variables
		int a=0; //contador de vueltas (lo que pedimos al usuario)
		int n1=0;
		int n2=1;
		int cont=1;//contador de vueltas
		int resultado;
		//pedimos numero de vueltas
		System.out.println("Dame el numero hasta donde quieres llegar:");
		a=lector.nextInt();
		
		do {
			
			System.out.println(n1);
			resultado=n1+n2;
			n1=n2;
			n2=resultado;
			cont++;
			
			
			
		}while(cont<=a);
		
		lector.close();
	}

}
