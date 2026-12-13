package While;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		 //Calcular el factorial de 25
		
		//queremos multiplicar 25 por todos los numeros del 0 al 25, por lo tanto iniciamos el while
		
		int numero=0;
		
			while(numero<=25) {
				//realizamos la operación (siempre tiene que ser por 25):
				int fact = 25*numero;
				//imprimimos resultado:
				System.out.println(fact);
				//sumamos la factorial:
				numero++;
			}
	}

}
