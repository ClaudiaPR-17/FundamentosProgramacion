package Ejercicio3;

public class Globo {
	
	private static int contador=0; 
	private final int referencia;
	
	public Globo() {
		contador++;
		referencia=contador;
	}

	public int getReferencia() {
		return this.referencia;
	}
	
}
