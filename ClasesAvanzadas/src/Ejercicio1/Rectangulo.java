package Ejercicio1;

public class Rectangulo extends Figura {

	//atributs:
	private double ancho;
	private double alto;
	
	//constructor:
	public Rectangulo(int coordenadaX,int coordenadaY,double ancho,double alto) {
		super(coordenadaX,coordenadaY);
		this.alto=alto;
		this.ancho=ancho;
	}
	
	//getters
	
	public double getAlto() {
		return this.alto;
	}
	
	public double getAncho() {
		return this.ancho;
	}
	
	
	//setters:
	
	public void setAlto(double alto) {
		this.alto=alto;
	}
	
	public void setAncho(double ancho) {
		this.ancho=ancho;
	}
	
	@Override
	public String posicion() {
		return super.posicion()+"// Alto:"+alto+" //Ancho:"+ancho;
	}
}
