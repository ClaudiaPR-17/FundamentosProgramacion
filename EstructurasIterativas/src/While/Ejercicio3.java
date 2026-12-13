package While;

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

			//calcular los primeros 25 números primos:
		
		//declaramos variables:
		int primo = 1; //este solo sirve para ir sumando hasta llegar a 25 y parar
		int cont = 0;
		int i = 0; //son los numeros que vamos probando
		
		while (primo != 26) {//a 25 va a parar (mientras que la variable primo no sea igual a 26...)
			i=i+1;
			//como sabemos cuantas repeticiones queremos, le vamos a pedir un for:
			for (int j = 2; j <= (i - 1); j = j + 1) {
				if (i % j == 0) {
                    cont = 1;
                }
            }
            if (cont == 0) { //si el cont es 0 entonces significa que el numero es primo y lo tenemos que mostrar en pantalla
                System.out.println("Primo " + primo + " -> " + i);
                primo = primo + 1;
            }
            cont = 0;
        }
	}
}


