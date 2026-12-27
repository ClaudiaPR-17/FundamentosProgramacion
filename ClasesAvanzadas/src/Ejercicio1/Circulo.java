package Ejercicio1;

public class Circulo extends Figura {
	
	//atributs
	private double radio;

	//constructor
	public Circulo (int coordenadaX,int coordenadaY, double radio) {
		super(coordenadaX,coordenadaY);
		this.radio=radio;
	}
	
	
	
	public double getRadio() {
		return this.radio;
	}
	
	
	public void setRadio(double radio) {
		this.radio=radio;
	}
	
	@Override
	public String posicion() {
		return super.posicion()+"// Radio:"+radio;
	}
}

