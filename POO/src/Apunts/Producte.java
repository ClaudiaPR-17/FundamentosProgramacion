package Apunts;

public class Producte {
	
	//atributs:
	private String nom;
	private double preu;
	private int unitats;
	
	
	//constructor
	public  Producte(String nom,double preu, int unitats) {
		this.nom=nom;
		this.preu=preu;
		this.unitats=unitats;
	}
	
	//mètode mostraDades;
	public void mostraDades() {
		System.out.println(nom);
		System.out.println(preu);
		System.out.println(unitats);
	}
	
	//getters i setters:
	public double getPreu() {
		return this.preu;
	}
	
	public void setPreu(double preu) {
		if (preu>=0) {
			this.preu=preu;
		}else {
			System.out.println("El preu no pot ser negatiu!");
		}
	}
	
	
	
	//metode vendre
	
	public void vendre(int ventes) {
		
		if (ventes<=unitats && ventes>0) {
			unitats = unitats-ventes;
			System.out.println(unitats);
		}else {
			System.out.println("Les ventes no poden ser 0 o més grans que les unitats restants.");
		}
		
		
		
		
	}

}
