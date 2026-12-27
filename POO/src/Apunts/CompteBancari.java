package Apunts;

public class CompteBancari {

	//propietats
	private String titular;
	private double saldo;
	
	
	//constructor
	public CompteBancari(String titular,double saldo) {	
		this.titular=titular;
		this.saldo=saldo;		
	}
	
	//getters
	public double getSaldo () {
		return this.saldo;
	}
	public String getTitular () {
		return this.titular;
	}

	
	//mètodes
	public void ingressar(double ingres) {
		if(ingres>0) {
			saldo=saldo+ingres;
			System.out.println("Actualment disposa de "+saldo+"€");
		}
		
	}
	
	public void retirar(double treure) {
		if (treure<=saldo) {
			saldo=saldo-treure;
			System.out.println("Actualment disposa de "+saldo+"€");
		}else {
			System.out.println("No és possible retirar aquesta cantitat.");
		}
	}
	
}
