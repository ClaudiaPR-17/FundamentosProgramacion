package DoWhile;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Calcular la suma de los números pares comprendidos entre 10 y 50
		
		int a=10;//numeros ente 10 y 50
		int b=0;//numeros pares
		int suma=0;
		
		do {
			//si a es par
			if (a%2==0) {
			//tiene que sumar a+la suma de numeros anteriores pares. Entonces, primero sumamos:
				System.out.println(suma);
				suma=a+b;
			//en la primera vuelta 10+0, luego 10+12...Tenemos que cambiar las variables:
				b=suma;	
			}
			a++;
			
		}while (a>=10 && a<=50);
		
		
	}

}
