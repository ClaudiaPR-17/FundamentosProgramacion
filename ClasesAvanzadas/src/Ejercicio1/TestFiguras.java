package Ejercicio1;

public class TestFiguras {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Figura f = new Figura (1,2);
		
		Circulo a=new Circulo(4,6,5.5);
		
		Rectangulo b = new Rectangulo (6,4,56,7);
		
		System.out.println(f.posicion());
		System.out.println(a.posicion());
		System.out.println(b.posicion());
		
		Figura misteri = new Circulo(5, 5, 3);
		System.out.println(misteri.posicion());
		
	}

}
