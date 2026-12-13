package While;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//Un numero es perfecto cuando todos sus divisores sumados dan el mismo numero Ejemplo: 6 = 1 + 2 + 3; luego 6 es un numero perfecto.Mostrar los números perfectos hasta el 100
		
		//declaramos variables:
		int num = 1; //numeros que vamos probando hasta 100
		int div = 0; //los divisores que vamos probando dentro de num
		int suma=0;  //acumulado de divisores
	
		//queremos ver solo los numeros perfectos del 1 al 100:
		while (num <=100) {
			//primero deberiamos pedirle que busque los divisores y comprueve su resto:
			for (div=1;div<num;div++) {
				//aqui miramos si div es 0
				if (num%div==0) {
					suma+=div;
				}
			}
			//si la suma es igual al numero, es perfecto:
			if (num==suma) {
				System.out.println("El numero "+num+" es perfecto");
			}
			suma=0;
			num++;
		}
		
		
	}

}
