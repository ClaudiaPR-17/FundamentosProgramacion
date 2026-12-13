package ifElse;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner lector = new Scanner (System.in);
		
		System.out.println("-------EJERCICIO 4---------");
		System.out.println("Hallar una renta de C x r x t / 1200\r\n"
				+ "Si el tiempo es <=24 meses –> 5% Si el tiempo es <=60 meses –> 8% Si el tiempo es >60 meses –> 10%");
			//Primero pido el Capital y el tiempo:
			System.out.println("Dime tu capital:");
			int c= lector.nextInt();
			System.out.println("Con cuánto tiempo? Responde en meses:");
			int t=lector.nextInt();
			
			//si t<24:
			if (t<24 || t==24) {
				int r = (c*5*t)/1200;
				System.out.println("La renta es "+r+".");
			}else{//si t<60
				if (t<60 || t==60) {
				int r = (c*8*t)/1200;
				System.out.println("La renta es "+r+".");
				}else {//si t>60
					if(t>60) {
					int r = (c*10*t)/1200;
					System.out.println("La renta es "+r+".");
					}
				}
			}
		lector.close();
	}

}
