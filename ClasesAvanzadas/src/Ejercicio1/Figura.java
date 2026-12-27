package Ejercicio1;

public class Figura {
	
	//atributos:
	private int coordenadaX;
	private int coordenadaY;
	
	public Figura (int coordenadaX,int coordenadaY) {
		this.coordenadaX=coordenadaX;
		this.coordenadaY=coordenadaY;
	}
	

	//getter:
	public int getCoordenadaX() {
		return this.coordenadaX;
	}
	
	public int getCoordenadaY() {
		return this.coordenadaY;
	}
	
	//setter
	public void setCoordenadaX(int coordenadaX) {
		this.coordenadaX=coordenadaX;
	}
	
	public void setCoordenadaY(int coordenadaY) {
		this.coordenadaY=coordenadaY;
	}
	
	//metode posición
	public String posicion() {
		return "X:"+coordenadaX+"// Y:"+coordenadaY;
	}
}
