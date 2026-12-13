package DoWhile;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Resolver la potencia de 2 elevado a 8 con do-while:
		
		int numero=1;
		int potencia;
	
		
		//tenemos que pedirle que multiplique *2...
		
		do {
			potencia=numero*2;
			numero++;
			
		//...mientras que numero sea más pequeño que 8
		}while (numero<=8);
		
		System.out.println("2 elevado a 8 es "+potencia);
	}

	
}
