package EJERCICIO3;

public class Areas {
	
	//propiedades:
	
	private double alt;
	private double amp;
	private double radio;
	
	//getters:
	public double Alt() {
		return this.alt;
	}
	public double Amp() {
		return this.amp;
	}
	public double Radio() {
		return this.radio;
	}
	
	//setters:
	public double setAlt(double alt) {
		return this.alt=alt;	
	}
	public double setAmp(double amp) {
		return this.amp=amp;	
	}
	public double setRadio(double radio) {
		return this.radio=radio;	
	}
	
	
	//metodo:
	public void areaRectangulo() {
		double areaR=alt*amp;
		System.out.println("El area de tu rectangulo es "+areaR);
	}
	
	public void areaCirculo() {
		double areaC=Math.PI*radio*radio;
		System.out.println("El area de tu círculo es "+areaC);
	}
	

}
